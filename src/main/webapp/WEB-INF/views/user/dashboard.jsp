<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8" />
<title>Products - PCMS</title>
<link href="<c:url value='/resources/css/user.css'/>" rel="stylesheet" />
<link href="<c:url value='/resources/css/mainstyle.css'/>"
	rel="stylesheet" />
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet" />
</head>
<body class="bg-light">
	<nav class="navbar navbar-expand-lg navbar-light nav shadow-sm">
		<div class="container">
			<div class="brand">
				<div class="logo" aria-hidden="true"></div>
				<div>Product Catalog</div>
			</div>
			<div>
				<a class="btn btn-outline-secondary" href="<c:url value='/cart'/>">Cart</a>
				<a class="btn btn-link" href="<c:url value='/logout'/>">Logout</a>
			</div>
		</div>
	</nav>

	<div class="container py-4">
		<div class="d-flex justify-content-between align-items-center mb-3">
			<h4>Products</h4>
			<form method="get" action="<c:url value='/user/dashboard'/>"
				class="d-flex">
				<input name="search" value="${search}" class="form-control me-2"
					placeholder="Search products" />
				<button class="btn btn-outline-primary">Search</button>
			</form>
		</div>

		<%-- <div class="row g-3">
      <c:forEach items="${products}" var="p">
        <div class="col-sm-6 col-md-3">
          <div class="card h-100 shadow-sm">
            <img
              src="<c:url value='${p.imageURL != null ? p.imageURL : "/resources/images/placeholder.png"}'/>"
              class="card-img-top"
              alt="${p.name}"
              style="height: 160px; object-fit: cover" />
            <div class="card-body d-flex flex-column">
              <h6 class="card-title">${p.name}</h6>
              <p class="card-text text-muted small mb-2">${p.description}</p>
              <div class="mt-auto">
                <div class="d-flex justify-content-between align-items-center mb-2">
                  <strong class="text-primary">₹ ${p.price}</strong>
                </div>
                <div class="d-flex gap-2">
  <!-- VIEW BUTTON -->
  <a class="btn btn-sm btn-outline-primary w-100"
     href="<c:url value='/user/product/${p.id}'/>">
    View
  </a>

  <c:choose>
    <c:when test="${p.stock > 0}">
      <!-- ADD TO CART FORM -->
      <form method="post" action="<c:url value='/cart/add'/>" class="w-100">
        <input type="hidden" name="productId" value="${p.id}" />
        <input type="hidden" name="qty" value="1" />
        <button type="submit" class="btn btn-sm btn-outline-success w-100">
          Add to Cart
        </button>
      </form>
    </c:when>
    <c:otherwise>
      <!-- OUT OF STOCK BUTTON -->
      <button class="btn btn-sm btn-outline-danger w-100" disabled>
        Out of Stock
      </button>
    </c:otherwise>
  </c:choose>
</div>

              </div>
            </div>
          </div>
        </div>
      </c:forEach>
    </div> --%>

		<div class="cards-grid">
			<c:forEach items="${products}" var="p">
				<div class="product-card">
					<c:choose>
						<c:when test="${not empty p.imageURL}">
							<img src="<c:url value='${p.imageURL}'/>" alt="${p.name}"
								style="width: 100%; height: 160px; object-fit: contain; border-radius: 8px;" />
						</c:when>
						<c:otherwise>
							<img src="<c:url value='/resources/images/placeholder.png'/>"
								alt="Placeholder"
								style="width: 100%; height: 160px; object-fit: contain; border-radius: 8px;" />
						</c:otherwise>
					</c:choose>

					<h4>${p.name}</h4>
					<p class="product-meta">${p.description}</p>
					<div class="price">₹ ${p.price}</div>

					<div class="d-flex gap-2">
						<a class="btn btn-outline-primary w-100"
							href="<c:url value='/user/product/${p.id}'/>">View</a>

						<c:choose>
							<c:when test="${p.stock > 0}">
								<form method="post" action="<c:url value='/cart/add'/>"
									class="w-100">
									<input type="hidden" name="productId" value="${p.id}" /> <input
										type="hidden" name="qty" value="1" />
									<button type="submit" class="btn btn-outline-success w-100">Add to Cart</button>
								</form>
							</c:when>
							<c:otherwise>
								<button class="btn btn-outline-danger w-100" disabled>Out
									of Stock</button>
							</c:otherwise>
						</c:choose>
					</div>
				</div>
			</c:forEach>
		</div>


		<div class="mt-4 d-flex justify-content-center">
			<nav>
				<ul class="pagination">
					<c:forEach begin="1" end="${totalPages}" var="i">
						<li class="page-item ${i == currentPage ? 'active' : ''}"><a
							class="page-link"
							href="<c:url value='/user/dashboard?page=${i}&size=8&search=${search}'/>">
								${i} </a></li>
					</c:forEach>
				</ul>
			</nav>
		</div>
	</div>
	
</body>
</html>
