<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Product - PCMS</title>
  <link href="<c:url value='/resources/css/user.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <a class="btn btn-link mb-3" href="<c:url value='/user/dashboard'/>">← Back to products</a>
    <div class="row g-4">
      <div class="col-md-5">
        <%-- <img src="<c:out value='${product.imageURL != null ? product.imageURL : "/resources/images/placeholder.png"}'/>" class="img-fluid rounded shadow-sm" alt="${product.name}"/> --%>
        <c:choose>
  <c:when test="${not empty product.imageURL}">
    <img src="<c:url value='${product.imageURL}'/>" class="img-fluid rounded shadow-sm"  alt="${product.name}" />
  </c:when>
  <c:otherwise>
    <img src="<c:url value='/resources/images/placeholder.png'/>" class="img-fluid rounded shadow-sm" alt="Placeholder" />
  </c:otherwise>
</c:choose>
        
      </div>
      <div class="col-md-7">
        <h3>${product.name}</h3>
        <p class="text-muted">Category: <c:out value="${product.category != null ? product.category.name : '—'}"/></p>
        <h4 class="text-primary">₹ ${product.price}</h4>
        <p>${product.description}</p>
        <%-- <form method="post" action="<c:url value='/cart/add'/>" class="d-flex gap-2 align-items-center">
          <input type="hidden" name="productId" value="${product.id}"/>
          <input type="number" name="qty" value="1" min="1" class="form-control w-25"/>
          <button class="btn btn-success">Add to cart</button>
        </form> --%>
        <c:choose>
  <c:when test="${product.stock > 0}">
    <form method="post" action="<c:url value='/cart/add'/>" class="d-flex gap-2 align-items-center">
      <input type="hidden" name="productId" value="${product.id}"/>
      <input type="number" name="qty" value="1" min="1" class="form-control w-25"/>
      <button class="btn btn-success">Add to cart</button>
    </form>
  </c:when>
  <c:otherwise>
    <div class="alert alert-danger d-flex align-items-center" role="alert">
      <strong>Out of Stock</strong>
    </div>
  </c:otherwise>
</c:choose>
        
      </div>
    </div>
  </div>
</body>
</html>
