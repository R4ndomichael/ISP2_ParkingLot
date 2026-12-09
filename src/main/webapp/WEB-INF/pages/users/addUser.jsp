<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="AddUser">

  <h1> Add a user: </h1>

  <div class="container text-center">

    <form class="needs-validation" novalidate method="post" action="${pageContext.request.contextPath}/AddUser">

      <label> Username: </label>
      <input type="text" name="username" class="form-control" required>
      <div class="invalid-feedback">
        Username is required.
      </div>

      <br>
      <br>

      <label> Email: </label>
      <input type="email" name="email" class="form-control" required>
      <div class="invalid-feedback">
        Email is required.
      </div>

      <br>
      <br>

      <label> Password: </label>
      <input type="password" name="password" class="form-control" required>
      <div class="invalid-feedback">
        Password is required.
      </div>

      <br>
      <br>

      <label> Groups: </label>
      <select name="user_groups" class="form-select" multiple required>

        <c:forEach var="user_group" items="${userGroups}" varStatus="status">
          <option value="${user_group}"> ${user_group} </option>
        </c:forEach>
      </select>
      <div class="invalid-feedback">
        User group is required.
      </div>

      <br>
      <br>

      <input class="btn btn-primary btn-lg" type="submit">

    </form>

  </div>

</t:pageTemplate>