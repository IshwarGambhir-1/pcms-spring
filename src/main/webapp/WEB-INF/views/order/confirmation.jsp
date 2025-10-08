<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Order Confirmation - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
    rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <h4>Order placed</h4>
    <p>
      Thank you. Your order #
      <strong>${order.id}</strong>
      was placed on
      <strong><c:out value="${order.orderDate}"/></strong>.
    </p>

    <table class="table">
      <thead>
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
            <!-- simplified multiplication -->
            <td>₹ ${oi.price * oi.quantity}</td>
          </tr>
        </c:forEach>
      </tbody>
    </table>

    <div class="d-flex justify-content-between">
      <strong>Total: ₹ ${order.totalAmount}</strong>
      <a class="btn btn-primary" href="<c:url value='/user/dashboard'/>">
        Continue shopping
      </a>
    </div>
  </div>
</body>
</html>
