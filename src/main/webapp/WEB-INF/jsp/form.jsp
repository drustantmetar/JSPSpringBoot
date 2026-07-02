<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Employee Transaction Form</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-primary text-white">
            <h3>Employee Transaction Form</h3>
        </div>
        <div class="card-body">
            <form action="saveTransaction" method="post">
                <div class="mb-3">
                    <label for="empId" class="form-label">Employee ID</label>
                    <input type="number" class="form-control" id="empId" name="empId" required>
                </div>
                <div class="mb-3">
                    <label for="name" class="form-label">Employee Name</label>
                    <input type="text" class="form-control" id="name" name="name" required>
                </div>
                <div class="d-grid">
                    <button type="submit" class="btn btn-success btn-lg">Save Transaction</button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
