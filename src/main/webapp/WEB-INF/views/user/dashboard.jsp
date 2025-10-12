<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>Products - PCMS</title>

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1"/>
</head>
<body >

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

  <!-- Product Search -->
  <div class="container mb-4">
    <div class="d-flex justify-content-between align-items-center flex-wrap gap-3">
      <h4 class="text-accent mb-0">Products</h4>
      <form method="get" action="<c:url value='/user/dashboard'/>" class="d-flex flex-wrap gap-2">
        <input name="search" value="${search}" class="form-control" placeholder="Search products" />
        <button class="btn btn-outline-primary">Search</button>
      </form>
    </div>
  </div>

  <!-- Product Grid -->
  <div class="container">
    <div class="row g-4">
      <c:forEach items="${products}" var="p">
        <div class="col-sm-6 col-md-4 col-lg-3">
          <div class="card h-100 border-0 shadow-sm rounded-4 overflow-hidden">
            <div class="bg-light d-flex align-items-center justify-content-center" style="height: 180px;">
              <c:choose>
                <c:when test="${not empty p.imageURL}">
                  <img src="<c:url value='${p.imageURL}'/>" alt="${p.name}" class="img-fluid" style="max-height: 160px; object-fit: contain;" />
                </c:when>
                <c:otherwise>
                  <img src="<c:url value='/resources/images/placeholder.png'/>" alt="Placeholder" class="img-fluid" style="max-height: 160px; object-fit: contain;" />
                </c:otherwise>
              </c:choose>
            </div>

            <div class="card-body d-flex flex-column justify-content-between">
              <div>
                <h6 class="card-title text-accent">${p.name}</h6>
                <p class="card-text text-muted small mb-2">${p.description}</p>
              </div>
              <div>
                <div class="mb-2"><strong class="text-primary">₹ ${p.price}</strong></div>
                <div class="d-grid gap-2">
                  <a class="btn btn-sm btn-outline-primary" href="<c:url value='/user/product/${p.id}'/>">View</a>

                  <c:choose>
                    <c:when test="${p.stock > 0}">
                      <form method="post" action="<c:url value='/cart/add'/>">
                        <input type="hidden" name="productId" value="${p.id}" />
                        <input type="hidden" name="qty" value="1" />
                        <button type="submit" class="btn btn-sm btn-outline-success">Add to Cart</button>
                      </form>
                    </c:when>
                    <c:otherwise>
                      <button class="btn btn-sm btn-outline-danger" disabled>Out of Stock</button>
                    </c:otherwise>
                  </c:choose>
                </div>
              </div>
            </div>
          </div>
        </div>
      </c:forEach>
    </div>
  </div>

  <!-- Pagination -->
  <div class="container mt-5 d-flex justify-content-center">
    <nav>
      <ul class="pagination">
        <c:forEach begin="1" end="${totalPages}" var="i">
          <li class="page-item ${i == currentPage ? 'active' : ''}">
            <a class="page-link" href="<c:url value='/user/dashboard?page=${i}&size=8&search=${search}'/>">${i}</a>
          </li>
        </c:forEach>
      </ul>
    </nav>
  </div>

</body>
</html>
