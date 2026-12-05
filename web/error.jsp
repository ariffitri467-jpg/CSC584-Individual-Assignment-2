<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Error" scope="request"/>
<c:set var="activeNav" value="" scope="request"/>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<section class="card form-card">
    <h1>Something went wrong</h1>
    <div class="alert alert-error">
        <c:out value="${empty errorMessage ? 'An unexpected error occurred.' : errorMessage}"/>
    </div>
    <p class="subtitle">Check that MySQL is running, that <code>database.sql</code> has been imported,
        and that the MySQL username/password in <code>DBConnection.java</code> are correct.</p>
    <div class="actions">
        <a class="button" href="${pageContext.request.contextPath}/index.jsp">Back to home</a>
    </div>
</section>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>
