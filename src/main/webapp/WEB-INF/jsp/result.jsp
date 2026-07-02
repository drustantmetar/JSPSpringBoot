<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Transaction Result</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-success text-white">
            <h3>Transaction Saved Successfully</h3>
        </div>
        <div class="card-body">
            <table class="table table-bordered">
                <tr><th>Employee ID</th><td>${transaction.empId}</td></tr>
                <tr><th>Employee Name</th><td>${transaction.name}</td></tr>
                <tr><th>Transaction ID</th><td>${transaction.tranId}</td></tr>
                <tr><th>Transaction Date</th><td>${transaction.tran_date}</td></tr>
            </table>
            <a href="form" class="btn btn-primary">Add Another</a>
        </div>
    </div>
</div>
</body>
</html>
