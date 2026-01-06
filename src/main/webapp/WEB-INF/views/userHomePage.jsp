<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Registration Page</title>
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
<div class="userHomePage">

welcome ${user.username}
<br/>
<br/><br/><br/>
<span class="heading">
List of past entries
</span>

<button type="button" class="addBT">Add Entry</button>
<br/>
<br/>
<table>
    <tr>
    <th>Date</th>
    <th>Actions</th>
    </tr>
    <c:forEach var="e" items="${entries}">
    <tr>
    <td>${e.date}</td>
    <td><a href="#">View</a></td>
    <td><a href="#">Update</a></td>
    <td><a href="#">Delete</a></td>
    </tr>
    </c:forEach>
</table>
</div>
</body>
</html>
