<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Search Pensioners</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
   <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body>
<div class="container">
    <h3 class="center-align" style="background-color: MediumSeaGreen; padding: 10px;">Search Pensioners</h3>

    <!-- Search Form -->
    <div class="input-field" style="position: relative;">
    <input type="text" id="searchName" placeholder="Enter name or Aadhaar..." 
           onkeyup="fetchSuggestions()" autocomplete="off">
    <div id="suggestions" style="position: absolute; width: 100%; z-index: 1000;"></div>
    <button onclick="searchData()" class="btn">Search</button>
</div>

    <!-- Table for Results -->
    <h4 class="center-align">Search Results</h4>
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
        <tbody id="resultTable">
        <!-- Results will be inserted here via AJAX -->
        </tbody>
    </table>
</div>

<script>
//Add these functions to your index.jsp inside the <script> tags

//Variables for the delay timer
let typingTimer;
const doneTypingInterval = 300; // milliseconds

function fetchSuggestions() {
 clearTimeout(typingTimer);
 
 let name = document.getElementById("searchName").value.trim();
 
 if (name.length < 2) {
     document.getElementById("suggestions").innerHTML = "";
     return;
 }
 
 // Start timer to delay the search
 typingTimer = setTimeout(function() {
     $.ajax({
         url: "search_suggestions.jsp",
         method: "GET",
         data: { searchQuery: name },
         success: function(response) {
             $("#suggestions").html(response);
             // Make suggestions visible only when we have some
             if(response.trim() !== "") {
                 $("#suggestions").show();
             } else {
                 $("#suggestions").hide();
             }
         },
         error: function() {
             $("#suggestions").html("<ul class='collection' style='position: absolute; width: 100%; z-index: 1000; margin-top: 0; background-color: white;'><li class='collection-item' style='padding: 10px; color: red;'>Error fetching suggestions</li></ul>");
         }
     });
 }, doneTypingInterval);
}

function selectSuggestion(value) {
 document.getElementById("searchName").value = value;
 document.getElementById("suggestions").innerHTML = "";
 // Search immediately when a suggestion is selected
 searchData();
}

//Function to search when user clicks search button
function searchData() {
 let name = document.getElementById("searchName").value.trim();
 
 $.ajax({
     url: "search_results.jsp",
     method: "GET",
     data: { searchName: name },
     success: function(response) {
         $("#resultTable").html(response);
         $("#suggestions").hide();
     },
     error: function() {
         $("#resultTable").html("<tr><td colspan='10' class='center-align' style='color: red; font-weight: bold;'>Error fetching results</td></tr>");
     }
 });
}

//Add this to document ready or at the end of your script
$(document).click(function(e) {
 if (!$(e.target).closest('#searchName, #suggestions').length) {
     $("#suggestions").hide();
 }
});
  
</script>

</body>
</html>
