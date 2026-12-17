<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Создание рецепта</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <h2>Создание рецепта</h2>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty products or empty ingredients}">
            <p class="empty">
                Для создания рецепта необходимо добавить изделия и ингредиенты.
            </p>

            <div class="actions">
                <a class="button" href="<c:url value='/products/new'/>">
                    Добавить изделие
                </a>

                <a class="secondary" href="<c:url value='/ingredients/new'/>">
                    Добавить ингредиент
                </a>
            </div>
        </c:when>

        <c:otherwise>
            <form class="editor" method="post"
                  action="<c:url value='/recipes/new'/>">

                <label for="productId">Изделие</label>

                <select id="productId" name="productId" required>

                    <option value="">Выберите изделие</option>

                    <c:forEach var="product" items="${products}">
                        <option value="<c:out value='${product.id}'/>"
                            <c:if test="${product.id.toString() eq param.productId}">
                                selected
                            </c:if>>
                            <c:out value="${product.name}"/>
                        </option>
                    </c:forEach>

                </select>

                <h3>Состав рецепта</h3>

                <p class="recipe-caption">
                    Укажите расход на одно изделие.
                    Ненужные ингредиенты оставьте пустыми.
                </p>

                <c:forEach var="ingredient" items="${ingredients}">

                    <c:set var="fieldName" value="amount_${ingredient.id}"/>

                    <label for="${fieldName}">
                        <c:out value="${ingredient.name}"/>
                        (<c:out value="${ingredient.unit}"/>)
                    </label>

                    <input id="${fieldName}" type="number"
                           name="${fieldName}" min="0" step="any"
                           placeholder="Расход"
                           value="<c:out value='${param[fieldName]}'/>">

                </c:forEach>

                <div class="actions">
                    <button type="submit">Создать рецепт</button>

                    <a class="secondary" href="<c:url value='/recipes'/>">
                        Отмена
                    </a>
                </div>

            </form>
        </c:otherwise>
    </c:choose>
</main>

</body>
</html>