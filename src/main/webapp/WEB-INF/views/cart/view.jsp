<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8"/>
  <title>Your Cart - PCMS</title>
  <link href="<c:url value='/resources/css/mainstyle.css'/>" rel="stylesheet"/>
  <link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
    rel="stylesheet"/>
</head>
<body>
  <div class="container py-4">
    <h4>Your cart</h4>
    <c:if test="${empty cart.cartItems}">
      <div class="alert alert-info">
        Your cart is empty.
        <a href="<c:url value='/user/dashboard'/>">Continue shopping</a>
      </div>
    </c:if>

    <c:if test="${not empty cart.cartItems}">
      <table class="table">
        <thead>
          <tr>
            <th>Product</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Subtotal</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <c:forEach items="${cart.cartItems}" var="ci">
            <tr>
              <td>${ci.product.name}</td>
              <td>₹ ${ci.product.price}</td>
              <td>
                <form method="post"
                      action="<c:url value='/cart/update'/>"
                      class="d-flex gap-2">
                  <input type="hidden"
                         name="cartItemId"
                         value="${ci.id}"/>
                  <input type="number"
                         name="qty"
                         class="form-control w-25"
                         value="${ci.quantity}"
                         min="0"/>
                  <button class="btn btn-sm btn-outline-primary">
                    Update
                  </button>
                </form>
              </td>
              <!-- simplified multiplication -->
              <td>₹ ${ci.product.price * ci.quantity}</td>
              <td>
                <a class="btn btn-sm btn-danger"
                   href="<c:url value='/cart/remove/${ci.id}'/>">
                  Remove
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>

      <div class="d-flex justify-content-end align-items-center gap-3">
        <h5>Total: ₹ ${cart.totalAmount}</h5>
        <a class="btn btn-success"
           href="<c:url value='/checkout'/>">
          Checkout
        </a>
      </div>
    </c:if>
  </div>
</body>
</html>
