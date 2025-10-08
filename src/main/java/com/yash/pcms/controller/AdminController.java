package com.yash.pcms.controller;

import java.math.BigDecimal;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import java.beans.PropertyEditorSupport;


import com.yash.pcms.model.Catalog;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.CatalogService;
import com.yash.pcms.service.ProductService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;
    private final CatalogService catalogService;

    public AdminController(ProductService productService, CatalogService catalogService) {
        this.productService= productService;
        this.catalogService= catalogService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        // Basic check for admin role
        User u = (User) session.getAttribute("loggedUser");
        if (u==null || !"ADMIN".equals(u.getRole())) return "redirect:/login";
        List<Product> products = productService.list(1, 100, null);
        List<Catalog> catalogs = catalogService.findAll();
		/*
		 * model.addAttribute("products", products); model.addAttribute("catalogs",
		 * catalogs); model.addAttribute("productForm", new Product());
		 * model.addAttribute("catalogForm", new Catalog());
		 */
        model.addAttribute("productForm", new Product());
        model.addAttribute("catalogForm", new Catalog());
        model.addAttribute("catalogs", catalogService.findAll());
        model.addAttribute("products", productService.list(1, 100, null));

        return "admin/dashboard";
    }
    
    @InitBinder("productForm")
    public void initProductBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Catalog.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                try {
                    Long id = Long.parseLong(text);
                    Catalog catalog = catalogService.findById(id).orElse(null);
                    setValue(catalog);
                } catch (NumberFormatException e) {
                    setValue(null);
                }
            }
        });
    }



	/*
	 * @PostMapping("/product/create") public String
	 * createProduct(@Valid @ModelAttribute("productForm") Product product,
	 * BindingResult br, Model model, HttpSession session) {
	 * System.out.println("Received product: " + product.getName());
	 * System.out.println("Category: " + (product.getCategory() != null ?
	 * product.getCategory().getName() : "null"));
	 * System.out.println("Validation errors: " + br.hasErrors());
	 * 
	 * if (br.hasErrors()) { model.addAttribute("products", productService.list(1,
	 * 100, null)); model.addAttribute("catalogs", catalogService.findAll());
	 * model.addAttribute("catalogForm", new Catalog()); return "admin/dashboard"; }
	 * 
	 * productService.create(product);
	 * System.out.println("Product saved successfully."); return
	 * "redirect:/admin/dashboard"; }
	 */
    @PostMapping("/product/create")
    public String createProduct(HttpServletRequest request) {
    	String name = request.getParameter("name");
    	String priceStr = request.getParameter("price");
    	String stockStr = request.getParameter("stock");
    	String description = request.getParameter("description");
    	String imageURL = request.getParameter("imageURL");
    	String categoryIdStr = request.getParameter("category.id");

    	if (name == null || priceStr == null || stockStr == null || categoryIdStr == null) {
    	    // Handle missing required fields
    	    System.out.println("Missing required fields");
    	    System.out.println(name + priceStr + stockStr + categoryIdStr);
    	    
    	    return "redirect:/admin/dashboard?error=missing-fields";
    	}

    	BigDecimal price = new BigDecimal(priceStr);
    	Integer stock = Integer.parseInt(stockStr);
    	Long categoryId = Long.parseLong(categoryIdStr);

    	Catalog catalog = catalogService.findById(categoryId).orElse(null);

    	Product product = new Product();
    	product.setName(name);
    	product.setPrice(price);
    	product.setStock(stock);
    	product.setDescription(description);
    	product.setImageURL(imageURL);
    	product.setCategory(catalog);

    	productService.create(product);

    	return "redirect:/admin/dashboard";

    }



    @PostMapping("/catalog/create")
    public String createCatalog(@Valid @ModelAttribute("catalogForm") Catalog catalog,
                                BindingResult br,
                                Model model,
                                HttpSession session) {
        if (br.hasErrors()) {
            model.addAttribute("error", "Validation failed");
            model.addAttribute("products", productService.list(1, 100, null));
            model.addAttribute("catalogs", catalogService.findAll());
            model.addAttribute("productForm", new Product());
            return "admin/dashboard";
        }

        catalogService.create(catalog);
        return "redirect:/admin/dashboard";
    }


    @GetMapping("/product/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        productService.findById(id).ifPresent(p -> model.addAttribute("productForm", p));
        model.addAttribute("catalogs", catalogService.findAll());
        return "admin/editProduct";
    }

    @PostMapping("/product/update")
    public String updateProduct(@Valid @ModelAttribute("productForm") Product product, BindingResult br) {
        if (br.hasErrors()) return "admin/editProduct";
        productService.update(product);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/catalog/edit/{id}")
    public String editCatalog(@PathVariable Long id, Model model) {
        catalogService.findById(id).ifPresent(c -> model.addAttribute("catalogForm", c));
        return "admin/editCatalog";
    }

    @PostMapping("/catalog/update")
    public String updateCatalog(@Valid @ModelAttribute("catalogForm") Catalog catalog, BindingResult br) {
        if (br.hasErrors()) return "admin/editCatalog";
        catalogService.update(catalog);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/catalog/delete/{id}")
    public String deleteCatalog(@PathVariable Long id) {
        catalogService.delete(id);
        return "redirect:/admin/dashboard";
    }
}
