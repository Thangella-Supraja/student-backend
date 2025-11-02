<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Form</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="container">
    <h2>Enter Student Details</h2>

    <form action="student" method="post">
        <input type="text" name="name" placeholder="Student Name" required/>
        <input type="text" name="id" placeholder="Student ID" required/>
        <input type="text" name="department" placeholder="Department" required/>
        <button type="submit">Save</button>
    </form>
</div>
</body>
</html>