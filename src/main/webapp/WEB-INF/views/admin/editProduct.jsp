<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Edit Product - PCMS</title>

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1"/>
</head>
<body class="bg-light">

  <!-- Top Navigation Bar -->
  <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container-fluid">
      <a class="navbar-brand fw-bold text-warning" href="<c:url value='/admin/dashboard'/>">PCMS Admin</a>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#adminNav" aria-controls="adminNav" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="adminNav">
        <ul class="navbar-nav ms-auto">
          <li class="nav-item">
            <a class="nav-link" href="<c:url value='/admin/dashboard'/>">Dashboard</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="<c:url value='/orders'/>">Orders</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="<c:url value='/logout'/>">Logout</a>
          </li>
        </ul>
      </div>
    </div>
  </nav>

  <!-- Edit Product Form -->
  <div class="container max-width-600">
    <h3 class="mb-4 text-accent">Edit Product</h3>
    <c:url var="updateProductUrl" value="/admin/product/update" />
    <form:form method="post" modelAttribute="productForm" action="${updateProductUrl}">
      <form:hidden path="id"/>

      <div class="mb-3">
        <label for="name" class="form-label">Name</label>
        <form:input path="name" cssClass="form-control" id="name"/>
        <form:errors path="name" cssClass="text-danger small"/>
      </div>

      <div class="mb-3">
        <label for="price" class="form-label">Price</label>
        <form:input path="price" cssClass="form-control" id="price"/>
      </div>

      <div class="mb-3">
        <label for="stock" class="form-label">Stock</label>
        <form:input path="stock" cssClass="form-control" id="stock"/>
      </div>

      <div class="mb-3">
        <label for="category" class="form-label">Category</label>
        <form:select path="category.id" cssClass="form-select" id="category">
          <form:options items="${catalogs}" itemValue="id" itemLabel="name"/>
        </form:select>
      </div>

      <div class="mb-3">
        <label for="description" class="form-label">Description</label>
        <form:textarea path="description" cssClass="form-control" rows="4" id="description"/>
      </div>

      <div class="mb-3">
        <label for="imageURL" class="form-label">Image URL</label>
        <form:input path="imageURL" cssClass="form-control" id="imageURL"/>
        <form:errors path="imageURL" cssClass="text-danger small"/>
      </div>

      <div class="d-flex gap-3 mt-4">
        <button type="submit" class="btn btn-warning">Save</button>
        <a class="btn btn-outline-secondary" href="<c:url value='/admin/dashboard'/>">Cancel</a>
      </div>
    </form:form>
  </div>

</body>
</html>
