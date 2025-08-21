<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ include file="../../include/header.jsp" %>
<%@ page import="es.uco.pw.data.dao.ReservationDAO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Panel</title>
    <!-- Include Bootstrap CSS for styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
    <!-- Main Container -->
    <div class="container mt-5">
        <h1 class="text-center">Welcome to the Admin Panel</h1>
        
        <!-- Display success or error messages based on query parameters -->
        <%
            String message = request.getParameter("message");
            String messageClass = "";
            String messageText = "";

            if ("success".equals(message)) {
                messageClass = "alert-success";
                messageText = "Success!";
            } else if ("error".equals(message)) {
                messageClass = "alert-danger";
                messageText = "Failed to manage court. Please try again.";
            } else if ("notfound".equals(message)) {
                messageClass = "alert-warning";
                messageText = "Court not found. Please enter a valid court name.";
            }
        %>
        <% if (messageText != null && !messageText.isEmpty()) { %>
        <div class="alert <%= messageClass %> text-center" role="alert">
            <%= messageText %>
        </div>
        <% } %>

        <!-- Section to display client booking overview -->
        <p class="text-center">Client Booking Overview:</p>

        <div class="mt-4">
            <%
                // Initialize necessary objects and variables
                ResultSet rs = null;
                try {
                    ReservationDAO reservationDAO = new ReservationDAO();
                    rs = reservationDAO.getReservationsForAdmin();
            %>

            <!-- Booking Data Table -->
            <table class="table table-bordered table-striped">
                <thead class="thead-dark">
                    <tr>
                        <th>Client Name</th>
                        <th>First Booking Date</th>
                        <th>Number of Bookings</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        while (rs.next()) {
                            String clientName = rs.getString("clientName");
                            String firstBookingDate = rs.getString("firstBookingDate");
                            int numberOfBookings = rs.getInt("numberOfBookings");
                    %>
                    <tr>
                        <td><%= clientName %></td>
                        <td><%= firstBookingDate %></td>
                        <td><%= numberOfBookings %></td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>

            <%
                } catch (Exception e) {
                    e.printStackTrace();
            %>
                <p class="text-danger">Error fetching client booking data.</p>
            <%
                } finally {
                    if (rs != null) try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
                }
            %>
        </div>
    </div>

    <hr>

    <!-- Admin Panel Navigation Section -->
    <div class="container text-center mt-5">
        <h1>Admin System Management</h1>
        <p>Select an option below to manage the system:</p>

        <!-- Navigation Buttons -->
        <div class="mt-4">
            <!-- Manage Courts -->
            <a href="<%=request.getContextPath()%>/courts?action=list" class="btn btn-primary btn-lg mr-3">Manage Courts</a>

            <!-- Manage Materials -->
            <a href="<%=request.getContextPath()%>/materials?action=list" class="btn btn-success btn-lg mr-3">Manage Materials</a>

            <!-- Delete Future Bookings -->
            <a href="<%=request.getContextPath()%>/view/reservation/reservation-delete-admin.jsp" class="btn btn-danger btn-lg">Delete Future Bookings</a>
        </div>
    </div>
</body>
</html>

