<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>All Orders - Admin - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <h4>All Orders</h4>
    <table class="table">
      <thead><tr><th>Order ID</th><th>User</th><th>Date</th><th>Total</th><th>Items</th></tr></thead>
      <tbody>
        <c:forEach items="${orders}" var="o">
          <tr>
            <td>${o.id}</td>
            <td><c:out value="${o.user != null ? o.user.email : '—'}"/></td>
            <td>${o.orderDate}</td>
            <td>₹ ${o.totalAmount}</td>
            <td>
              <ul class="mb-0">
                <c:forEach items="${o.orderItems}" var="oi">
                  <li>${oi.productName} x ${oi.quantity}</li>
                </c:forEach>
              </ul>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
</body>
</html>
