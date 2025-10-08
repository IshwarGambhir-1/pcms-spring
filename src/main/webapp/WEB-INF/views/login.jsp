<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login | Product Catalog</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/style.css?v=20251005.1">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/mainstyle.css?v=20251005.1">
</head>
<body>
	<header class="nav" role="banner">
		<div class="brand">
			<a href="${pageContext.request.contextPath}/" class="logo"
				aria-hidden="true"></a>
			<div>
				<a href="${pageContext.request.contextPath}/">Product Catalog</a>
			</div>
		</div>
	</header>

	<main class="hero" role="main" aria-labelledby="signin-heading">
		<section class="hero-card">
			<div class="card small">
				<h2 id="signin-heading">Sign in</h2>

				<form action="${pageContext.request.contextPath}/login"
					method="post">
					<label for="email">Email</label> <input id="email" name="email"
						required autocomplete="email" /> <label for="password">Password</label>
					<input id="password" name="password" type="password" required
						autocomplete="current-password" />

					<button type="submit">Login</button>
				</form>


				<p class="muted">
					New here? <a href="${pageContext.request.contextPath}/register">Create
						an account</a>
				</p>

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
		<span>© <%= java.time.Year.now().getValue() %> Product Catalog
		</span>
	</footer>

	<script>try{document.getElementById('username')?.focus();}catch(e){}</script>
</body>
</html>
