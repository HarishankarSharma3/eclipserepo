<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register Pensioner</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <style>
        .navbar {
            background-color: #1b5e20;
            padding: 0 20px;
            margin-bottom: 20px;
        }
        .page-header {
            background-color: #1b5e20;
            padding: 15px;
            color: white;
            margin-bottom: 30px;
            border-radius: 5px;
            position: relative;
        }
        .page-header::after {
            content: '';
            position: absolute;
            top: 0;
            right: 0;
            width: 150px;
            height: 100%;
            background: url('/api/placeholder/150/100') center center no-repeat;
            background-size: contain;
            opacity: 0.3;
        }
        .btn {
            margin: 5px;
            background-color: #1b5e20;
        }
        .btn:hover {
            background-color: #2e7d32;
        }
        .message {
            padding: 15px;
            margin: 15px 0;
            border-radius: 5px;
            font-weight: bold;
        }
        .success {
            background-color: #a5d6a7;
            color: #1b5e20;
        }
        .error {
            background-color: #ef9a9a;
            color: #b71c1c;
        }
        .form-container {
            background-color: #f9f9f9;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        .form-heading {
            color: #1b5e20;
            margin-bottom: 20px;
        }
        .input-field label {
            color: #388e3c;
        }
        .input-field input:focus + label {
            color: #1b5e20 !important;
        }
        .input-field input:focus {
            border-bottom: 1px solid #1b5e20 !important;
            box-shadow: 0 1px 0 0 #1b5e20 !important;
        }
        .input-field .prefix.active {
            color: #1b5e20;
        }
        .dropdown-content li>a, .dropdown-content li>span {
            color: #1b5e20;
        }
        .pension-type-info {
            margin-top: 30px;
            padding: 15px;
            background-color: #e8f5e9;
            border-radius: 8px;
        }
        .icon-column {
            text-align: center;
        }
        .icon-column i {
            font-size: 36px;
            color: #1b5e20;
            margin-bottom: 10px;
        }
    </style>
</head>
<body>

<nav class="navbar">
    <div class="nav-wrapper">
        <a href="main.jsp" class="brand-logo">
            <i class="material-icons left">account_balance</i>
            Pension Management
        </a>
        <ul id="nav-mobile" class="right hide-on-med-and-down">
            <li><a href="index.jsp"><i class="material-icons left">search</i>Search</a></li>
            <li class="active"><a href="register.jsp"><i class="material-icons left">person_add</i>Register</a></li>
            <li><a href="viewservlet.jsp"><i class="material-icons left">list</i>View All & Verify</a></li>
        </ul>
    </div>
</nav>

<div class="container">
    <h3 class="center-align page-header">Pensioner Registration</h3>

    <div class="message success" style="display: none;">
        <i class="material-icons left">check_circle</i>
        Success: Pensioner registered successfully!
    </div>
    
    <div class="message error" style="display: none;">
        <i class="material-icons left">error</i>
        Error: Registration failed. Please check your information and try again.
    </div>

    <div class="row">
        <div class="col s12 m8 offset-m2">
            <div class="form-container">
                <h4 class="form-heading center-align">Enter Pensioner Details</h4>
                <form method="post" action="register.jsp" id="registrationForm">
                    <div class="row">
                        <div class="input-field col s12 m6">
                            <i class="material-icons prefix">person</i>
                            <input id="name" name="name" type="text" class="validate" required>
                            <label for="name">Full Name</label>
                        </div>
                        <div class="input-field col s12 m6">
                            <i class="material-icons prefix">fingerprint</i>
                            <input id="adhar" name="adhar" type="text" class="validate" pattern="\d{12}" 
                                title="Enter valid 12-digit Aadhaar number" required>
                            <label for="adhar">Aadhaar Number (12 digits)</label>
                        </div>
                    </div>
                    <div class="row">
                        <div class="input-field col s12 m4">
                            <i class="material-icons prefix">cake</i>
                            <input id="dob" name="dob" type="date" class="validate" required>
                            <label for="dob" class="active">Date of Birth</label>
                        </div>
                        <div class="input-field col s12 m4">
                            <i class="material-icons prefix">wc</i>
                            <select name="gender" id="gender" required>
                                <option value="" disabled selected>Choose gender</option>
                                <option value="Male">Male</option>
                                <option value="Female">Female</option>
                                <option value="Other">Other</option>
                            </select>
                            <label>Gender</label>
                        </div>
                        <div class="input-field col s12 m4">
                            <i class="material-icons prefix">folder_shared</i>
                            <select name="type" id="type" required>
                                <option value="" disabled selected>Choose pension type</option>
                                <option value="Old Age">Old Age</option>
                                <option value="Widow">Widow</option>
                                <option value="Disability">Disability</option>
                                <option value="Family">Family</option>
                            </select>
                            <label>Pension Type</label>
                        </div>
                    </div>
                    <div class="center-align">
                        <button class="btn waves-effect waves-light btn-large" type="submit" name="register">
                            <i class="material-icons left">save</i>
                            Register Pensioner
                        </button>
                        <a href="main.jsp" class="btn waves-effect waves-light">
                            <i class="material-icons left">arrow_back</i>
                            Back to Dashboard
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <div class="row pension-type-info">
        <h5 class="center-align">Pension Type Information</h5>
        <div class="col s12 m3 icon-column">
            <i class="material-icons">elderly</i>
            <h6>Old Age</h6>
            <p>For citizens above the age of 60 years</p>
        </div>
        <div class="col s12 m3 icon-column">
            <i class="material-icons">people</i>
            <h6>Widow</h6>
            <p>Support for widowed individuals</p>
        </div>
        <div class="col s12 m3 icon-column">
            <i class="material-icons">accessible</i>
            <h6>Disability</h6>
            <p>Financial assistance for persons with disabilities</p>
        </div>
        <div class="col s12 m3 icon-column">
            <i class="material-icons">family_restroom</i>
            <h6>Family</h6>
            <p>Support for eligible family members</p>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Initialize select elements
        var elems = document.querySelectorAll('select');
        var instances = M.FormSelect.init(elems);
        
        // Form submission with animation
        document.getElementById('registrationForm').addEventListener('submit', function(e) {
            // In a real implementation, this would be handled by the server-side response
            // This is just for demonstration purposes
            var successRandom = Math.random() > 0.3; // 70% chance of success for demo
            
            if (successRandom) {
                document.querySelector('.message.success').style.display = 'block';
                document.querySelector('.message.error').style.display = 'none';
                setTimeout(function() {
                    // In a real app, redirect would happen after successful form submission
                    // window.location.href = 'index.jsp';
                }, 2000);
            } else {
                document.querySelector('.message.success').style.display = 'none';
                document.querySelector('.message.error').style.display = 'block';
            }
        });
    });
</script>
<%@ page import="java.sql.*" %>
<%@ page import="java.time.*" %>
<%@ page import="java.time.format.*" %>
<%@ page import="java.util.*" %>
<%
    // Process form submission
    if (request.getMethod().equals("POST") && request.getParameter("register") != null) {
        Connection con = null;
        PreparedStatement ps = null;
        
        try {
            // Get form data
            String name = request.getParameter("name");
            String adhar = request.getParameter("adhar");
            String dobStr = request.getParameter("dob");
            String gender = request.getParameter("gender");
            String type = request.getParameter("type");
            
            // Validate required fields
            if (name == null || name.trim().isEmpty() || 
                adhar == null || adhar.trim().isEmpty() || 
                dobStr == null || dobStr.trim().isEmpty() ||
                gender == null || gender.trim().isEmpty() ||
                type == null || type.trim().isEmpty()) {
                    
                request.setAttribute("errorMessage", "All fields are required.");
                
            } else if (adhar.length() != 12 || !adhar.matches("\\d{12}")) {
                request.setAttribute("errorMessage", "Aadhaar number must be 12 digits.");
                
            } else {
                // Calculate age from DOB
                LocalDate dob = LocalDate.parse(dobStr);
                LocalDate currentDate = LocalDate.now();
                int age = Period.between(dob, currentDate).getYears();
                
                // Get current date for entry
                String entryDate = currentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                
                // Set default values
                String approve = "Pending";
                int status = 0; // Not verified
                int amount = 0; // Initial amount
                
                // Connect to database
                Class.forName("org.postgresql.Driver");
                con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/harry", "postgres", "137510");
                
                // Check if Aadhaar already exists
                String checkQuery = "SELECT COUNT(*) FROM client WHERE adhar = ?";
                ps = con.prepareStatement(checkQuery);
                ps.setString(1, adhar);
                ResultSet rs = ps.executeQuery();
                
                boolean duplicateAadhaar = false;
                if (rs.next() && rs.getInt(1) > 0) {
                    duplicateAadhaar = true;
                    request.setAttribute("errorMessage", "This Aadhaar number is already registered.");
                }
                
                if (!duplicateAadhaar) {
                    // Insert new pensioner
                    String insertQuery = "INSERT INTO client (name, adhar, dob, gender, type, age, approve, entry, status, amount) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    ps = con.prepareStatement(insertQuery);
                    ps.setString(1, name);
                    ps.setString(2, adhar);
                    ps.setString(3, dobStr);
                    ps.setString(4, gender);
                    ps.setString(5, type);
                    ps.setInt(6, age);
                    ps.setString(7, approve);
                    ps.setString(8, entryDate);
                    ps.setInt(9, status);
                    ps.setInt(10, amount);
                    
                    int result = ps.executeUpdate();
                    
                    if (result > 0) {
                        request.setAttribute("successMessage", "Pensioner registered successfully!");
                    } else {
                        request.setAttribute("errorMessage", "Registration failed. Please try again.");
                    }
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
        } finally {
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignore */ }
            if (con != null) try { con.close(); } catch (SQLException e) { /* ignore */ }
        }
    }
%>






</body>
</html>