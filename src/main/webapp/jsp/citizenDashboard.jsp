<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="entity.WasteReport" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Dashboard - Waste Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background-color: #28a745; }
        .report-card { margin-bottom: 20px; border-left: 4px solid #28a745; }
        .status-badge { font-size: 14px; padding: 6px 12px; }
    </style>
</head>
<body class="d-flex flex-column min-vh-100">
    <!-- Navigation -->
    <nav class="navbar navbar-light">
        <div class="container">
            <a class="navbar-brand text-white fw-bold" href="${pageContext.request.contextPath}/jsp/index.jsp">
                🗑️ Waste Management System
            </a>
            <div>
                <span class="text-white me-3">Welcome, <%= session.getAttribute("citizenName") %>!</span>
                <a href="${pageContext.request.contextPath}/citizen-logout" class="btn btn-light btn-sm">Logout</a>
            </div>
        </div>
    </nav>

    <div class="container flex-grow-1">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>My Dashboard</h2>
            <a href="${pageContext.request.contextPath}/submit-report" class="btn btn-success">
                + Submit New Report
            </a>
        </div>

        <!-- Stats Cards -->
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="card text-center">
                    <div class="card-body">
                        <h3 class="text-success">${requestScope.myReports != null ? requestScope.myReports.size() : 0}</h3>
                        <p class="text-muted mb-0">Total Reports</p>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-center">
                    <div class="card-body">
                        <h3 class="text-warning">
                            <c:set var="pendingCount" value="0" />
                            <c:forEach var="report" items="${requestScope.myReports}">
                                <c:if test="${report.status == 'PENDING'}">
                                    <c:set var="pendingCount" value="${pendingCount + 1}" />
                                </c:if>
                            </c:forEach>
                            ${pendingCount}
                        </h3>
                        <p class="text-muted mb-0">Pending</p>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-center">
                    <div class="card-body">
                        <h3 class="text-success">
                            <c:set var="resolvedCount" value="0" />
                            <c:forEach var="report" items="${requestScope.myReports}">
                                <c:if test="${report.status == 'RESOLVED'}">
                                    <c:set var="resolvedCount" value="${resolvedCount + 1}" />
                                </c:if>
                            </c:forEach>
                            ${resolvedCount}
                        </h3>
                        <p class="text-muted mb-0">Resolved</p>
                    </div>
                </div>
            </div>
        </div>

        <!-- My Reports -->
        <h4 class="mb-3">My Reports</h4>

        <c:choose>
            <c:when test="${empty requestScope.myReports}">
                <div class="alert alert-info">
                    <h5>No reports yet</h5>
                    <p class="mb-0">You haven't submitted any reports. Click the button above to submit your first report!</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row">
                    <c:forEach var="report" items="${requestScope.myReports}">
                        <div class="col-md-6">
                            <div class="card report-card">
                                <div class="card-body">
                                    <div class="d-flex justify-content-between align-items-start mb-2">
                                        <h5 class="card-title mb-0">${report.title}</h5>
                                        <c:choose>
                                            <c:when test="${report.status == 'PENDING'}">
                                                <span class="badge bg-warning text-dark status-badge">PENDING</span>
                                            </c:when>
                                            <c:when test="${report.status == 'IN_PROGRESS'}">
                                                <span class="badge bg-info status-badge">IN PROGRESS</span>
                                            </c:when>
                                            <c:when test="${report.status == 'RESOLVED'}">
                                                <span class="badge bg-success status-badge">RESOLVED</span>
                                            </c:when>
                                        </c:choose>
                                    </div>
                                    <p class="text-muted small mb-2">
                                        📍 ${report.address} | 📅 ${report.createdAt}
                                    </p>
                                    <p class="card-text">${report.description != null ? report.description : 'No description'}</p>
                                    <c:if test="${report.imagePath != null}">
                                        <img src="${pageContext.request.contextPath}/${report.imagePath}" 
                                             class="img-fluid rounded mt-2" 
                                             style="max-height: 200px; object-fit: cover;" 
                                             alt="Report Image">
                                    </c:if>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    

    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p class="mb-0">2025 Waste Management System</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
