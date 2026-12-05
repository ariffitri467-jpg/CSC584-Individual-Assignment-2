<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="All Profiles" scope="request"/>
<c:set var="activeNav" value="list" scope="request"/>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<div class="page-head">
    <div>
        <h1>Student Profiles</h1>
        <p class="subtitle">
            <c:out value="${profiles.size()}"/> profile(s) <c:if test="${filtering}">matching your search</c:if>
        </p>
    </div>
    <div class="view-toggle">
        <button type="button" id="btnTable" class="secondary small active">Table</button>
        <button type="button" id="btnCards" class="secondary small">Cards</button>
    </div>
</div>

<%-- Search (Student ID / Name) + Filter (Programme / Hobbies) --%>
<form class="filter-bar card" action="${pageContext.request.contextPath}/ProfileServlet" method="get">
    <input type="hidden" name="action" value="list">
    <div>
        <label for="q">Search</label>
        <input type="text" id="q" name="q" placeholder="Student ID or name" value="<c:out value='${q}'/>">
    </div>
    <div>
        <label for="programme">Programme</label>
        <select id="programme" name="programme">
            <option value="">All programmes</option>
            <c:forEach var="prog" items="${programmes}">
                <option value="<c:out value='${prog}'/>" ${prog == selectedProgramme ? 'selected' : ''}>
                    <c:out value="${prog}"/>
                </option>
            </c:forEach>
        </select>
    </div>
    <div>
        <label for="hobby">Hobby</label>
        <input type="text" id="hobby" name="hobby" placeholder="e.g. Gaming" value="<c:out value='${hobby}'/>">
    </div>
    <div class="filter-actions">
        <button type="submit">Apply</button>
        <a class="button secondary" href="${pageContext.request.contextPath}/ProfileServlet">Reset</a>
    </div>
</form>

<c:choose>
<c:when test="${empty profiles}">
    <div class="card empty">
        <p>No profiles found.</p>
        <a class="button" href="${pageContext.request.contextPath}/index.jsp">Add a profile</a>
    </div>
</c:when>
<c:otherwise>

    <%-- Table layout --%>
    <div id="tableView" class="card table-wrap">
        <table>
            <thead>
                <tr>
                    <th>#</th><th>Student ID</th><th>Name</th><th>Programme</th>
                    <th>Email</th><th>Hobbies</th><th class="col-actions">Actions</th>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="p" items="${profiles}" varStatus="s">
                <tr>
                    <td>${s.count}</td>
                    <td><c:out value="${p.studentID}"/></td>
                    <td><a href="${pageContext.request.contextPath}/ProfileServlet?action=view&amp;id=<c:out value='${p.studentID}'/>"><c:out value="${p.name}"/></a></td>
                    <td><span class="badge"><c:out value="${p.programme}"/></span></td>
                    <td><c:out value="${p.email}"/></td>
                    <td><c:out value="${empty p.hobbies ? '-' : p.hobbies}"/></td>
                    <td class="col-actions">
                        <a class="button small" href="${pageContext.request.contextPath}/ProfileServlet?action=view&amp;id=<c:out value='${p.studentID}'/>">View</a>
                        <a class="button small" href="${pageContext.request.contextPath}/ProfileServlet?action=edit&amp;id=<c:out value='${p.studentID}'/>">Edit</a>
                        <form class="inline" action="${pageContext.request.contextPath}/ProfileServlet" method="post"
                              onsubmit="return confirm('Delete profile ' + this.studentID.value + '?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                            <button type="submit" class="danger small">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <%-- Card layout --%>
    <div id="cardView" class="grid" style="display:none">
        <c:forEach var="p" items="${profiles}">
            <article class="card mini">
                <div class="avatar small-avatar"><c:out value="${p.initial}"/></div>
                <h3><c:out value="${p.name}"/></h3>
                <p class="muted"><c:out value="${p.studentID}"/></p>
                <p><span class="badge"><c:out value="${p.programme}"/></span></p>
                <p><c:out value="${p.email}"/></p>
                <p class="muted"><c:out value="${empty p.hobbies ? '-' : p.hobbies}"/></p>
                <div class="actions">
                    <a class="button small" href="${pageContext.request.contextPath}/ProfileServlet?action=view&amp;id=<c:out value='${p.studentID}'/>">View</a>
                    <a class="button small" href="${pageContext.request.contextPath}/ProfileServlet?action=edit&amp;id=<c:out value='${p.studentID}'/>">Edit</a>
                    <form class="inline" action="${pageContext.request.contextPath}/ProfileServlet" method="post"
                          onsubmit="return confirm('Delete profile ' + this.studentID.value + '?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                        <button type="submit" class="danger small">Delete</button>
                    </form>
                </div>
            </article>
        </c:forEach>
    </div>

    <script>
        var t = document.getElementById('tableView'), c = document.getElementById('cardView');
        var bt = document.getElementById('btnTable'), bc = document.getElementById('btnCards');
        function show(cards) {
            t.style.display = cards ? 'none' : '';
            c.style.display = cards ? '' : 'none';
            bt.classList.toggle('active', !cards);
            bc.classList.toggle('active', cards);
        }
        bt.onclick = function () { show(false); };
        bc.onclick = function () { show(true); };
    </script>
</c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>
