<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Register | Product Catalog</title>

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

  <!-- Registration Form -->
  <main class="container">
    <div class="row justify-content-center">
      <div class="col-md-7 col-lg-6">
        <div class="card shadow-sm">
          <div class="card-body">
            <h2 class="mb-4 text-center text-warning">Create Account</h2>

            <form action="${pageContext.request.contextPath}/register" method="post" novalidate>
              <div class="mb-3">
                <label for="name" class="form-label">Full Name</label>
                <input id="name" name="name" type="text" class="form-control" required autocomplete="name" maxlength="100">
              </div>

              <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input id="email" name="email" type="email" class="form-control" required autocomplete="email">
              </div>

              <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input id="password" name="password" type="password" class="form-control" required autocomplete="new-password" minlength="8">
              </div>

              <div class="mb-3">
                <label for="confirm" class="form-label">Confirm Password</label>
                <input id="confirm" name="confirm" type="password" class="form-control" required autocomplete="new-password" minlength="8">
              </div>

              <div class="mb-3">
                <label for="role" class="form-label">Account Type</label>
                <select id="role" name="role" class="form-select" required>
                  <option value="USER" selected>Standard user</option>
                  <option value="ADMIN">Administrator</option>
                </select>
              </div>

              <div class="d-flex justify-content-between align-items-center mt-4">
                <button class="btn btn-warning" type="submit">Create Account</button>
                <a class="btn btn-outline-dark" href="${pageContext.request.contextPath}/login">Already have an account?</a>
              </div>
            </form>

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

  <!-- Password Match Validation -->
  <script>
    (function(){
      try {
        const form = document.querySelector('form');
        form.addEventListener('submit', function(e){
          const p = document.getElementById('password').value;
          const c = document.getElementById('confirm').value;
          if(p !== c){
            e.preventDefault();
            alert('Passwords do not match');
            document.getElementById('confirm').focus();
            return;
          }
          const role = document.getElementById('role');
          if(!role || !role.value){
            e.preventDefault();
            alert('Please select an account type');
            return;
          }
        });
        document.getElementById('name')?.focus();
      } catch(err){}
    })();
  </script>
</body>
</html>
