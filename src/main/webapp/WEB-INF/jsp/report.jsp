<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Issued Books Report</h2>

<table border="1">
    <tr>
        <th>Member</th>
        <th>Book</th>
        <th>Issue Date</th>
        <th>Return Date</th>
    </tr>

    <c:forEach items="${reportList}" var="r">
        <tr>
            <td>${r.memberName}</td>
            <td>${r.bookTitle}</td>
            <td>${r.issueDate}</td>
            <td>${r.returnDate}</td>
        </tr>
    </c:forEach>
</table>
