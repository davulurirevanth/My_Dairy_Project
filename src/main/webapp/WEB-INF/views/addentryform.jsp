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
    <br/>
    ADD ENTRY</div>
    <br/>
    <form action="saveEntry" method="post">
    Date:<input type="Date" name="entryDate" required/><br/><br/>
    Description:<input type="text" style="width:10%; text-align: left;" name="description" required/><br/><br/>
    <button type="submit" value="Save Entry">Save Entry</button>
    </form>
    <br/>
    <br/>
    <br/>
</div>

</body>
</html>
