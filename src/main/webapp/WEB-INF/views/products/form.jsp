<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Добавление изделия</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<header>
    <h1>Bakery Service</h1>
    <nav>
        <a href="<c:url value='/products'/>">Каталог</a>
    </nav>
</header>

<main>
    <h2>Добавление изделия</h2>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form class="editor" method="post"
          action="<c:url value='/products/new'/>">

        <label for="name">Название изделия</label>
        <input id="name" type="text" name="name"
               value="<c:out value='${name}'/>" required>

        <label for="category">Категория</label>
        <input id="category" type="text" name="category"
               value="<c:out value='${category}'/>" required>

        <label for="price">Цена, руб.</label>
        <input id="price" type="number" name="price"
               min="0.01" step="0.01"
               value="<c:out value='${price}'/>" required>

        <div class="actions">
            <button type="submit">Добавить</button>
            <a class="secondary" href="<c:url value='/products'/>">
                Отмена
            </a>
        </div>

    </form>
</main>

</body>
</html>
