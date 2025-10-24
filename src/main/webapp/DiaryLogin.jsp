<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login page</title>
<style>
        body {
            background-color: #f0f4ff;
            font-family: Arial, sans-serif;
        }
        h1 {
            text-align: center;
            color: #003366;
            font-size: 28px;
        }
        h2 {
            text-align: center;
            color: #006699;
        }
        table {
            margin: auto;
            background-color: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px gray;
        }
        img {
            display: block;
            margin: 10px auto;
            width: 80px;
            height: 80px;
            border-radius: 50%;
        }
    </style>
</head>
<body>

<% 
String val=(String)request.getAttribute("msg");
if(val!=null)
	out.print("<h3 style='colour:red;text-align center;'>"+val);
%>
<img src="image/Diarylogin.png" alt="Diary Logo">
<h1>Welcome to MyDiary </h1>
<form method="post" action="DiaryLoginServlet">
<table>
   <tr> <td>Username: <input type="text" name="username" required placeholder="Enter Username"/></td></tr> <br/><br>
    <tr><td>Password: <input type="password" name="password" required placeholder="Enter Password"/> </td></tr><br/>
    <tr><td><button type="submit">Login</button></td></tr><br>
  <tr><td><a href="DiaryReg.jsp">Are you NewUser? Create an account</a>  </td></tr>
</form>
</table>

</body>
</html>