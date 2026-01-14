<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Issue Book</h2>

<form method="get" action="/issue">
    Select Member:
    <select name="memberId">
        <c:forEach items="${members}" var="m">
            <option value="${m.id}">
                ${m.name}
            </option>
        </c:forEach>
    </select>
    <button type="submit">Load Member</button>
</form>

<c:if test="${not empty selectedMember}">
    <h3>Member Details</h3>
    Name: ${selectedMember.name} <br/>
    Email: ${selectedMember.email} <br/>
    Phone: ${selectedMember.phone} <br/>
</c:if>

<form method="get" action="/issue">
    <input type="hidden" name="memberId" value="${selectedMember.id}" />

    Select Book:
    <select name="bookId">
        <c:forEach items="${books}" var="b">
            <option value="${b.id}">
                ${b.title}
            </option>
        </c:forEach>
    </select>
    <button type="submit">Load Book</button>
</form>

<c:if test="${not empty selectedBook}">
    <h3>Book Details</h3>
    Title: ${selectedBook.title} <br/>
    Author: ${selectedBook.author} <br/>
    Available: ${selectedBook.available} <br/>
</c:if>


<c:if test="${not empty selectedMember and not empty selectedBook}">
    <h3>Issue Book</h3>

    <form method="post" action="/issue">
        <input type="hidden" name="memberId" value="${selectedMember.id}" />
        <input type="hidden" name="bookId" value="${selectedBook.id}" />

        Issue Date:
        <input type="date" name="issueDate" required /><br/>

        Return Date:
        <input type="date" name="returnDate" required /><br/>

        <button type="submit">Issue Book</button>
    </form>
</c:if>

