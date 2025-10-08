<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Edit Product - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container my-4">
    <h3>Edit product</h3>
    <c:url var="updateProductUrl" value="/admin/product/update" />
    <form:form method="post" modelAttribute="productForm" action="${updateProductUrl}">
      <form:hidden path="id"/>
      <div class="mb-3">
        <label class="form-label">Name</label>
        <form:input path="name" cssClass="form-control"/>
        <form:errors path="name" cssClass="text-danger small"/>
      </div>
      <div class="mb-3">
        <label class="form-label">Price</label>
        <form:input path="price" cssClass="form-control"/>
      </div>
      <div class="mb-3">
        <label class="form-label">Stock</label>
        <form:input path="stock" cssClass="form-control"/>
      </div>
      <div class="mb-3">
        <label class="form-label">Category</label>
        <form:select path="category.id" cssClass="form-select">
          <form:options items="${catalogs}" itemValue="id" itemLabel="name"/>
        </form:select>
      </div>
      <div class="mb-3">
        <label class="form-label">Description</label>
        <form:textarea path="description" cssClass="form-control" rows="4"/>
      </div>
      <div class="mb-3">
  <label class="form-label">Image URL</label>
  <form:input path="imageURL" cssClass="form-control"/>
  <form:errors path="imageURL" cssClass="text-danger small"/>
</div>
      <div class="d-flex gap-2">
        <button class="btn btn-primary">Save</button>
        <a class="btn btn-secondary" href="<c:url value='/admin/dashboard'/>">Cancel</a>
      </div>
      
    </form:form>
  </div>
</body>
</html>
