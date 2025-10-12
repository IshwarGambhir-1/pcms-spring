<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>All Orders - Admin - PCMS</title>

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1"/>
</head>
<body>

  <!-- Admin Navigation -->
  <nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
    <div class="container">
      <a class="navbar-brand fw-bold text-warning" href="<c:url value='/admin/dashboard'/>">PCMS Admin</a>
      <div class="ms-auto d-flex gap-2">
        <a class="btn btn-outline-secondary" href="<c:url value='/admin/dashboard'/>">Dashboard</a>
        <a class="btn btn-outline-dark" href="<c:url value='/logout'/>">Logout</a>
      </div>
    </div>
  </nav>

  <!-- Orders Section -->
  <div class="container">
    <div class="card border-0 shadow-sm rounded-4">
      <div class="card-body">
        <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-3">
          <h4 class="text-accent mb-0">All Orders</h4>
          <form method="get" action="<c:url value='/orders'/>" class="d-flex flex-wrap gap-2">
            <input type="text" name="email" class="form-control" placeholder="Filter by user email" />
            <input type="date" name="date" class="form-control" />
            <button class="btn btn-outline-primary">Apply Filters</button>
            <button class="btn btn-outline-success" disabled>Export CSV</button>
          </form>
        </div>

        <div class="table-responsive">
          <table class="table table-bordered align-middle">
            <thead class="table-light">
              <tr>
                <th>Order ID</th>
                <th>User</th>
                <th>Date</th>
                <th>Total</th>
                <th>Items</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${orders}" var="o">
                <tr>
                  <td>${o.id}</td>
                  <td><c:out value="${o.user != null ? o.user.email : '—'}"/></td>
                  <td>${o.orderDate}</td>
                  <td>₹ ${o.totalAmount}</td>
                  <td>
                    <ul class="mb-0 ps-3">
                      <c:forEach items="${o.orderItems}" var="oi">
                        <li>${oi.productName} × ${oi.quantity}</li>
                      </c:forEach>
                    </ul>
                  </td>
                  <td>
                    <button class="btn btn-sm btn-outline-primary" data-bs-toggle="modal" data-bs-target="#orderModal${o.id}">View</button>
                  </td>
                </tr>

                <!-- Modal -->
                <div class="modal fade" id="orderModal${o.id}" tabindex="-1" aria-labelledby="orderModalLabel${o.id}" aria-hidden="true">
                  <div class="modal-dialog modal-lg modal-dialog-scrollable">
                    <div class="modal-content">
                      <div class="modal-header">
                        <h5 class="modal-title text-accent" id="orderModalLabel${o.id}">Order #${o.id}</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                      </div>
                      <div class="modal-body">
                        <p><strong>User:</strong> <c:out value="${o.user != null ? o.user.email : '—'}"/></p>
                        <p><strong>Date:</strong> ${o.orderDate}</p>
                        <p><strong>Total:</strong> ₹ ${o.totalAmount}</p>
                        <hr/>
                        <h6 class="text-muted">Items</h6>
                        <ul>
                          <c:forEach items="${o.orderItems}" var="oi">
                            <li>${oi.productName} × ${oi.quantity} — ₹ ${oi.price * oi.quantity}</li>
                          </c:forEach>
                        </ul>
                      </div>
                      <div class="modal-footer">
                        <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">Close</button>
                      </div>
                    </div>
                  </div>
                </div>
              </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>

  <!-- Footer -->
  <footer class="bg-white border-top py-3 text-center text-muted mt-5">
    <span>© <%= java.time.Year.now() %> PCMS Admin</span>
  </footer>

</body>
</html>
