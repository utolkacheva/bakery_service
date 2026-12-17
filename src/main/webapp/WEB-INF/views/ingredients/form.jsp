<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Добавление ингредиента</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <h2>Добавление ингредиента</h2>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form class="editor" method="post"
          action="<c:url value='/ingredients/new'/>">

        <label for="name">Название ингредиента</label>
        <input id="name" type="text" name="name"
               value="<c:out value='${name}'/>" required>

        <label for="unit">Единица измерения</label>
        <input id="unit" type="text" name="unit"
               placeholder="кг, л, шт."
               value="<c:out value='${unit}'/>" required>

        <label for="quantity">Начальный остаток</label>
        <input id="quantity" type="number"
               name="quantity" min="0" step="any"
               value="<c:out value='${quantity}'/>" required>

        <div class="actions">
            <button type="submit">Добавить</button>

            <a class="secondary" href="<c:url value='/ingredients'/>">
                Отмена
            </a>
        </div>
    </form>
</main>

</body>
</html>
