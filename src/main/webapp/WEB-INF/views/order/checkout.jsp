<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Checkout - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <h4>Checkout</h4>
    <p>Confirm your order and place it.</p>
    <form method="post" action="<c:url value='/checkout/confirm'/>">
      <div class="mb-3">
        <label class="form-label">Billing name</label>
        <input type="text" name="billingName" class="form-control" required/>
      </div>
      <div class="mb-3">
        <label class="form-label">Address</label>
        <textarea name="address" class="form-control" rows="3" required></textarea>
      </div>
      <div class="d-flex justify-content-between">
        <a class="btn btn-secondary" href="<c:url value='/cart'/>">Back to cart</a>
        <button class="btn btn-success">Place order</button>
      </div>
    </form>
  </div>
</body>
</html>
