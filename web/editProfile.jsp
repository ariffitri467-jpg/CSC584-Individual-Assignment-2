<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Edit Profile" scope="request"/>
<c:set var="activeNav" value="list" scope="request"/>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<section class="card form-card">
    <h1>Edit Profile</h1>
    <p class="subtitle">Update the details below and save your changes.</p>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form action="${pageContext.request.contextPath}/ProfileServlet" method="post">
        <input type="hidden" name="action" value="update">
        <%-- Student ID is the primary key, so it is shown but cannot be changed --%>
        <input type="hidden" name="studentID" value="<c:out value='${profile.studentID}'/>">

        <label for="sid">Student ID</label>
        <input type="text" id="sid" value="<c:out value='${profile.studentID}'/>" readonly class="readonly">

        <label for="name">Name *</label>
        <input type="text" id="name" name="name" maxlength="100" required value="<c:out value='${profile.name}'/>">

        <label for="programme">Programme *</label>
        <input type="text" id="programme" name="programme" maxlength="100" required value="<c:out value='${profile.programme}'/>">

        <label for="email">Email *</label>
        <input type="email" id="email" name="email" maxlength="100" required value="<c:out value='${profile.email}'/>">

        <label for="hobbies">Hobbies</label>
        <input type="text" id="hobbies" name="hobbies" maxlength="255" value="<c:out value='${profile.hobbies}'/>">

        <label for="introduction">Short Self-Introduction</label>
        <textarea id="introduction" name="introduction" rows="5" maxlength="500"><c:out value="${profile.introduction}"/></textarea>

        <div class="actions">
            <button type="submit">Save Changes</button>
            <a class="button secondary" href="${pageContext.request.contextPath}/ProfileServlet">Cancel</a>
        </div>
    </form>
</section>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>
