<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="entity.WasteReport" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background-color: #28a745; }
        .stats-card { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .stats-number { font-size: 2.5em; font-weight: bold; color: #28a745; }
        .table-hover tbody tr:hover { background-color: #f1f1f1; cursor: pointer; }
    </style>
</head>
<body>
    <!-- Navigation -->
    <nav class="navbar navbar-light">
        <div class="container">
            <a class="navbar-brand text-white fw-bold" href="${pageContext.request.contextPath}/admin-dashboard">
                Admin Dashboard
            </a>
            <div>
                <span class="text-white me-3">Admin: <%= session.getAttribute("adminUsername") %></span>
                <a href="${pageContext.request.contextPath}/admin-logout" class="btn btn-light btn-sm">Logout</a>
            </div>
        </div>
    </nav>

    <div class="container mt-5 mb-5">
        <h2>Dashboard</h2>

        <% if (request.getParameter("message") != null) { %>
            <div class="alert alert-success"><%= request.getParameter("message") %></div>
        <% } %>

        <% if (request.getParameter("error") != null) { %>
            <div class="alert alert-danger"><%= request.getParameter("error") %></div>
        <% } %>

        <!-- Statistics -->
        <div class="row mb-4">
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number">${requestScope.allReports != null ? requestScope.allReports.size() : 0}</div>
                    <div>Total Reports</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number text-warning">${requestScope.pendingReports != null ? requestScope.pendingReports.size() : 0}</div>
                    <div>Pending Reports</div>
                </div>
            </div>
        </div>

        <!-- Filter Buttons -->
        <div class="mb-3">
            <a href="${pageContext.request.contextPath}/admin-dashboard" class="btn btn-outline-secondary">All</a>
            <a href="${pageContext.request.contextPath}/admin-dashboard?status=PENDING" class="btn btn-outline-warning">Pending</a>
            <a href="${pageContext.request.contextPath}/admin-dashboard?status=IN_PROGRESS" class="btn btn-outline-info">In Progress</a>
            <a href="${pageContext.request.contextPath}/admin-dashboard?status=RESOLVED" class="btn btn-outline-success">Resolved</a>
        </div>

        <!-- Reports Table -->
        <h4 class="mt-4">
            <c:choose>
                <c:when test="${not empty requestScope.statusFilter}">
                    ${requestScope.statusFilter} Reports
                </c:when>
                <c:otherwise>
                    All Reports
                </c:otherwise>
            </c:choose>
        </h4>
        
        <div class="table-responsive">
            <table class="table table-striped table-hover">
                <thead class="table-success">
                    <tr>
                        <th>Report ID</th>
                        <th>Title</th>
                        <th>Citizen</th>
                        <th>Address</th>
                        <th>Status</th>
                        <th>Created At</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${empty requestScope.allReports}">
                            <tr>
                                <td colspan="7" class="text-center">No reports found</td>
                            </tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="report" items="${requestScope.allReports}">
                                <tr onclick="window.location='${pageContext.request.contextPath}/view-report-details?reportId=${report.reportId}'">
                                    <td>${report.reportId}</td>
                                    <td>${report.title}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty report.citizenName}">
                                                ${report.citizenName}<br>
                                                <small class="text-muted">${report.citizenEmail}</small>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">Anonymous</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>${report.address}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${report.status == 'PENDING'}">
                                                <span class="badge bg-warning text-dark">${report.status}</span>
                                            </c:when>
                                            <c:when test="${report.status == 'IN_PROGRESS'}">
                                                <span class="badge bg-info">${report.status}</span>
                                            </c:when>
                                            <c:when test="${report.status == 'RESOLVED'}">
                                                <span class="badge bg-success">${report.status}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary">${report.status}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>${report.createdAt}</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/view-report-details?reportId=${report.reportId}" 
                                           class="btn btn-sm btn-primary" onclick="event.stopPropagation()">
                                            View Details
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p class="mb-0">2025 Smart Waste Management System</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
