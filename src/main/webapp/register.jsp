<!-- ===== Serve Dynamic Web Content ===== -->
<!--  page for user registration -->

<!DOCTYPE html>
<html>
<head>
    <title>Register - Game Tracker</title>

    <!-- ===== Implement Responsive Design ===== -->
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <style>
        body {
            font-family: Arial;
            background: linear-gradient(to right, #1e3c72, #2a5298);
            color: white;
            text-align: center;
        }

        .container {
            margin-top: 100px;
        }

        input {
            padding: 10px;
            margin: 10px;
            width: 250px;
            border-radius: 5px;
            border: none;
        }

        .btn {
            padding: 10px 20px;
            background-color: #00c6ff;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .btn:hover {
            background-color: #0072ff;
        }

        a {
            color: #ddd;
            display: block;
            margin-top: 15px;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Create Account ?</h2>

    <!-- ===== Support Form Handling and Validation ===== -->
    <form action="RegisterServlet" method="post">

        <input type="text" name="username" placeholder="Username" required /><br>

        <input type="password" name="password" placeholder="Password" required /><br>

        <input type="password" name="confirmPassword" placeholder="Confirm Password" required /><br>

        <button type="submit" class="btn">Register</button>
    </form>

    <a href="login.jsp">Already have an account? Login</a>

</div>

</body>
</html>