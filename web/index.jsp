<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Add Profile" scope="request"/>
<c:set var="activeNav" value="add" scope="request"/>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<section class="card form-card">
    <h1>Create Your Profile</h1>
    <p class="subtitle">Fill in the details below. Your profile will be saved to the database.</p>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form action="${pageContext.request.contextPath}/ProfileServlet" method="post">
        <input type="hidden" name="action" value="add">

        <label for="name">Name *</label>
        <input type="text" id="name" name="name" maxlength="100" required
               placeholder="e.g. Ahmad bin Ali" value="<c:out value='${profile.name}'/>">

        <label for="studentID">Student ID *</label>
        <input type="text" id="studentID" name="studentID" maxlength="20" required
               placeholder="e.g. 2024123456" value="<c:out value='${profile.studentID}'/>">

        <label for="programme">Programme *</label>
        <input type="text" id="programme" name="programme" maxlength="100" required
               placeholder="e.g. CDCS240" value="<c:out value='${profile.programme}'/>">

        <label for="email">Email *</label>
        <input type="email" id="email" name="email" maxlength="100" required
               placeholder="e.g. student@example.com" value="<c:out value='${profile.email}'/>">

        <label for="hobbies">Hobbies</label>
        <input type="text" id="hobbies" name="hobbies" maxlength="255"
               placeholder="e.g. Reading, Gaming, Football" value="<c:out value='${profile.hobbies}'/>">

        <label for="introduction">Short Self-Introduction</label>
        <textarea id="introduction" name="introduction" rows="5" maxlength="500"
                  placeholder="Tell us a little about yourself..."><c:out value="${profile.introduction}"/></textarea>

        <div class="actions">
            <button type="submit">Save Profile</button>
            <button type="reset" class="secondary">Clear</button>
        </div>
    </form>
</section>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>
