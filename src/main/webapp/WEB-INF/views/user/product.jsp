<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Product - PCMS</title>

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1"/>
</head>
<body class="bg-light">

  <!-- Top Navigation -->
  <nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
    <div class="container">
      <a class="navbar-brand fw-bold text-warning" href="<c:url value='/user/dashboard'/>">Product Catalog</a>
      <div class="ms-auto d-flex gap-2">
        <a class="btn btn-outline-secondary" href="<c:url value='/cart'/>">Cart</a>
        <a class="btn btn-outline-dark" href="<c:url value='/logout'/>">Logout</a>
      </div>
    </div>
  </nav>

  <!-- Product Detail -->
  <div class="container">
    <a class="btn btn-link mb-3" href="<c:url value='/user/dashboard'/>">← Back to products</a>
    <div class="row g-4">
      <div class="col-md-5">
        <c:choose>
          <c:when test="${not empty product.imageURL}">
            <img src="<c:url value='${product.imageURL}'/>" class="img-fluid rounded shadow-sm" alt="${product.name}" />
          </c:when>
          <c:otherwise>
            <img src="<c:url value='/resources/images/placeholder.png'/>" class="img-fluid rounded shadow-sm" alt="Placeholder" />
          </c:otherwise>
        </c:choose>
      </div>

      <div class="col-md-7">
        <h3 class="text-accent">${product.name}</h3>
        <p class="text-muted">Category: <c:out value="${product.category != null ? product.category.name : '—'}"/></p>
        <h4 class="text-primary">₹ ${product.price}</h4>
        <p class="mb-4">${product.description}</p>

        <c:choose>
          <c:when test="${product.stock > 0}">
            <form method="post" action="<c:url value='/cart/add'/>" class="d-flex gap-3 align-items-center">
              <input type="hidden" name="productId" value="${product.id}"/>
              <input type="number" name="qty" value="1" min="1" class="form-control w-25"/>
              <button type="submit" class="btn btn-success">Add to Cart</button>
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
