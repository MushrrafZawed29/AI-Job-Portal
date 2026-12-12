
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String error = request.getParameter("error");
    String success = request.getParameter("success");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Change Password</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 40px;
        }

        .container {
            width: 380px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #222;
        }

        input {
            width: 100%;
            padding: 11px;
            margin: 10px 0 18px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background: #1d4ed8;
        }

        .message {
            text-align: center;
            margin-bottom: 15px;
            font-size: 14px;
        }

        .error {
            color: #dc2626;
        }

        .success {
            color: #15803d;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 20px;
            text-decoration: none;
            color: #2563eb;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Change Password</h2>

    <% if ("true".equals(success)) { %>
        <p class="message success">
            Password changed successfully!
        </p>
    <% } %>

    <% if ("empty".equals(error)) { %>
        <p class="message error">
            All fields are required.
        </p>
    <% } else if ("weak".equals(error)) { %>
        <p class="message error">
            New password must contain at least 8 characters.
        </p>
    <% } else if ("mismatch".equals(error)) { %>
        <p class="message error">
            New password and confirm password do not match.
        </p>
    <% } else if ("same".equals(error)) { %>
        <p class="message error">
            New password must be different from current password.
        </p>
    <% } else if ("incorrect".equals(error)) { %>
        <p class="message error">
            Current password is incorrect.
        </p>
    <% } %>

    <form action="change-password" method="post">

        <label>Current Password</label>
        <input type="password"
               name="currentPassword"
               required>

        <label>New Password</label>
        <input type="password"
               name="newPassword"
               minlength="8"
               required>

        <label>Confirm New Password</label>
        <input type="password"
               name="confirmPassword"
               minlength="8"
               required>

        <button type="submit">
            Change Password
        </button>

    </form>

    <a href="javascript:history.back()" class="back">
        Back to Dashboard
    </a>

</div>

</body>
</html>
