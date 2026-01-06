<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>USER Home Page</title>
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
welcome, <span style="color: SteelBlue"> ${user.username}</span>
<a href="logout" style="float: right; color:red; margin-right: 20px;">Logout</a>

<br/>
<br/><br/><br/>
<span class="heading">
List of past entries
</span>

<a href="./addEntry"> <button type="button" class="addBT" style="float:right">Add Entry</button></a>
</div>
<br/>
<br/>
<br/>
<br/>
<table border="1" style="width:100%; text-align: left;">
    <tr>
    <th>Date</th>
    <th colspan="3">Actions</th>
    </tr>
    <c:if test="${empty entries}">
        <tr><td colspan="4" style="color: red;  font-size: 15px; font-weight: bold; text-align: center;">No entries found. Please add a new entry</td></tr>
    </c:if>
    <c:forEach var="e" items="${entries}">
    <tr>
    <td>${e.entryDate}</td>
    <td><a href="./viewEntry?id=${e.id}">View</a></td>
    <td><a href="#">Update</a></td>
    <td><a href="#">Delete</a></td>
    </tr>
    </c:forEach>
</table>
</body>
</html>
