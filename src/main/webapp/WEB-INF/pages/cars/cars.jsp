<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Cars">

  <h1> Cars! </h1>

  <form method="POST" action="${pageContext.request.contextPath}/Cars">

    <!-- ADD -->
    <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
      <a href="${pageContext.request.contextPath}/AddCar" class="btn btn-primary btn-lg" type="submit"> Add car </a>
    </c:if>

    <!-- DELETE -->
    <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
      <button class="btn btn-danger" type="submit"> Delete cars </button>
    </c:if>



    <div class="container text-center">

      <c:forEach var="car" items="${car}">

        <div class="row">

          <!-- DELETE selector -->
          <div class="col">

            <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
              <input type="checkbox" name="car_ids" value="${car.id}" />
            </c:if>

          </div>

          <div class="col">
            ${car.licensePlate}
          </div>

          <div class="col">
            ${car.parkingSpot}
          </div>

          <div class="col">
            ${car.ownerName}
          </div>

          <div class="col">
            <img src="${pageContext.request.contextPath}/CarPhotos?id=${car.id}" width="48"/>
          </div>

          <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
            <div class="col">
              <a class="btn btn-secondary"
                 href="${pageContext.request.contextPath}/AddCarPhoto?id=${car.id}" role="button">Add photo</a>
            </div>
          </c:if>

          <!-- EDIT -->
          <div class="col">

            <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
              <a class="btn btn-secondary" href="${pageContext.request.contextPath}/EditCar?id=${car.id}">Edit Car</a>
            </c:if>

          </div>
        </div>

      </c:forEach>


      <br>
      <br>
      <h3> Free parking spots: ${numberOfFreeParkingSpots}</h3>

    </div>
  </form>

</t:pageTemplate>