<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>Admin Dashboard - PCMS</title>

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1">
</head>
<body class="bg-light">

<!-- Top Navigation Bar -->
<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
  <div class="container">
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

<!-- Main Content -->
<div class="container-fluid p-4">
  <!-- Add Product -->
  <section class="mb-5">
    <h3 class="mb-4 text-accent">Add New Product</h3>
    <c:url var="createProductUrl" value="/admin/product/create" />
    <form:form method="post" modelAttribute="productForm" action="${createProductUrl}">
      <div class="row g-3 mb-3">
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
      <button type="submit" class="btn btn-warning">Add Product</button>
    </form:form>
  </section>

  <!-- Product List -->
  <section class="mb-5">
    <h4 class="mb-3 text-accent">Product List</h4>
    <div class="table-responsive">
      <table class="table table-bordered align-middle">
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
                <a class="btn btn-sm btn-outline-primary me-1" href="<c:url value='/admin/product/edit/${p.id}'/>">Edit</a>
                <a class="btn btn-sm btn-outline-danger" href="<c:url value='/admin/product/delete/${p.id}'/>">Delete</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </section>

  <!-- Add Catalog -->
  <section class="mb-5">
    <h3 class="mb-4 text-accent">Add New Catalog</h3>
    <c:url var="createCatalogUrl" value="/admin/catalog/create" />
    <form:form method="post" modelAttribute="catalogForm" action="${createCatalogUrl}">
      <div class="row g-3 mb-3">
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
  </section>

  <!-- Catalog List -->
  <section>
    <h4 class="mb-3 text-accent">Catalog List</h4>
    <div class="table-responsive">
      <table class="table table-bordered align-middle">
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
                <a class="btn btn-sm btn-outline-primary me-1" href="<c:url value='/admin/catalog/edit/${c.id}'/>">Edit</a>
                <a class="btn btn-sm btn-outline-danger" href="<c:url value='/admin/catalog/delete/${c.id}'/>">Delete</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </section>
</div>

</body>
</html>
