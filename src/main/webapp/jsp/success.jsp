<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Report Submitted Successfully</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .success-container { margin-top: 100px; text-align: center; }
        .success-icon { font-size: 80px; color: #28a745; }
    </style>
</head>
<body>
    <div class="container">
        <div class="success-container">
            <div class="success-icon">✓</div>
            <h2 class="mt-4">Report Submitted Successfully!</h2>
            <p class="lead">Your waste report has been submitted and will be reviewed by our admin team.</p>
            
            <% if (request.getParameter("reportId") != null) { %>
                <p>Report ID: <strong><%= request.getParameter("reportId") %></strong></p>
            <% } %>
            
            <div class="mt-4">
                <a href="${pageContext.request.contextPath}/submit-report" class="btn btn-success">Submit Another Report</a>
                <a href="${pageContext.request.contextPath}/jsp/index.jsp" class="btn btn-secondary">Back to Home</a>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>