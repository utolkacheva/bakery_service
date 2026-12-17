<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Заказы</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <div class="page-heading">
        <h2>Производственные заказы</h2>

        <a class="button" href="<c:url value='/orders/new'/>">
            Создать заказ
        </a>
    </div>

    <div class="filters">
        <a class="${pending ? 'secondary' : 'button'}"
           href="<c:url value='/orders'/>">
            Все заказы
        </a>

        <a class="${pending ? 'button' : 'secondary'}"
           href="<c:url value='/orders?status=NEW'/>">
            Ожидают производства
        </a>
    </div>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty orders}">
            <p class="empty">Заказов пока нет.</p>
        </c:when>

        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Изделие</th>
                    <th>Количество</th>
                    <th>Сумма, руб.</th>
                    <th>Статус</th>
                    <th>Действия</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="order" items="${orders}">
                    <tr>
                        <td>
                            <c:out value="${productsById[order.productId].name}"/>
                        </td>

                        <td><c:out value="${order.quantity}"/></td>
                        <td><c:out value="${order.totalPrice}"/></td>

                        <td>
                            <c:choose>
                                <c:when test="${order.status eq 'NEW'}">
                                    <span class="status status-new">Новый</span>
                                </c:when>

                                <c:when test="${order.status eq 'READY'}">
                                    <span class="status status-ready">Готов</span>
                                </c:when>

                                <c:when test="${order.status eq 'CANCELLED'}">
                                    <span class="status status-cancelled">
                                        Отменён
                                    </span>
                                </c:when>
                            </c:choose>
                        </td>

                        <td>
                            <c:if test="${order.status eq 'NEW'}">

                                <form class="order-actions" method="post"
                                      action="<c:url value='/orders'/>">

                                    <input type="hidden" name="id"
                                           value="<c:out value='${order.id}'/>">

                                    <button type="submit" name="action"
                                            value="produce">
                                        Произвести
                                    </button>

                                    <button class="danger" type="submit"
                                            name="action" value="cancel"
                                            onclick="return confirm('Отменить заказ?')">
                                        Отменить
                                    </button>
                                </form>

                            </c:if>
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
