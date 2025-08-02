<%@ page import="java.sql.*" %>
<%
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    String searchName = request.getParameter("searchName");

    try {
        Class.forName("org.postgresql.Driver");
        con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/harry", "postgres", "137510");

        if (searchName != null && !searchName.trim().isEmpty()) {
            String query = "SELECT * FROM client WHERE LOWER(name) LIKE LOWER(?) OR adhar LIKE ?";
            ps = con.prepareStatement(query);
            ps.setString(1, "%" + searchName + "%");
            ps.setString(2, "%" + searchName + "%");
        } else {
            ps = con.prepareStatement("SELECT * FROM client");
        }

        rs = ps.executeQuery();
        boolean found = false;

        while (rs.next()) {
            found = true;
%>
    <tr>
        <td><%= rs.getString("name") %></td>
        <td><%= rs.getString("adhar") %></td>
        <td><%= rs.getString("dob") %></td>
        <td><%= rs.getString("gender") %></td>
        <td><%= rs.getString("type") %></td>
        <td><%= rs.getInt("age") %></td>
        <td><%= rs.getString("approve") %></td>
        <td><%= rs.getString("entry") %></td>
        <td style="color: green; font-weight: bold;">
            <%= rs.getInt("status") == 1 ? "Verified" : "Not Verified" %>
        </td>
        <td style="font-weight: bold; color: blue;">
            ₹ <%= rs.getInt("amount") %>
        </td>
    </tr>
<%
        }

        if (!found) {
%>
    <tr>
        <td colspan="10" class="center-align" style="color: red; font-weight: bold;">No results found for '<%= searchName %>'</td>
    </tr>
<%
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (rs != null) rs.close();
        if (ps != null) ps.close();
        if (con != null) con.close();
    }
%>
