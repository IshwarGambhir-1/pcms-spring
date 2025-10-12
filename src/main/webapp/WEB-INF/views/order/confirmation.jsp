<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>Order Confirmation - PCMS</title>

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
        <a class="btn btn-outline-secondary" href="<c:url value='/products'/>">Products</a>
        <a class="btn btn-outline-dark" href="<c:url value='/logout'/>">Logout</a>
      </div>
    </div>
  </nav>

  <!-- Confirmation Content -->
  <div class="container">
    <div class="card border-0 shadow-sm rounded-4">
      <div class="card-body">
        <h4 class="text-accent mb-3">Order Placed</h4>
        <p class="text-muted">
          Thank you. Your order #
          <strong>${order.id}</strong>
          was placed on
          <strong><c:out value="${order.orderDate}"/></strong>.
        </p>

        <table class="table table-bordered align-middle">
          <thead class="table-light">
            <tr>
              <th>Item</th>
              <th>Price</th>
              <th>Qty</th>
              <th>Subtotal</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach items="${order.orderItems}" var="oi">
              <tr>
                <td>${oi.productName}</td>
                <td>₹ ${oi.price}</td>
                <td>${oi.quantity}</td>
                <td>₹ ${oi.price * oi.quantity}</td>
              </tr>
            </c:forEach>
          </tbody>
        </table>

        <div class="d-flex justify-content-between align-items-center mt-4">
          <h5 class="mb-0">Total: ₹ ${order.totalAmount}</h5>
          <a class="btn btn-primary" href="<c:url value='/user/dashboard'/>">Continue Shopping</a>
        </div>
      </div>
    </div>
  </div>

</body>
</html>
