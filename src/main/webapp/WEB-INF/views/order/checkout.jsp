<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>Checkout - PCMS</title>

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

  <!-- Checkout Form -->
  <div class="container">
    <div class="card border-0 shadow-sm rounded-4">
      <div class="card-body">
        <h4 class="text-accent mb-3">Checkout</h4>
        <p class="text-muted">Confirm your order and place it.</p>

        <form method="post" action="<c:url value='/checkout/confirm'/>">
          <div class="mb-3">
            <label class="form-label">Billing Name</label>
            <input type="text" name="billingName" class="form-control" required />
          </div>
          <div class="mb-3">
            <label class="form-label">Address</label>
            <textarea name="address" class="form-control" rows="3" required></textarea>
          </div>
          <div class="d-flex justify-content-between mt-4">
            <a class="btn btn-outline-secondary" href="<c:url value='/cart'/>">Back to Cart</a>
            <button type="submit" class="btn btn-primary">Place Order</button>
          </div>
        </form>
      </div>
    </div>
  </div>

</body>
</html>
