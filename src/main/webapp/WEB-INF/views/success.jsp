<%@ page import="java.util.List" %>
<%@ page import="com.mickey.FlightBookingApplication.entity.Flight" %>
<html>
<head>
    <title> Flight Results </title>
</head>
<body>

<%
    List<Flight> flightList = (List<Flight>) request.getAttribute("listOfSearchedFlight");
%>

<%
    for (Flight flight : flightList) {
%>
<h1> The Flight number is: <%= flight.getFlightNo() %>
</h1>
<h1> The Flight source is: <%= flight.getSource() %>
</h1>
<h1> The Flight destination is: <%= flight.getDestination() %>
</h1>

<%
    }
%>

</body>
</html>