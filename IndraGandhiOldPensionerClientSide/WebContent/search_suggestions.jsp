<%-- search_suggestions.jsp --%>
<%@ page import="java.sql.*" %>
<%
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    String searchQuery = request.getParameter("searchQuery");

    try {
        Class.forName("org.postgresql.Driver");
        con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/harry", "postgres", "137510");

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String sql = "SELECT name, adhar FROM client WHERE LOWER(name) LIKE LOWER(?) OR adhar LIKE ? LIMIT 5";
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchQuery + "%");
            ps.setString(2, "%" + searchQuery + "%");
            rs = ps.executeQuery();

            out.println("<ul class='collection' style='position: absolute; width: 100%; z-index: 1000; margin-top: 0; background-color: white;'>");
            boolean hasResults = false;
            
            while (rs.next()) {
                hasResults = true;
                String name = rs.getString("name");
                String adhar = rs.getString("adhar");
                String fullSuggestion = name + " - " + adhar;
                
                out.println("<li class='collection-item' style='cursor: pointer; padding: 10px;' onclick='selectSuggestion(\"" + 
                            fullSuggestion.replace("\"", "&quot;") + "\")'>" + fullSuggestion + "</li>");
            }
            
            if (!hasResults) {
                out.println("<li class='collection-item' style='padding: 10px;'>No matches found</li>");
            }
            
            out.println("</ul>");
        }
    } catch (Exception e) {
        out.println("<ul class='collection' style='position: absolute; width: 100%; z-index: 1000; margin-top: 0; background-color: white;'>");
        out.println("<li class='collection-item' style='padding: 10px; color: red;'>Error: " + e.getMessage() + "</li>");
        out.println("</ul>");
    } finally {
        if (rs != null) rs.close();
        if (ps != null) ps.close();
        if (con != null) con.close();
    }
%>