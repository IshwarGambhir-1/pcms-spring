<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Edit Catalog - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container my-4">
    <h3>Edit catalog</h3>
    <c:url var="updateCatalogUrl" value="/admin/catalog/update" />
    <form:form method="post" modelAttribute="catalogForm" action="${updateCatalogUrl}">
      <form:hidden path="id"/>
      <div class="mb-3">
        <label class="form-label">Name</label>
        <form:input path="name" cssClass="form-control"/>
        <form:errors path="name" cssClass="text-danger small"/>
      </div>
      <div class="mb-3">
        <label class="form-label">Description</label>
        <form:input path="description" cssClass="form-control"/>
      </div>
      <div class="d-flex gap-2">
        <button class="btn btn-primary">Save</button>
        <a class="btn btn-secondary" href="<c:url value='/admin/dashboard'/>">Cancel</a>
      </div>
    </form:form>
  </div>
</body>
</html>
