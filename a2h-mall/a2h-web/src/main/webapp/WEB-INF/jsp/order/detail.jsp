<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<div style="max-width:800px; margin:0 auto;">
    <h2 class="section-title">订单详情</h2>

    <div class="card">
        <div class="card-body" style="padding:24px;">
            <table style="width:100%; font-size:14px; line-height:2.2;">
                <tr><td style="color:#999; width:120px;">订单编号</td><td>${order.orderNo}</td></tr>
                <tr><td style="color:#999;">订单标题</td><td>${order.title}</td></tr>
                <tr>
                    <td style="color:#999;">订单金额</td>
                    <td class="price" style="font-size:20px;">&yen;${order.priceCent / 100}</td>
                </tr>
                <tr>
                    <td style="color:#999;">订单状态</td>
                    <td>
                        <c:choose>
                            <c:when test="${order.status == 'PENDING_CONFIRM'}"><span class="status-badge status-pending">待买家确认</span></c:when>
                            <c:when test="${order.status == 'CONFIRMED'}"><span class="status-badge status-confirmed">已确认，待付款</span></c:when>
                            <c:when test="${order.status == 'PAID'}"><span class="status-badge status-paid">已付款，服务中</span></c:when>
                            <c:when test="${order.status == 'COMPLETED'}"><span class="status-badge status-completed">交易完成</span></c:when>
                            <c:when test="${order.status == 'REJECTED'}"><span class="status-badge status-rejected">买家已拒绝</span></c:when>
                            <c:when test="${order.status == 'CANCELLED'}"><span class="status-badge status-cancelled">卖家已取消</span></c:when>
                        </c:choose>
                    </td>
                </tr>
                <tr><td style="color:#999;">订单描述</td><td>${order.content}</td></tr>
                <tr><td style="color:#999;">创建时间</td><td>${order.createTime}</td></tr>
                <c:if test="${order.payTime != null}">
                    <tr><td style="color:#999;">付款时间</td><td>${order.payTime}</td></tr>
                </c:if>
                <c:if test="${order.completeTime != null}">
                    <tr><td style="color:#999;">完成时间</td><td>${order.completeTime}</td></tr>
                </c:if>
            </table>

            <%-- 操作按钮区域 --%>
            <div style="margin-top:24px; padding-top:20px; border-top:1px solid #eee; display:flex; gap:12px;">
                <c:set var="userId" value="${user.id}" />
                <c:set var="isProvider" value="${order.providerId == userId}" />
                <c:set var="isCustomer" value="${order.customerId == userId}" />

                <%-- 买家操作 --%>
                <c:if test="${isCustomer && order.status == 'PENDING_CONFIRM'}">
                    <form action="/order/${order.id}/action" method="post" style="display:inline;">
                        <input type="hidden" name="actionType" value="confirm">
                        <button type="submit" class="btn btn-success">确认订单</button>
                    </form>
                    <form action="/order/${order.id}/action" method="post" style="display:inline;">
                        <input type="hidden" name="actionType" value="reject">
                        <button type="submit" class="btn btn-danger">拒绝订单</button>
                    </form>
                </c:if>

                <%-- 卖家确认收款 --%>
                <c:if test="${isProvider && order.status == 'CONFIRMED'}">
                    <form action="/order/${order.id}/action" method="post" style="display:inline;">
                        <input type="hidden" name="actionType" value="confirmReceived">
                        <button type="submit" class="btn btn-success">确认收款</button>
                    </form>
                </c:if>

                <%-- 买家确认完成 --%>
                <c:if test="${isCustomer && order.status == 'PAID'}">
                    <form action="/order/${order.id}/action" method="post" style="display:inline;">
                        <input type="hidden" name="actionType" value="confirmCompleted">
                        <button type="submit" class="btn btn-success">确认服务完成</button>
                    </form>
                </c:if>

                <%-- 卖家取消 --%>
                <c:if test="${isProvider && (order.status == 'PENDING_CONFIRM' || order.status == 'CONFIRMED')}">
                    <form action="/order/${order.id}/action" method="post" style="display:inline;">
                        <input type="hidden" name="actionType" value="cancel">
                        <button type="submit" class="btn btn-danger">取消订单</button>
                    </form>
                </c:if>
            </div>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>
