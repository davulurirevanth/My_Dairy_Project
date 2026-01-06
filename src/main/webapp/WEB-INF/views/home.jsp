<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Home Page</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/resources/styles/style.css'/>"/>
</head>
<body>
<div class="header">
    <div class="first">
    <img src="<c:url value="/resources/images/giftcardImage.jpg"/>" width="50" height="30" alt="GiftCard Logo"/>
    </div>
    <div class="second">Welcome to GiftCard Management System</div>
    <br/>
    <hr/>
</div>
<div class="bodypart">
     <div class="1stbodypart">
        <img src="<c:url value="/resources/images/giftcardImage.jpg"/>">
        <br/>
     </div>
    <div class="2ndbodypart">
    <br/>
    LOGIN FORM</div>
    <br/>
    <form action="authenticateUser" method="post">
    username:<input type="text" name="username" required/><br/><br/>
    password:<input type="password" name="password" required/><br/><br/>
    <button type="submit" value="Login">Login</button>
    </form>
    <br/>
    <br/>
    new user? <a href="./register">Register here</a>

    <br/>
</div>

</body>
</html>
