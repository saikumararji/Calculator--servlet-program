<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, Helvetica, sans-serif;
        background: #f3f3f3;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background: white;
        padding: 30px 50px;
        border-radius: 10px;
        box-shadow: 0px 2px 10px rgba(0,0,0,0.2);
        text-align: center;
    }

    h1 {
        color: #333;
        margin-bottom: 20px;
    }

    a {
        text-decoration: none;
        background: #007BFF;
        color: white;
        padding: 10px 20px;
        border-radius: 6px;
        font-size: 16px;
        transition: 0.3s;
    }

    a:hover {
        background: #0056b3;
    }
</style>

</head>
<body>

<div class="container">
    <h1>
        <%
            out.println(request.getAttribute("op"));
        %>
    </h1>

    <a href="input.html">Operations</a>
</div>

</body>
</html>