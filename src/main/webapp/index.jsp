<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="container">
    <h2>Student Login</h2>

    <form action="login" method="post">
        <input type="text" name="username" placeholder="Enter Username" required/>
        <input type="password" name="password" placeholder="Enter Password" required/>
        <button type="submit">Login</button>

        <p style="color:red;">
            <% String msg = (String) request.getAttribute("error");
               if(msg != null) out.print(msg);
            %>
        </p>
    </form>
</div>
</body>
</html>