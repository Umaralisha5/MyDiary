<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body><form action="DairyUpdate" method="post">

<table>
<label for="edate">User Date</label>
<input type="text" id="edate"name="edate" value=<%=request.getAttribute("date") %>><br><br>
<label for="eWhappens">what happens</label><br>
<textarea id="eWhappens"name="eWhappens" rows="6" cols="50" value=<%=request.getAttribute("Whappens") %>"></textarea><br><br>
<label for="egood">Good Things:</label><br>
<textarea id="egood"name="egood" rows="1" cols="50" value=<%=request.getAttribute("Good") %>></textarea><br><br>
<label for="ebad">Bad Things:</label><br>
<textarea id="ebad"name="ebad" rows="1" cols="50" value=<%=request.getAttribute("Bad") %>></textarea><br><br>
</table>
<input type="submit" value="Submit">
</form>


</body>
</html>