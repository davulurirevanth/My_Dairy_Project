<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Home Page</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/resources/styles/style.css'/>"/>
</head>
<body>
<div class="header">
    <div class="first">
        Welcome ${user.username}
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
    <br/>View Entry</div>
    <br/>
    <Table>
        <tr><td>Date:</td><td>${e.entryDate}</td></tr>
        <tr><td>Description:</td><td>${e.description}</td></tr>
    </Table>
    <a href="./authenticateUser"><button type="submit" value="Back to Home">Back to Home</button></a>
    <br/>
    <br/>
    <br/>
</div>

</body>
</html>
