<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Склад ингредиентов</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <div class="page-heading">
        <h2>Склад ингредиентов</h2>

        <a class="button" href="<c:url value='/ingredients/new'/>">
            Добавить ингредиент
        </a>
    </div>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty ingredients}">
            <p class="empty">Склад пока пуст.</p>
        </c:when>

        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Ингредиент</th>
                    <th>Единица измерения</th>
                    <th>Остаток</th>
                    <th>Пополнение</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="ingredient" items="${ingredients}">
                    <tr>
                        <td><c:out value="${ingredient.name}"/></td>
                        <td><c:out value="${ingredient.unit}"/></td>
                        <td><c:out value="${ingredient.quantity}"/></td>
                        <td>
                            <form class="restock-form" method="post"
                                  action="<c:url value='/ingredients/restock'/>">

                                <input type="hidden" name="id"
                                       value="<c:out value='${ingredient.id}'/>">

                                <input type="number" name="amount"
                                       min="0" step="any"
                                       placeholder="Количество"
                                       required>

                                <button type="submit">Пополнить</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</main>

</body>
</html>
