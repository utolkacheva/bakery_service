<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ошибка сервера</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main class="error-page">
    <div class="error-code">500</div>

    <h2>Внутренняя ошибка сервера</h2>

    <p>Не удалось выполнить операцию. Попробуйте позже.</p>

    <a class="button" href="<c:url value='/products'/>">
        Вернуться в каталог
    </a>
</main>

</body>
</html>