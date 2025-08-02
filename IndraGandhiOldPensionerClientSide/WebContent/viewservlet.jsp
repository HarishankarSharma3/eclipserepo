<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registered Pensioners</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
</head>
<body>
<div class="container">
    <h3 class="center-align" style="background-color:MediumSeaGreen;">Registered Pensioners</h3>

    <form method="post" action="">
        <label for="adhar">Enter Aadhaar Number:</label>
        <input type="text" name="adhar" id="adhar" required pattern="\d{12}" title="Enter a 12-digit Aadhaar number">
        <button type="submit" class="btn">Verify & Deposit</button>
    </form>
   
    <%
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String adhar = request.getParameter("adhar");

        try {
            Class.forName("org.postgresql.Driver");
            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/harry", "postgres", "137510");
            }

            if (adhar != null && !adhar.trim().isEmpty()) {
                adhar = adhar.trim();
                
                // Check if Aadhaar exists and fetch details
                String query = "SELECT * FROM client WHERE adhar = ?";
                ps = con.prepareStatement(query);
                ps.setString(1, adhar);
                rs = ps.executeQuery();

                if (rs.next()) {
                    int status = rs.getInt("status");
                    int existingAmount = rs.getInt("amount");
                    int age = rs.getInt("age");
                    String type = rs.getString("type");
                    
                    // Calculate deposit amount based on age and pension type
                    int depositAmount = calculatePensionAmount(age, type);
                    int newAmount = existingAmount + depositAmount;

                    // If status is not 1, update it to 1 and set approval to "✅"
                    if (status != 1) {
                        String updateStatusQuery = "UPDATE client SET status = 1, approve = '✅' WHERE adhar = ?";
                        PreparedStatement updateStatusPs = con.prepareStatement(updateStatusQuery);
                        updateStatusPs.setString(1, adhar);
                        updateStatusPs.executeUpdate();
                        updateStatusPs.close();
                    } else {
                        // Even if already verified, ensure approval shows ✅
                        String updateApproveQuery = "UPDATE client SET approve = '✅' WHERE adhar = ?";
                        PreparedStatement updateApprovePs = con.prepareStatement(updateApproveQuery);
                        updateApprovePs.setString(1, adhar);
                        updateApprovePs.executeUpdate();
                        updateApprovePs.close();
                    }

                    // Update the amount in the database
                    String updateQuery = "UPDATE client SET amount = ? WHERE adhar = ?";
                    PreparedStatement updatePs = con.prepareStatement(updateQuery);
                    updatePs.setInt(1, newAmount);
                    updatePs.setString(2, adhar);
                    updatePs.executeUpdate();
                    updatePs.close();

                    out.println("<h5 style='color: green; text-align: center;'>Aadhaar Verified & Pension Deposited: ₹ " + depositAmount + "</h5>");
                    out.println("<p style='text-align: center;'>Based on Age: " + age + " and Type: " + type + "</p>");
                    out.println("<p style='text-align: center; color: green; font-weight: bold;'>Approval Status: ✅</p>");
                } else {
                    out.println("<p style='color: red; text-align: center;'>Aadhaar not found!</p>");
                }
            }
            
    %>
    
    <%!
        // Function to calculate pension amount based on age and type
        private int calculatePensionAmount(int age, String type) {
            int baseAmount = 0;
            
            // Age based calculation
            if (age < 60) {
                baseAmount = 3000;
            } else if (age >= 60 && age < 70) {
                baseAmount = 5000;
            } else if (age >= 70 && age < 80) {
                baseAmount = 7000;
            } else {
                baseAmount = 8000;
            }
            
            // Type based adjustments
            if ("Old Age".equals(type)) {
                // No additional adjustment for Old Age
            } else if ("Widow".equals(type)) {
                baseAmount += 1000; // Additional 1000 for Widow pension
            } else if ("Disability".equals(type)) {
                baseAmount += 2000; // Additional 2000 for Disability pension
            } else if ("Family".equals(type)) {
                baseAmount += 500;  // Additional 500 for Family pension
            }
            
            return baseAmount;
        }
    %>
<% 
   String fetchAll = "SELECT * FROM client";
            ps = con.prepareStatement(fetchAll);
            rs = ps.executeQuery();
            %>
           
       <h1 class="text-center text-2xl font-bold text-black mb-4">Terms and Conditions</h1>
        <p class="text-lg text-gray-800 leading-relaxed">
            In exercise of the powers conferred by Section 6A of the Employees' Provident Funds and Miscellaneous
            Provisions Act, 1952 (19 of 1952), the Central Government hereby makes the following Scheme, namely:
            <br><br>
            1. <strong>Short title, commencement, and application:</strong> This Scheme may be called the Employees' Pension Scheme, 1995.
            <br>
            2. <strong>Definitions:</strong> In this Scheme unless the context otherwise requires:
            <ul class="list-disc pl-6 mt-2">
                <li><strong>Act:</strong> The Employees' Provident Funds and Miscellaneous Provisions Act, 1952 (19 of 1952).</li>
                <li><strong>Actual service:</strong> The aggregate period of service rendered from the 16th November, 1995...</li>
                <li><strong>Commissioner:</strong> A Commissioner for Employees' Provident Funds appointed under Section 5D of the Act.</li>
                <li><strong>Contributory service:</strong> The period of 'actual service' rendered by a member...</li>
                <li><strong>Eligible member:</strong> An employee who is eligible to join the "Employees' Pension Scheme".</li>
            </ul>
        </p>
        
        <div class="card-panel blue lighten-4">
            <h5>Pension Amount Structure</h5>
            <table class="striped">
                <thead>
                    <tr>
                        <th>Age Group</th>
                        <th>Base Amount (₹)</th>
                    </tr>
                </thead>
                <tbody>
                    <tr><td>Below 60 years</td><td>₹ 3,000</td></tr>
                    <tr><td>60-69 years</td><td>₹ 5,000</td></tr>
                    <tr><td>70-79 years</td><td>₹ 7,000</td></tr>
                    <tr><td>80+ years</td><td>₹ 8,000</td></tr>
                </tbody>
                <thead>
                    <tr>
                        <th>Pension Type</th>
                        <th>Additional Amount (₹)</th>
                    </tr>
                </thead>
                <tbody>
                    <tr><td>Old Age</td><td>₹ 0</td></tr>
                    <tr><td>Widow</td><td>₹ 1,000</td></tr>
                    <tr><td>Disability</td><td>₹ 2,000</td></tr>
                    <tr><td>Family</td><td>₹ 500</td></tr>
                </tbody>
            </table>
        </div>
            
    <h4 class="center-align">All Registered Pensioners</h4>
    <table class="striped">
        <thead>
        <tr>
            <th>Name</th>
            <th>Aadhaar Number</th>
            <th>Date of Birth</th>
            <th>Gender</th>
            <th>Type</th>
            <th>Age</th>
            <th>Approval</th>
            <th>Entry Date</th>
            <th>Status</th>
            <th>Amount</th>
        </tr>
        </thead>
        <tbody>

        <%
            while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getString("name") %></td>
            <td><%= rs.getString("adhar") %></td>
            <td><%= rs.getString("dob") %></td>
            <td><%= rs.getString("gender") %></td>
            <td><%= rs.getString("type") %></td>
            <td><%= rs.getInt("age") %></td>
            <td style="font-weight: bold;">
                <%= rs.getString("approve") != null && rs.getString("approve").equals("✅") ? "✅" : "Pending" %>
            </td>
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
        %>

        </tbody>
    </table>

    <%
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
            e.printStackTrace();
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
    %> 
    <div class="center-align">
        <a href="main.jsp" class="btn">Back to Dashboard</a>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>

</body>
</html>