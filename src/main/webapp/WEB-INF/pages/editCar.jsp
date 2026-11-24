<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="EditCar">

  <h1> Edit a car: </h1>

  <div class="container text-center">

    <form class="needs-validation" novalidate method="post" action="${pageContext.request.contextPath}/EditCar">

      <label> License plate: </label>
      <input type="text" name="license_plate" class="form-control" value="${car.licensePlate}" required>
      <div class="invalid-feedback">
        Your LICENSE PLATE is required.
      </div>

      <br>
      <br>

      <label> Parking spot: </label>
      <input type="text" name="parking_spot" class="form-control" value="${car.parkingSpot}" required>
      <div class="invalid-feedback">
        PARKING SPOT is required.
      </div>

      <br>
      <br>

      <label> Owner: </label>
      <select name="owner_id" class="form-select" required>

          <c:forEach var="user" items="${users}" varStatus="status">
            <option value="${user.id}" ${car.ownerName eq user.username ? 'selected' : ''}> ${user.username} </option>
          </c:forEach>
      </select>
      <div class="invalid-feedback">
        OWNER is required.
      </div>

      <br>
      <br>

      <input class="btn btn-primary btn-lg" type="submit">

      <input type="hidden" name="car_id" value="${car.id}" />

    </form>

  </div>

</t:pageTemplate>