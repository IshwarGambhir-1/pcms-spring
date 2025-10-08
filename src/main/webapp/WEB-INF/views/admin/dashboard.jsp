<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <title>Admin Dashboard - PCMS</title>
    <link href="<c:url value='/resources/css/admin.css'/>" rel="stylesheet" />
    <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body>
<div class="d-flex">
    <!-- Sidebar -->
    <nav class="sidebar bg-dark text-white p-3" style="min-width: 200px;">
        <h4 class="mb-4">PCMS Admin</h4>
        <ul class="nav flex-column">
            <li class="nav-item"><a class="nav-link text-white" href="<c:url value='/admin/dashboard'/>">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link text-white" href="<c:url value='/orders'/>">Orders</a></li>
            <li class="nav-item"><a class="nav-link text-white" href="<c:url value='/logout'/>">Logout</a></li>
        </ul>
    </nav>

    <!-- Main Content -->
    <div class="content p-4 w-100">
        <h3 class="mb-4">Add New Product</h3>
        <c:url var="createProductUrl" value="/admin/product/create" />
        <form:form method="post" modelAttribute="productForm" action="${createProductUrl}">
            <div class="row mb-3">
                <div class="col-md-4">
                    <form:input path="name" cssClass="form-control" placeholder="Product name" />
                    <form:errors path="name" cssClass="text-danger small" />
                </div>
                <div class="col-md-3">
                    <form:input path="price" cssClass="form-control" placeholder="Price" />
                    <form:errors path="price" cssClass="text-danger small" />
                </div>
                <div class="col-md-2">
                    <form:input path="stock" cssClass="form-control" placeholder="Stock" />
                    <form:errors path="stock" cssClass="text-danger small" />
                </div>
                <div class="col-md-3">
                    <form:select path="category.id" cssClass="form-select">
                        <form:options items="${catalogs}" itemValue="id" itemLabel="name" />
                    </form:select>
                    <form:errors path="category" cssClass="text-danger small" />
                </div>
            </div>
            <div class="mb-3">
                <form:textarea path="description" cssClass="form-control" placeholder="Description" rows="2" />
            </div>
            <div class="mb-3">
                <form:input path="imageURL" cssClass="form-control" placeholder="Image URL" />
            </div>
            <button type="submit" class="btn btn-primary">Add Product</button>
        </form:form>

        <hr class="my-5" />

        <h4>Product List</h4>
        <table class="table table-bordered">
            <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Stock</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${products}" var="p">
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.name}</td>
                        <td><c:out value="${p.category != null ? p.category.name : '—'}" /></td>
                        <td>${p.price}</td>
                        <td>${p.stock}</td>
                        <td>
                            <a class="btn btn-sm btn-outline-primary" href="<c:url value='/admin/product/edit/${p.id}'/>">Edit</a>
                            <a class="btn btn-sm btn-outline-danger" href="<c:url value='/admin/product/delete/${p.id}'/>">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <hr class="my-5" />

        <h3>Add New Catalog</h3>
        <c:url var="createCatalogUrl" value="/admin/catalog/create" />
        <form:form method="post" modelAttribute="catalogForm" action="${createCatalogUrl}">
            <div class="row mb-3">
                <div class="col-md-6">
                    <form:input path="name" cssClass="form-control" placeholder="Catalog name" />
                    <form:errors path="name" cssClass="text-danger small" />
                </div>
                <div class="col-md-6">
                    <form:input path="description" cssClass="form-control" placeholder="Description" />
                </div>
            </div>
            <button type="submit" class="btn btn-success">Add Catalog</button>
        </form:form>

        <hr class="my-5" />

        <h4>Catalog List</h4>
        <table class="table table-bordered">
            <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${catalogs}" var="c">
                    <tr>
                        <td>${c.id}</td>
                        <td>${c.name}</td>
                        <td>${c.description}</td>
                        <td>
                            <a class="btn btn-sm btn-primary" href="<c:url value='/admin/catalog/edit/${c.id}'/>">Edit</a>
                            <a class="btn btn-sm btn-danger" href="<c:url value='/admin/catalog/delete/${c.id}'/>">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
