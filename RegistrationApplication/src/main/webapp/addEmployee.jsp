<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4" style="max-width: 500px; margin: auto;">
        <h3 class="text-center mb-3 text-primary">Add Employee</h3>

        <s:form action="addEmployee" method="post" theme="simple">

            <div class="mb-3">
                <label class="form-label">Name</label>
                <s:textfield name="employee.name" cssClass="form-control" required="true"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <s:textfield name="employee.email" cssClass="form-control" required="true"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Department</label>
                <s:textfield name="employee.department" cssClass="form-control" required="true"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Salary</label>
                <s:textfield name="employee.salary" cssClass="form-control" required="true"/>
            </div>

            <button type="submit" class="btn btn-primary w-100">Save Employee</button>
        </s:form>

        <div class="text-center mt-3">
            <a href="viewEmployees" class="btn btn-secondary btn-sm">View All Employees</a>
        </div>

    </div>
</div>

</body>
</html>
