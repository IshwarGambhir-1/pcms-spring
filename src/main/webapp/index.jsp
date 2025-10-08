<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.yash.pcms.model.User" %>
<%
    User u = (User) session.getAttribute("loggedUser");
    if (u != null) {
        if ("ADMIN".equalsIgnoreCase(u.getRole())) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
        } else {
            response.sendRedirect(request.getContextPath() + "/user/dashboard");
        }
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Welcome | Product Catalog</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/mainstyle.css">
</head>

<body>
  <!-- Top bar -->
  <header class="nav">
    <div class="brand">
      <div class="logo" aria-hidden="true"></div>
      <div>Product Catalog</div>
    </div>
    <div class="links">
      <a class="btn btn-ghost" href="<%=request.getContextPath()%>/login">Login</a>
      <a class="btn btn-primary" href="<%=request.getContextPath()%>/register">Create Account</a>
    </div>
  </header>

  <!-- Hero section -->
  <main class="hero">
    <section class="hero-card">
      <h1><span class="gradient">Manage products</span> with clarity and speed.</h1>
      <p class="tagline">
        A streamlined dashboard for browsing, searching, and updating your catalog
        optimized for admins and shoppers alike.
      </p>
      <div class="actions">
        <a class="btn btn-primary" href="<%=request.getContextPath()%>/login">Get started - Login</a>
        <a class="btn" href="<%=request.getContextPath()%>/register">Create a new account</a>
      </div>

    </section>

    <aside class="side">
      <div class="tile">
        <h3>For Admins</h3>
        <p>Add, edit, and delete products with one-click actions.</p>
      </div>
      <div class="tile">
        <h3>For Users</h3>
        <p>Clean browsing, fast search, and a focused product view.</p>
      </div>
      <!-- <div class="tile">
        <h3>Secure by Design</h3>
        <p>Session-based auth, hashed passwords, and token-protected POSTs.</p>
      </div> -->
    </aside>
  </main>

  <footer class="foot">
    <span>© <%= java.time.Year.now() %> Product Catalog</span>
  </footer>
</body>
</html>
