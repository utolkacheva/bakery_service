<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Каталог изделий</title>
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
    <div class="page-heading">
        <h2>Каталог изделий</h2>
        <a class="button" href="<c:url value='/products/new'/>">
            Добавить изделие
        </a>
    </div>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>
    <form class="search-form" method="get"
          action="<c:url value='/products'/>">

        <input type="search" name="query"
               placeholder="Поиск по названию или категории"
               value="<c:out value='${query}'/>">

        <button type="submit">Найти</button>

        <a class="secondary" href="<c:url value='/products'/>">
            Сбросить
        </a>
    </form>
    <c:choose>
        <c:when test="${empty products}">
            <p class="empty">Изделия не найдены.</p>
        </c:when>

        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Название</th>
                    <th>Категория</th>
                    <th>Цена, руб.</th>
                    <th>Действие</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="product" items="${products}">
                    <tr>
                        <td><c:out value="${product.name}"/></td>
                        <td><c:out value="${product.category}"/></td>
                        <td><c:out value="${product.price}"/></td>
                        <td>
                            <form method="post"
                                  action="<c:url value='/products/delete'/>">

                                <input type="hidden" name="id"
                                       value="<c:out value='${product.id}'/>">

                                <button class="danger" type="submit"
                                        onclick="return confirm('Удалить изделие?')">
                                    Удалить
                                </button>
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
