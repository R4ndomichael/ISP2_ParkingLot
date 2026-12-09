<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="EditUser">

  <h1> Edit user: </h1>

  <div class="container text-center">

    <form class="needs-validation" novalidate method="post" action="${pageContext.request.contextPath}/EditUser">

      <label> Username: </label>
      <input type="text" name="username" class="form-control" value="${user.username}" required>
      <div class="invalid-feedback">
        Username is required.
      </div>

      <br>
      <br>

      <label> Email: </label>
      <input type="email" name="email" class="form-control" value="${user.email}" required>
      <div class="invalid-feedback">
        Email is required.
      </div>

      <br>
      <br>

      <label> Password: </label>
      <input type="password" name="password" class="form-control" placeholder="Lasa gol pentru a pastra parola.">

      <br>
      <br>

      <label> Groups: </label>
      <select name="user_groups" class="form-select" multiple required>

        <c:forEach var="user_group" items="${userGroups}" varStatus="status">
          <option value="${user_group}" ${selectedUserGroups.contains(user_group) ? 'selected' : ''}> ${user_group} </option>
        </c:forEach>
      </select>
      <div class="invalid-feedback">
        User group is required.
      </div>

      <br>
      <br>

      <input class="btn btn-primary btn-lg" type="submit">

      <input type="hidden" name="user_id" value="${user.id}" />

    </form>

  </div>

</t:pageTemplate>