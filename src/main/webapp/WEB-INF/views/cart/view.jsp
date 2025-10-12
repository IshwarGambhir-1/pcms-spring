<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>Your Cart - PCMS</title>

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
        <a class="btn btn-outline-secondary" href="<c:url value='/user/dashboard'/>">Products</a>
        <a class="btn btn-outline-dark" href="<c:url value='/logout'/>">Logout</a>
      </div>
    </div>
  </nav>

  <!-- Cart Content -->
  <div class="container">
    <h4 class="text-accent mb-4">Your Cart</h4>

    <c:if test="${empty cart.cartItems}">
      <div class="alert alert-info">
        Your cart is empty.
        <a href="<c:url value='/user/dashboard'/>" class="text-accent fw-semibold">Continue shopping</a>
      </div>
    </c:if>

    <c:if test="${not empty cart.cartItems}">
      <div class="card border-0 shadow-sm rounded-4">
        <div class="card-body">
          <table class="table align-middle">
            <thead>
              <tr>
                <th>Product</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${cart.cartItems}" var="ci">
                <tr>
                  <td>${ci.product.name}</td>
                  <td>₹ ${ci.product.price}</td>
                  <td>
                    <form method="post" action="<c:url value='/cart/update'/>" class="d-flex gap-2 align-items-center">
                      <input type="hidden" name="cartItemId" value="${ci.id}" />
                      <input type="number" name="qty" class="form-control form-control-sm w-50" value="${ci.quantity}" min="0" />
                      <button class="btn btn-sm btn-outline-primary">Update</button>
                    </form>
                  </td>
                  <td>₹ ${ci.product.price * ci.quantity}</td>
                  <td>
                    <a class="btn btn-sm btn-outline-danger" href="<c:url value='/cart/remove/${ci.id}'/>">Remove</a>
                  </td>
                </tr>
              </c:forEach>
            </tbody>
          </table>

          <div class="d-flex justify-content-end align-items-center gap-3 mt-4">
            <h5 class="mb-0">Total: ₹ ${cart.totalAmount}</h5>
            <a class="btn btn-primary" href="<c:url value='/checkout'/>">Proceed to Checkout</a>
          </div>
        </div>
      </div>
    </c:if>
  </div>

</body>
</html>
