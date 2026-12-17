<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Производственные партии</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<main>
    <div class="page-heading">
        <h2>Производственные партии</h2>

        <a class="button" href="<c:url value='/orders?status=NEW'/>">
            Перейти к производству
        </a>
    </div>

    <c:choose>
        <c:when test="${empty batches}">
            <p class="empty">Производственных партий пока нет.</p>
        </c:when>

        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Изделие</th>
                    <th>Количество</th>
                    <th>Дата завершения</th>
                    <th>Статус</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="batch" items="${batches}">

                    <c:set var="batchOrder"
                           value="${ordersById[batch.orderId]}"/>

                    <tr>
                        <td>
                            <c:out value="${productsById[batchOrder.productId].name}"/>
                        </td>

                        <td>
                            <c:out value="${batchOrder.quantity}"/>
                        </td>

                        <td>
                            <c:out value="${batch.completedAt.format(dateFormat)}"/>
                        </td>

                        <td>
                            <span class="status status-ready">
                                Завершено
                            </span>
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
