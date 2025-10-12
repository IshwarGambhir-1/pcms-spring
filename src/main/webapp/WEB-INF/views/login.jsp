<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login | Product Catalog</title>

  <!-- Bootstrap 5 CDN -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Optional: Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1">
</head>
<body class="bg-light">

  <!-- Header -->
  <nav class="navbar navbar-light bg-white shadow-sm mb-4">
    <div class="container">
      <a class="navbar-brand fw-bold text-warning" href="${pageContext.request.contextPath}/">Product Catalog</a>
    </div>
  </nav>

  <!-- Login Form -->
  <main class="container">
    <div class="row justify-content-center">
      <div class="col-md-6 col-lg-5">
        <div class="card shadow-sm">
          <div class="card-body">
            <h2 class="mb-4 text-center text-warning">Sign in</h2>

            <form action="${pageContext.request.contextPath}/login" method="post">
              <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input id="email" name="email" type="email" class="form-control" required autocomplete="email">
              </div>

              <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input id="password" name="password" type="password" class="form-control" required autocomplete="current-password">
              </div>

              <button type="submit" class="btn btn-warning w-100">Login</button>
            </form>

            <p class="mt-3 text-center text-muted">
              New here? <a href="${pageContext.request.contextPath}/register" class="text-warning fw-semibold">Create an account</a>
            </p>

            <c:if test="${not empty param.msg}">
              <div class="alert alert-success mt-3" role="alert">
                ${fn:escapeXml(param.msg)}
              </div>
            </c:if>

            <c:if test="${not empty param.error}">
              <div class="alert alert-danger mt-3" role="alert">
                ${fn:escapeXml(param.error)}
              </div>
            </c:if>
          </div>
        </div>
      </div>
    </div>
  </main>

  <!-- Footer -->
  <footer class="bg-white border-top py-3 text-center text-muted mt-5">
    <span>© <%= java.time.Year.now().getValue() %> Product Catalog</span>
  </footer>

  <script>
    try {
      document.getElementById('email')?.focus();
    } catch (e) {}
  </script>
</body>
</html>
