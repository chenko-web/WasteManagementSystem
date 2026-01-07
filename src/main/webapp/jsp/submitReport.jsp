<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Submit Waste Report</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
    <style>
        #map { height: 400px; margin-top: 10px; border-radius: 8px; }
        .navbar { background-color: #28a745; }
        body { background-color: #f8f9fa; }
    </style>
</head>
<body>
    <nav class="navbar navbar-light">
        <div class="container">
            <a class="navbar-brand text-white fw-bold" href="${pageContext.request.contextPath}/jsp/index.jsp">
                🗑️ Waste Management System
            </a>
            <a href="${pageContext.request.contextPath}/citizen-dashboard" class="btn btn-light btn-sm">Back to Dashboard</a>
        </div>
    </nav>

    <div class="container mt-5 mb-5">
        <h2>Submit a Waste Report</h2>
        <p class="text-muted">Report illegal dumps and waste issues in your area</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/submit-report" enctype="multipart/form-data" class="needs-validation">
            
            <div class="mb-3">
                <label class="form-label fw-bold">Select Location on Map *</label>
                <p class="text-muted small">Click on the map to mark the waste location</p>
                <div id="map"></div>
            </div>

            <div class="mb-3">
                <label class="form-label">Address *</label>
                <input type="text" id="address" name="address" class="form-control" readonly required>
            </div>

            <input type="hidden" id="latitude" name="latitude" required>
            <input type="hidden" id="longitude" name="longitude" required>

            <div class="mb-3">
                <label class="form-label">Report Title *</label>
                <input type="text" name="title" class="form-control" placeholder="e.g., Illegal Dump Site at Market Street" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Description</label>
                <textarea name="description" class="form-control" rows="4" placeholder="Describe the waste issue in detail..."></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Upload Photo</label>
                <input type="file" name="image" class="form-control" accept="image/*">
                <small class="text-muted">Max file size: 5MB</small>
            </div>

            <button type="submit" class="btn btn-success btn-lg">Submit Report</button>
            <a href="${pageContext.request.contextPath}/citizen-dashboard" class="btn btn-secondary btn-lg">Cancel</a>
        </form>
    </div>

    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p class="mb-0">2025 Waste Management System</p>
    </footer>

    <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
    <script>
        // Initialize map centered on Yangon
        var map = L.map('map').setView([16.8661, 96.1951], 12);
        var marker;

        // Add OpenStreetMap tiles
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            maxZoom: 19,
            attribution: '© OpenStreetMap contributors'
        }).addTo(map);

        // Handle map clicks
        map.on('click', function(e) {
            var latlng = e.latlng;
            
            // Update or create marker
            if (marker) {
                marker.setLatLng(latlng);
            } else {
                marker = L.marker(latlng, {
                    draggable: true
                }).addTo(map);
                
                // Update coordinates when marker is dragged
                marker.on('dragend', function(e) {
                    var position = marker.getLatLng();
                    updateCoordinates(position.lat, position.lng);
                });
            }

            updateCoordinates(latlng.lat, latlng.lng);
        });

        function updateCoordinates(lat, lng) {
            document.getElementById('latitude').value = lat;
            document.getElementById('longitude').value = lng;
            document.getElementById('address').value = lat.toFixed(6) + ', ' + lng.toFixed(6);
        }

        // Form validation
        document.querySelector('form').addEventListener('submit', function(e) {
            if (!document.getElementById('latitude').value) {
                e.preventDefault();
                alert('Please select a location on the map');
            }
        });
    </script>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
