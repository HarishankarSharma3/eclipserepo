<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Pension Management System</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <style>
        .navbar {
            background-color: #1b5e20;
            padding: 0 20px;
            margin-bottom: 20px;
        }
        .welcome-header {
            background-color: #1b5e20;
            padding: 20px;
            color: white;
            margin-bottom: 40px;
            border-radius: 5px;
            position: relative;
            overflow: hidden;
        }
        .welcome-header::after {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: url('/api/placeholder/1200/300') right center no-repeat;
            background-size: contain;
            opacity: 0.2;
            z-index: 0;
        }
        .welcome-content {
            position: relative;
            z-index: 1;
        }
        .action-card {
            height: 320px;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            transition: transform 0.3s ease;
            position: relative;
            overflow: hidden;
        }
        .action-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 17px 0 rgba(0,0,0,0.2), 0 6px 20px 0 rgba(0,0,0,0.19);
        }
        .card-action {
            margin-top: auto;
            background-color: rgba(27, 94, 32, 0.05);
            padding: 16px !important;
        }
        .icon-block {
            text-align: center;
            padding: 20px 0;
        }
        .icon-block i {
            font-size: 48px;
            color: #1b5e20;
        }
        .card-image-container {
            height: 160px;
            display: flex;
            justify-content: center;
            align-items: center;
            overflow: hidden;
            background-color: #f5f5f5;
        }
        .card-image-container img {
            max-width: 100%;
            max-height: 100%;
        }
        .footer {
            background-color: #1b5e20;
            color: white;
            padding: 20px 0;
            margin-top: 40px;
        }
        .btn {
            background-color: #1b5e20;
        }
        .btn:hover {
            background-color: #2e7d32;
        }
        .stats-card {
            padding: 15px;
            margin: 10px 0 30px 0;
            border-radius: 4px;
            background-color: #e8f5e9;
        }
        .stats-number {
            font-size: 32px;
            font-weight: bold;
            color: #1b5e20;
        }
        .stats-label {
            color: #388e3c;
            font-size: 16px;
        }
    </style>
</head>
<body>

<nav class="navbar">
    <div class="nav-wrapper">
        <a href="#" class="brand-logo">
            <i class="material-icons left">account_balance</i>
            Pension Management
        </a>
        <ul id="nav-mobile" class="right hide-on-med-and-down">
            <li><a href="register.jsp"><i class="material-icons left">person_add</i>Register</a></li>
            <li><a href="index.jsp"><i class="material-icons left">search</i>Search</a></li>
            <li><a href="viewservlet.jsp"><i class="material-icons left">list</i>View All & Verify</a></li>
        </ul>
    </div>
</nav>

<div class="container">
    <div class="welcome-header center-align">
        <div class="welcome-content">
            <h3>Welcome to Pension Management System</h3>
            <p class="flow-text">Efficient management of pension benefits for citizens</p>
        </div>
    </div>

    <div class="row">
        <div class="col s12 m4">
            <div class="stats-card center-align">
                <div class="stats-number">2,854</div>
                <div class="stats-label">Registered Pensioners</div>
            </div>
        </div>
        <div class="col s12 m4">
            <div class="stats-card center-align">
                <div class="stats-number">₹8,000</div>
                <div class="stats-label">Maximum Pension</div>
            </div>
        </div>
        <div class="col s12 m4">
            <div class="stats-card center-align">
                <div class="stats-number">4</div>
                <div class="stats-label">Pension Types</div>
            </div>
        </div>
    </div>

    <div class="row">
        <div class="col s12 m4">
            <div class="card action-card">
                <div class="card-image-container">
                    <img src="/api/placeholder/200/160" alt="Register pensioner" />
                </div>
                <div class="card-content">
                    <div class="icon-block">
                        <i class="material-icons">person_add</i>
                    </div>
                    <span class="card-title center-align">Register</span>
                    <p class="center-align">Register a new pensioner into the system</p>
                </div>
                <div class="card-action center-align">
                    <a href="register.jsp" class="btn waves-effect waves-light">Register Pensioner</a>
                </div>
            </div>
        </div>
        
        <div class="col s12 m4">
            <div class="card action-card">
                <div class="card-image-container">
                    <img src="/api/placeholder/200/160" alt="Search pensioners" />
                </div>
                <div class="card-content">
                    <div class="icon-block">
                        <i class="material-icons">search</i>
                    </div>
                    <span class="card-title center-align">Search</span>
                    <p class="center-align">Search for existing pensioners in the database</p>
                </div>
                <div class="card-action center-align">
                    <a href="index.jsp" class="btn waves-effect waves-light">Search Pensioners</a>
                </div>
            </div>
        </div>
        
        <div class="col s12 m4">
            <div class="card action-card">
                <div class="card-image-container">
                    <img src="/api/placeholder/200/160" alt="View all pensioners" />
                </div>
                <div class="card-content">
                    <div class="icon-block">
                        <i class="material-icons">list</i>
                    </div>
                    <span class="card-title center-align">View All</span>
                    <p class="center-align">View and verify all registered pensioners</p>
                </div>
                <div class="card-action center-align">
                    <a href="viewservlet.jsp" class="btn waves-effect waves-light">View & Verify</a>
                </div>
            </div>
        </div>
    </div>

    <div class="row">
        <div class="col s12">
            <div class="card">
                <div class="card-content">
                    <span class="card-title">Pension Categories</span>
                    <div class="row">
                        <div class="col s12 m3 center-align">
                            <i class="material-icons" style="font-size: 48px; color: #1b5e20;">elderly</i>
                            <h5>Old Age</h5>
                            <p>For citizens above retirement age</p>
                        </div>
                        <div class="col s12 m3 center-align">
                            <i class="material-icons" style="font-size: 48px; color: #1b5e20;">people</i>
                            <h5>Widow</h5>
                            <p>Support for widowed individuals</p>
                        </div>
                        <div class="col s12 m3 center-align">
                            <i class="material-icons" style="font-size: 48px; color: #1b5e20;">accessible</i>
                            <h5>Disability</h5>
                            <p>Assistance for persons with disabilities</p>
                        </div>
                        <div class="col s12 m3 center-align">
                            <i class="material-icons" style="font-size: 48px; color: #1b5e20;">family_restroom</i>
                            <h5>Family</h5>
                            <p>Support for eligible family members</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<footer class="footer">
    <div class="container">
        <div class="row">
            <div class="col s12 center-align">
                <p>© 2025 Pension Management System. All rights reserved.</p>
            </div>
        </div>
    </div>
</footer>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        M.AutoInit();
    });
</script>
</body>
</html>