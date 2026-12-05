<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My Profile" scope="request"/>
<c:set var="activeNav" value="" scope="request"/>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<section class="card profile form-card">
    <div class="avatar"><c:out value="${profile.initial}"/></div>
    <h1><c:out value="${profile.name}"/></h1>
    <p class="subtitle"><c:out value="${profile.programme}"/></p>

    <dl>
        <dt>Student ID</dt>
        <dd><c:out value="${profile.studentID}"/></dd>

        <dt>Name</dt>
        <dd><c:out value="${profile.name}"/></dd>

        <dt>Programme</dt>
        <dd><c:out value="${profile.programme}"/></dd>

        <dt>Email</dt>
        <dd><c:out value="${profile.email}"/></dd>

        <dt>Hobbies</dt>
        <dd><c:out value="${empty profile.hobbies ? '-' : profile.hobbies}"/></dd>

        <dt>Short Self-Introduction</dt>
        <dd class="intro"><c:out value="${empty profile.introduction ? '-' : profile.introduction}"/></dd>
    </dl>

    <div class="actions">
        <a class="button" href="${pageContext.request.contextPath}/ProfileServlet?action=edit&amp;id=<c:out value='${profile.studentID}'/>">Edit</a>
        <a class="button secondary" href="${pageContext.request.contextPath}/ProfileServlet">View All Profiles</a>
    </div>
</section>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>
