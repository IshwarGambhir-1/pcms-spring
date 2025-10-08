<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Error - PCMS</title>
  <link href="<c:url value='/resources/css/style.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container py-5">
    <div class="card border-danger">
      <div class="card-body">
        <h4 class="card-title text-danger">An error occurred</h4>
        <p class="card-text">Path: <strong>${path}</strong></p>
        <p class="card-text">Message: <strong>${exceptionMessage}</strong></p>
        <a class="btn btn-primary" href="<c:url value='/'/>">Home</a>
      </div>
    </div>
  </div>
</body>
</html>
