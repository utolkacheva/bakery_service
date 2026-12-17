<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Создание заказа</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <h2>Создание производственного заказа</h2>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty products}">
            <p class="empty">Нет изделий с готовыми рецептами.</p>

            <a class="button" href="<c:url value='/recipes/new'/>">
                Создать рецепт
            </a>
        </c:when>

        <c:otherwise>
            <form class="editor" method="post"
                  action="<c:url value='/orders/new'/>">

                <label for="productId">Изделие</label>

                <select id="productId" name="productId" required>

                    <option value="">Выберите изделие</option>

                    <c:forEach var="product" items="${products}">
                        <option value="<c:out value='${product.id}'/>"
                            <c:if test="${product.id.toString() eq param.productId}">
                                selected
                            </c:if>>

                            <c:out value="${product.name}"/> —
                            <c:out value="${product.price}"/> руб.

                        </option>
                    </c:forEach>

                </select>

                <label for="quantity">Количество изделий</label>

                <input id="quantity" type="number" name="quantity"
                       min="1" step="1"
                       value="<c:out value='${param.quantity}'/>" required>

                <div class="actions">
                    <button type="submit">Создать заказ</button>

                    <a class="secondary" href="<c:url value='/orders'/>">
                        Отмена
                    </a>
                </div>

            </form>
        </c:otherwise>
    </c:choose>
</main>

</body>
</html>
