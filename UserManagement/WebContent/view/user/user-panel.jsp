<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, java.time.LocalDate" %>
<%@ include file="../../include/header.jsp" %>
<%@ page import="es.uco.pw.data.dao.ReservationDAO" %>

<%
    // Retrieve user email from session
    HttpSession sessionObj = request.getSession(false);
    String userEmail = (sessionObj != null) ? (String) sessionObj.getAttribute("userEmail") : null;

    if (userEmail == null) {
        response.sendRedirect("user-login.jsp");
        return;
    }   
    String firstBookingDate = "N/A";
    String nextBookingDate = "N/A";
    ResultSet rsAll=null;
    LocalDate currentDate = LocalDate.now();

    try {ReservationDAO reservationDAO= new ReservationDAO();
        ResultSet rsFirst = reservationDAO.getFirstReservation(userEmail);

        if (rsFirst.next() && rsFirst.getDate("firstDate") != null) {
            firstBookingDate = rsFirst.getDate("firstDate").toString();
        }

        // Query to get the next booking date
        ResultSet rsNext = reservationDAO.getNextReservation(userEmail);
        if (rsNext.next() && rsNext.getDate("nextDate") != null) {
            nextBookingDate = rsNext.getDate("nextDate").toString();
        }
        
        rsAll=reservationDAO.getAllReservationsForUser(userEmail);

        //conn.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
%>
<%
    String message = request.getParameter("message");
    String messageClass = "";
    String messageText = "";
    

    if ("success".equals(message)) {
        messageClass = "alert-success";
        messageText = "Success";
    } else if ("error".equals(message)) {
        messageClass = "alert-danger";
        messageText = "Failed to manage reservation. Please try again.";
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>User Panel</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h1 class="text-center">Welcome, <%= userEmail %>!</h1>
        
        <!-- Display success or error message -->
        <% if (!messageText.isEmpty()) { %>
        <div class="alert <%= messageClass %> text-center" role="alert">
            <%= messageText %>
        </div>
        <% } %>
        
        <p class="text-center">Today's Date: <%= currentDate %></p>
        <p class="text-center">Your First Booking: <%= firstBookingDate %></p>
        <p class="text-center">Your Next Booking: <%= nextBookingDate %></p>
        <table class="table table-bordered table-striped">
                <thead class="thead-dark">
                    <tr>
                        <th>Reservation ID</th>
                        <th>User Id</th>
                        <th>Reservation Type</th>
                        <th>Number of Adults</th>
                        <th>Number of Children</th>
                        <th>Court Name</th>
                        <th>Duration (in mins)</th>
                        <th>Price+VAT</th>
                        <th>Discount</th>
                        <th>Date of Reservation</th>
                        <th>Voucher ID</th>
                        <th>Session Number</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        while (rsAll.next()) {
                            String reservationId = rsAll.getString("reservationId");
                            String userId = rsAll.getString("userId");
                            String reservationType = rsAll.getString("reservationType");
                            int numberOfAdults = rsAll.getInt("numberOfAdults");
                            int numberOfChildren = rsAll.getInt("numberOfChildren");
                            String courtName = rsAll.getString("courtName");
                            int duration = rsAll.getInt("duration");
                            float price=rsAll.getFloat("price");
                            float discount=rsAll.getFloat("discount");
                            String reservationDate = rsAll.getString("reservationDate");
                            int voucherId = rsAll.getInt("voucherId");
                            int sessionNumber = rsAll.getInt("session");
                    %>
                    <tr>
                        <td><%= reservationId %></td>
                        <td><%= userId %></td>
                        <td><%= reservationType %></td>
                        <td><%= numberOfAdults %></td>
                        <td><%= numberOfChildren %></td>
                        <td><%= courtName %></td>
                        <td><%= duration %></td>
                        <td><%= price %></td>
                        <td><%= discount %></td>
                        <td><%= reservationDate %></td>
                        <td><%= voucherId %></td>
                        <td><%= sessionNumber %></td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>

        <!-- User Options -->
        <div class="text-center mt-4">
            <a href="<%=request.getContextPath()%>/view/reservation/reservation-search.jsp" class="btn btn-success btn-lg mr-3">Search Reservations</a>
            <a href="<%=request.getContextPath()%>/view/court/court-search.jsp" class="btn btn-success btn-lg mr-3">Search Courts</a>
            <a href="<%=request.getContextPath()%>/reservations?action=new" class="btn btn-primary btn-lg mr-3">Make Reservation</a>
            <a href="<%=request.getContextPath()%>/vouchers?action=insert&userEmail=<%= userEmail %>" class="btn btn-primary btn-lg mr-3">Buy Voucher</a>
            <a href="<%=request.getContextPath()%>/view/reservation/reservation-edit-individual.jsp" class="btn btn-warning btn-lg">Change Reservation</a>
            <a href="<%=request.getContextPath()%>/view/reservation/reservation-edit-package.jsp" class="btn btn-warning btn-lg">Change Package Reservation</a>
            <a href="<%=request.getContextPath()%>/view/reservation/reservation-delete.jsp" class="btn btn-danger btn-lg">Delete Reservation</a>
        </div>
    </div>
</body>
</html>
