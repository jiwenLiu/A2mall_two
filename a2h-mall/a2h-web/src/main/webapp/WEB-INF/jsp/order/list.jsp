<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<h2 class="section-title">我的订单</h2>

<div class="tabs">
    <a href="/order/sales" class="${activeTab == 'sales' ? 'active' : ''}">我卖出的</a>
    <a href="/order/purchase" class="${activeTab == 'purchase' ? 'active' : ''}">我买到的</a>
</div>

<table class="table">
    <thead>
        <tr>
            <th>订单编号</th>
            <th>标题</th>
            <th>金额</th>
            <th>状态</th>
            <th>创建时间</th>
            <th>操作</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="item" items="${result.data.records}">
            <tr>
                <td>${item.orderNo}</td>
                <td>${item.title}</td>
                <td class="price">&yen;${item.priceCent / 100}</td>
                <td>
                    <c:choose>
                        <c:when test="${item.status == 'PENDING_CONFIRM'}"><span class="status-badge status-pending">待确认</span></c:when>
                        <c:when test="${item.status == 'CONFIRMED'}"><span class="status-badge status-confirmed">已确认</span></c:when>
                        <c:when test="${item.status == 'PAID'}"><span class="status-badge status-paid">已付款</span></c:when>
                        <c:when test="${item.status == 'COMPLETED'}"><span class="status-badge status-completed">已完成</span></c:when>
                        <c:when test="${item.status == 'REJECTED'}"><span class="status-badge status-rejected">已拒绝</span></c:when>
                        <c:when test="${item.status == 'CANCELLED'}"><span class="status-badge status-cancelled">已取消</span></c:when>
                    </c:choose>
                </td>
                <td>${item.createTime}</td>
                <td><a href="/order/${item.id}" class="btn btn-primary btn-sm">查看</a></td>
            </tr>
        </c:forEach>
        <c:if test="${empty result.data.records}">
            <tr><td colspan="6" style="text-align:center; padding:40px; color:#999;">暂无订单</td></tr>
        </c:if>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
