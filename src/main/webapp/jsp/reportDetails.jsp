<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="entity.WasteReport" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Report Details - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background-color: #28a745; }
        #map { height: 400px; border-radius: 8px; }
        .detail-label { font-weight: bold; color: #666; }
    </style>
</head>
<body>
    <nav class="navbar navbar-light">
        <div class="container">
            <a class="navbar-brand text-white fw-bold" href="${pageContext.request.contextPath}/admin-dashboard">
                Admin Dashboard
            </a>
            <a href="${pageContext.request.contextPath}/admin-dashboard" class="btn btn-light btn-sm">Back to Dashboard</a>
        </div>
    </nav>

    <div class="container mt-5 mb-5">
        <h2>Report Details</h2>

        <% 
            WasteReport report = (WasteReport) request.getAttribute("report");
            if (report != null) {
        %>
        
        <div class="row mt-4">
            <!-- Left Column: Report Info -->
            <div class="col-md-6">
                <div class="card mb-4">
                    <div class="card-header bg-success text-white">
                        <h5 class="mb-0">Report Information</h5>
                    </div>
                    <div class="card-body">
                        <p><span class="detail-label">Report ID:</span> <%= report.getReportId() %></p>
                        <p><span class="detail-label">Title:</span> <%= report.getTitle() %></p>
                        <p><span class="detail-label">Description:</span><br><%= report.getDescription() != null ? report.getDescription() : "No description" %></p>
                        <p><span class="detail-label">Address:</span> <%= report.getAddress() %></p>
                        <p><span class="detail-label">Status:</span> 
                            <% if ("PENDING".equals(report.getStatus())) { %>
                                <span class="badge bg-warning text-dark">PENDING</span>
                            <% } else if ("IN_PROGRESS".equals(report.getStatus())) { %>
                                <span class="badge bg-info">IN PROGRESS</span>
                            <% } else if ("RESOLVED".equals(report.getStatus())) { %>
                                <span class="badge bg-success">RESOLVED</span>
                            <% } %>
                        </p>
                        <p><span class="detail-label">Submitted:</span> <%= report.getCreatedAt() %></p>
                        <% if (report.getUpdatedAt() != null) { %>
                            <p><span class="detail-label">Last Updated:</span> <%= report.getUpdatedAt() %></p>
                        <% } %>
                    </div>
                </div>

                <!-- Citizen Info -->
                <div class="card mb-4">
                    <div class="card-header bg-info text-white">
                        <h5 class="mb-0">Citizen Information</h5>
                    </div>
                    <div class="card-body">
                        <% if (report.getCitizenName() != null) { %>
                            <p><span class="detail-label">Name:</span> <%= report.getCitizenName() %></p>
                            <p><span class="detail-label">Email:</span> <%= report.getCitizenEmail() %></p>
                            <p><span class="detail-label">Phone:</span> <%= report.getCitizenPhone() != null ? report.getCitizenPhone() : "Not provided" %></p>
                        <% } else { %>
                            <p class="text-muted">No citizen information available</p>
                        <% } %>
                    </div>
                </div>

                <!-- Update Status -->
                <div class="card">
                    <div class="card-header bg-warning">
                        <h5 class="mb-0">Update Status</h5>
                    </div>
                    <div class="card-body">
                        <form method="post" action="${pageContext.request.contextPath}/update-report-status">
                            <input type="hidden" name="reportId" value="<%= report.getReportId() %>">
                            <div class="mb-3">
                                <label class="form-label">Change Status:</label>
                                <select name="status" class="form-select" required>
                                    <option value="PENDING" <%= "PENDING".equals(report.getStatus()) ? "selected" : "" %>>Pending</option>
                                    <option value="IN_PROGRESS" <%= "IN_PROGRESS".equals(report.getStatus()) ? "selected" : "" %>>In Progress</option>
                                    <option value="RESOLVED" <%= "RESOLVED".equals(report.getStatus()) ? "selected" : "" %>>Resolved</option>
                                </select>
                            </div>
                            <button type="submit" class="btn btn-warning w-100">Update Status</button>
                        </form>
                    </div>
                </div>
            </div>

            <!-- Right Column: Image and Map -->
            <div class="col-md-6">
                <!-- Image -->
                <% if (report.getImagePath() != null) { %>
                    <div class="card mb-4">
                        <div class="card-header bg-secondary text-white">
                            <h5 class="mb-0">Photo</h5>
                        </div>
                        <div class="card-body p-0">
                            <img src="${pageContext.request.contextPath}/<%= report.getImagePath() %>" 
                                 class="img-fluid" 
                                 alt="Report Image">
                        </div>
                    </div>
                <% } %>

                <!-- Map -->
                <div class="card">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0">Location Map</h5>
                    </div>
                    <div class="card-body p-2">
                        <div id="map"></div>
                        <p class="text-muted small mt-2 mb-0">
                            Coordinates: <%= report.getLatitude() %>, <%= report.getLongitude() %>
                        </p>
                    </div>
                </div>
            </div>
        </div>

        <% } else { %>
            <div class="alert alert-danger">Report not found</div>
        <% } %>
    </div>

    <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
    <script>
        <% if (report != null) { %>
            var map = L.map('map').setView([<%= report.getLatitude() %>, <%= report.getLongitude() %>], 15);
            
            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                maxZoom: 19,
                attribution: '© OpenStreetMap'
            }).addTo(map);

            L.marker([<%= report.getLatitude() %>, <%= report.getLongitude() %>]).addTo(map)
                .bindPopup('<b><%= report.getTitle() %></b><br><%= report.getAddress() %>').openPopup();
        <% } %>
    </script>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
