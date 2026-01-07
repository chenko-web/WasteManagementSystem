<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Waste Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background-color: #28a745; }
        .hero { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); color: white; padding: 60px 0; }
        .feature-card { box-shadow: 0 2px 10px rgba(0,0,0,0.1); border: none; transition: transform 0.2s; }
        .feature-card:hover { transform: translateY(-5px); }
        .btn-hero { padding: 12px 30px; font-size: 18px; }
    </style>
</head>
<body>
    <!-- Navigation -->
    <nav class="navbar navbar-expand-lg navbar-light">
        <div class="container">
            <a class="navbar-brand text-white fw-bold" href="${pageContext.request.contextPath}/jsp/index.jsp">
                🗑️ Waste Management System
            </a>
            <button class="navbar-toggler bg-light" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <%
                        String citizenName = (String) session.getAttribute("citizenName");
                        if (citizenName != null) {
                    %>
                        <li class="nav-item">
                            <span class="nav-link text-white">Welcome, <%= citizenName %>!</span>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link text-white" href="${pageContext.request.contextPath}/citizen-dashboard">My Dashboard</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link text-white" href="${pageContext.request.contextPath}/citizen-logout">Logout</a>
                        </li>
                    <% } else { %>
                        <li class="nav-item">
                            <a class="nav-link text-white" href="${pageContext.request.contextPath}/citizen-login">Citizen Login</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link text-white" href="${pageContext.request.contextPath}/citizen-signup">Sign Up</a>
                        </li>
                    <% } %>
                    <li class="nav-item">
                        <a class="nav-link text-white" href="${pageContext.request.contextPath}/admin-login">Admin Login</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
        <div class="container text-center">
            <h1 class="display-4 fw-bold">Report Illegal Dumps & Waste Issues</h1>
            <p class="lead mt-3">Help keep our city clean by reporting waste collection needs</p>
            <div class="mt-4">
                <a href="${pageContext.request.contextPath}/submit-report" class="btn btn-light btn-lg btn-hero me-2">
                    Submit a Report
                </a>
                <% if (citizenName == null) { %>
                    <a href="${pageContext.request.contextPath}/citizen-signup" class="btn btn-outline-light btn-lg btn-hero">
                        Create Account
                    </a>
                <% } %>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section class="py-5">
        <div class="container">
            <h2 class="text-center mb-5">How It Works</h2>
            <div class="row">
                <div class="col-md-4 mb-4">
                    <div class="card feature-card h-100">
                        <div class="card-body text-center">
                            <div class="display-4 text-success mb-3">1️⃣</div>
                            <h5 class="card-title">Create Account</h5>
                            <p class="card-text">Sign up with your email to start reporting waste issues in your area</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4 mb-4">
                    <div class="card feature-card h-100">
                        <div class="card-body text-center">
                            <div class="display-4 text-success mb-3">2️⃣</div>
                            <h5 class="card-title">Report Issues</h5>
                            <p class="card-text">Submit waste reports with location, photo, and description</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4 mb-4">
                    <div class="card feature-card h-100">
                        <div class="card-body text-center">
                            <div class="display-4 text-success mb-3">3️⃣</div>
                            <h5 class="card-title">Track Progress</h5>
                            <p class="card-text">View status updates and track resolution of your reports</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Stats Section -->
    <section class="bg-light py-5">
        <div class="container text-center">
            <h3 class="mb-4">Make a Difference Today</h3>
            <p class="lead">Join hundreds of citizens helping to keep our city clean</p>
        </div>
    </section>

    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p class="mb-0">2025 Waste Management System. All rights reserved.</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
