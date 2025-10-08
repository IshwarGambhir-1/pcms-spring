<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Your Orders - PCMS</title>
  <link href="<c:url value='/resources/css/style.css'/>" rel="stylesheet"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <h4>Your orders</h4>
    <c:if test="${empty orders}">
      <div class="alert alert-info">You have no orders yet.</div>
    </c:if>

    <c:if test="${not empty orders}">
      <div class="list-group">
        <c:forEach items="${orders}" var="o">
          <div class="list-group-item">
            <div class="d-flex justify-content-between">
              <div>
                <strong>Order #${o.id}</strong>
                <div class="text-muted small">Placed: ${o.orderDate}</div>
              </div>
              <div class="text-end">
                <div>Total: ₹ ${o.totalAmount}</div>
                <a class="btn btn-sm btn-outline-secondary mt-2" href="#">View</a>
              </div>
            </div>
          </div>
        </c:forEach>
      </div>
    </c:if>
  </div>
</body>
</html>
