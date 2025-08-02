<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Factorial Using AJAX</title>
<script>
    function getFactorial() {
        var num = document.getElementById("fno").value; // Get the input value
        
        // Check if the input is valid
        if (num === "" || isNaN(num) || num < 0) {
            alert("Please enter a valid positive number");
            return;
        }

        var xhr = new XMLHttpRequest(); // Create AJAX request
        xhr.onreadystatechange = function() {
            if (xhr.readyState == 4 && xhr.status == 200) { // If request successful
                document.getElementById("result").innerHTML = "Factorial: " + xhr.responseText;
            }
        };
        
        xhr.open("GET", "FactorialServlet?number=" + num, true); // Send request to servlet
        xhr.send();
    }
</script>
</head>
<body>
<h3>Welcome to Client page</h3>
    <h2>Factorial Calculation Using AJAX</h2>
    
    <table border="4" bgcolor="cyan">
        <tr>
            <td>Enter Number:</td>
            <td><input type="text" id="fno" name="fno"></td>
        </tr>
        <tr>
            <td colspan="2">
                <button type="button" onclick="getFactorial()">Get Factorial</button>
                <a href=stateData>Get State </a>
                
      </td>
      <td><a href=SendData> Send Xml</a></td>
      
        </tr>
    </table>

    <h3 id="result"></h3> <!-- Result will be displayed here -->
</body>
</html>
