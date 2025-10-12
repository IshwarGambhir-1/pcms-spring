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

  <!-- Bootstrap 5 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

  <!-- Custom CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/modernstyle.css?v=20251010.1">
</head>

<body class="bg-light">

  <!-- Navigation -->
  <nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm">
    <div class="container">
      <a class="navbar-brand fw-bold text-warning" href="#">PCMS</a>
      <div class="ms-auto d-flex gap-2">
        <a class="btn btn-outline-warning" href="<%=request.getContextPath()%>/login">Login</a>
        <a class="btn btn-warning" href="<%=request.getContextPath()%>/register">Create Account</a>
      </div>
    </div>
  </nav>

  <!-- Hero Section -->
  <header class="container py-5">
    <div class="row align-items-center">
      <div class="col-lg-6">
        <h1 class="display-5 fw-bold text-warning">Manage Products with Clarity and Speed</h1>
        <p class="lead text-muted">
          A streamlined dashboard for browsing, searching, and updating your catalog —
          optimized for admins and shoppers alike.
        </p>
        <div class="d-flex gap-3 mt-4">
          <a class="btn btn-warning btn-lg" href="<%=request.getContextPath()%>/login">Get Started</a>
          <a class="btn btn-outline-dark btn-lg" href="<%=request.getContextPath()%>/register">Create Account</a>
        </div>
      </div>
      <div class="col-lg-6">
        <img src="<%=request.getContextPath()%>/resources/images/index.png" alt="Product Management" class="img-fluid rounded-4 shadow-sm" />
      </div>
    </div>
  </header>

  <!-- Features Section -->
  <section class="container py-5">
    <div class="row text-center mb-4">
      <div class="col">
        <h2 class="text-accent">Why PCMS?</h2>
        <p class="text-muted">Built for speed, simplicity, and scale.</p>
      </div>
    </div>
    <div class="row g-4">
      <div class="col-md-4">
        <div class="card h-100 border-0 shadow-sm">
          <div class="card-body">
            <h5 class="card-title text-accent">Admin Control</h5>
            <p class="card-text text-muted">Add, edit, and delete products and catalogs with one-click actions.</p>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card h-100 border-0 shadow-sm">
          <div class="card-body">
            <h5 class="card-title text-accent">User Experience</h5>
            <p class="card-text text-muted">Clean browsing, fast search, and a focused product view for shoppers.</p>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card h-100 border-0 shadow-sm">
          <div class="card-body">
            <h5 class="card-title text-accent">Secure & Scalable</h5>
            <p class="card-text text-muted">Built with Spring MVC and Bootstrap 5 for enterprise-grade reliability.</p>
          </div>
        </div>
      </div>
    </div>
  </section>

  <!-- Testimonials Section -->
  <section class="bg-white py-5 border-top">
    <div class="container">
      <div class="row text-center mb-4">
        <div class="col">
          <h2 class="text-accent">What People Say</h2>
        </div>
      </div>
      <div class="row g-4">
        <div class="col-md-6">
          <div class="card border-0 shadow-sm">
            <div class="card-body">
              <blockquote class="blockquote mb-0">
                <p>"PCMS made our product management 10x faster. The admin tools are intuitive and powerful."</p>
                <footer class="blockquote-footer mt-2">Amit Sharma, Admin</footer>
              </blockquote>
            </div>
          </div>
        </div>
        <div class="col-md-6">
          <div class="card border-0 shadow-sm">
            <div class="card-body">
              <blockquote class="blockquote mb-0">
                <p>"I love how easy it is to browse and search products. The interface is clean and responsive."</p>
                <footer class="blockquote-footer mt-2">Priya Desai, Shopper</footer>
              </blockquote>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>

  <!-- Footer -->
  <footer class="bg-white border-top py-4 text-center text-muted">
    <span>© <%= java.time.Year.now() %> PCMS. All rights reserved.</span>
  </footer>

</body>
</html>
