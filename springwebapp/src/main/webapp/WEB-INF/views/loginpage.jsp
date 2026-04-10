<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignIn</title>
<link href="style.css" rel="stylesheet">

</head>
<jsp:include page="style.jsp"></jsp:include>
<body>
	<h3>SignIn</h3>
	<div>
		<form action="doLogin" method="post">
			<div>
				<label>Login</label> <input type="text" name="lg">
			</div>
			<div>
				<label>Password</label> <input type="password" name="pw">
			</div>
			<div>
				<button>Submit</button>
			</div>
			<div>
			<h3> ${msg}</h3>
			

			
			
			</div>
		</form>
	</div>


</body>
</html>