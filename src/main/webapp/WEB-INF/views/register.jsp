<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Register | Product Catalog</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css?v=20251005.1">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/mainstyle.css?v=20251005.1">
</head>
<body>
  <header class="nav" role="banner">
    <div class="brand">
      <a href="${pageContext.request.contextPath}/" class="logo" aria-hidden="true"></a>
      <div><a href="${pageContext.request.contextPath}/">Product Catalog</a></div>
    </div>
  </header>

  <main class="hero" role="main" aria-labelledby="register-heading">
    <section class="hero-card">
      <div class="card small" role="region" aria-label="Register form" style="max-width:520px;">
        <h2 id="register-heading">Create account</h2>

        <form action="${pageContext.request.contextPath}/register" method="post" novalidate>
          <label for="name">Full name</label>
          <input id="name" name="name" type="text" required autocomplete="name" maxlength="100" />

          <label for="email">Email</label>
          <input id="email" name="email" type="email" required autocomplete="email" />

          <!-- <label for="username">Username</label>
          <input id="username" name="username" required autocomplete="username" maxlength="50" /> -->

          <label for="password">Password</label>
          <input id="password" name="password" type="password" required autocomplete="new-password" minlength="8" />

          <label for="confirm">Confirm password</label>
          <input id="confirm" name="confirm" type="password" required autocomplete="new-password" minlength="8" />

          <label for="role">Account type</label>
          <select id="role" name="role" required>
            <option value="USER" selected>Standard user</option>
            <option value="ADMIN">Administrator</option>
          </select>

          <div style="margin-top:12px; display:flex; gap:10px; align-items:center;">
            <button class="btn btn-primary" type="submit">Create account</button>
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/login">Already have an account?</a>
          </div>
        </form>

        <c:if test="${not empty param.msg}">
          <p class="toast ok">${fn:escapeXml(param.msg)}</p>
        </c:if>

        <c:if test="${not empty param.error}">
          <p class="toast err">${fn:escapeXml(param.error)}</p>
        </c:if>

      </div>
    </section>
  </main>

  <footer class="foot" role="contentinfo">
    <span>© <%= java.time.Year.now().getValue() %> Product Catalog</span>
  </footer>

  <script>
    (function(){
      try {
        var form = document.querySelector('form');
        form.addEventListener('submit', function(e){
          var p = document.getElementById('password').value;
          var c = document.getElementById('confirm').value;
          if(p !== c){
            e.preventDefault();
            alert('Passwords do not match');
            document.getElementById('confirm').focus();
            return;
          }
          // Ensure role is present (defensive)
          var role = document.getElementById('role');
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
