<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Рецепты</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <div class="page-heading">
        <h2>Рецепты изделий</h2>

        <a class="button" href="<c:url value='/recipes/new'/>">
            Создать рецепт
        </a>
    </div>

    <c:choose>
        <c:when test="${empty recipes}">
            <p class="empty">Рецептов пока нет.</p>
        </c:when>

        <c:otherwise>
            <div class="recipe-grid">

                <c:forEach var="recipe" items="${recipes}">
                    <section class="recipe-card">

                        <h3>
                            <c:out value="${productsById[recipe.productId].name}"/>
                        </h3>

                        <p class="recipe-caption">Расход на одно изделие</p>

                        <c:forEach var="entry" items="${recipe.ingredientAmounts}">
                            <div class="recipe-row">

                                <span>
                                    <c:out value="${ingredientsById[entry.key].name}"/>
                                </span>

                                <strong>
                                    <c:out value="${entry.value}"/>
                                    <c:out value="${ingredientsById[entry.key].unit}"/>
                                </strong>

                            </div>
                        </c:forEach>

                    </section>
                </c:forEach>

            </div>
        </c:otherwise>
    </c:choose>
</main>

</body>
</html>
