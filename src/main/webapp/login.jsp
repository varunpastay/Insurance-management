<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Login</title>

<link rel="stylesheet" href="css/login.css">

<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<body>

<!-- ================= NAVBAR ================= -->

<nav class="navbar">

    <div class="logo">
        <i class="fa-solid fa-shield-halved"></i>
        <span>NexSure</span>
    </div>

    <ul class="nav-links">
        <li><a href="index.jsp">Home</a></li>
        <li><a href="#">Policies</a></li>
        <li><a href="#">About</a></li>
        <li><a href="#">Contact</a></li>
    </ul>

    <div class="nav-buttons">
        <a href="login.jsp" class="login-btn active">Login</a>
        <a href="register.jsp" class="register-btn">Register</a>
    </div>

</nav>

<!-- ================= MAIN ================= -->

<section class="login-section">

    <!-- LEFT -->

    <div class="left-side">

        <div class="hero-content">

            <span class="tag">WELCOME TO NEXSURE</span>

            <h1>
                Insurance Made
                <span>Simple.</span><br>
                Protection Made Smarter.
            </h1>
        <div class="hero-image">

            <!-- We'll replace this later with our own illustration -->

            <img src="https://static.pbcdn.in/term-cdn/images/images/amitabh-bachchan-dasktop.png" alt="Insurance">

        </div>
<br>
<br>
            <p>

                Compare, purchase and manage all your insurance
                policies in one secure platform.

            </p>

            <div class="features">

                <div class="feature">
                    <i class="fa-solid fa-circle-check"></i>
                    Trusted by Thousands
                </div>

                <div class="feature">
                    <i class="fa-solid fa-circle-check"></i>
                    Quick Claim Process
                </div>

                <div class="feature">
                    <i class="fa-solid fa-circle-check"></i>
                    24×7 Customer Support
                </div>

                <div class="feature">
                    <i class="fa-solid fa-circle-check"></i>
                    Secure Online Payments
                </div>

            </div>

        </div>


    </div>

    <!-- RIGHT -->

    <div class="right-side">

        <div class="login-card">

            <div class="card-header">

                <h2>Welcome Back 👋</h2>

                <p>

                    Login to continue to your NexSure account.

                </p>

            </div>

            <%
                String error = (String) request.getAttribute("error");
                if(error != null){
            %>

            <div class="error">

                <i class="fa-solid fa-circle-exclamation"></i>

                <%=error%>

            </div>

            <%
                }
            %>

            <%
                String success = (String) request.getAttribute("success");
                if(success != null){
            %>

            <div class="success">

                <i class="fa-solid fa-circle-check"></i>

                <%=success%>

            </div>

            <%
                }
            %>

            <form action="login" method="post">

                <div class="input-box">

                    <label>Email Address</label>

                    <div class="input-field">

                        <i class="fa-solid fa-envelope"></i>

                        <input
                                type="email"
                                name="email"
                                placeholder="Enter your email"
                                required>

                    </div>

                </div>

                <div class="input-box">

                    <label>Password</label>

                    <div class="input-field">

                        <i class="fa-solid fa-lock"></i>

                        <input
                                type="password"
                                name="password"
                                placeholder="Enter your password"
                                required>

                    </div>

                </div>

                <div class="options">

                    <label>

                        <input type="checkbox">

                        Remember Me

                    </label>

                    <a href="#">

                        Forgot Password?

                    </a>

                </div>

                <button class="login-button" type="submit">

                    Login

                </button>

            </form>

            <div class="register-text">

                Don't have an account?

                <a href="register.jsp">

                    Create Account

                </a>

            </div>

        </div>

    </div>

</section>

</body>
</html>