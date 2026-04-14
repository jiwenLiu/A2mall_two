<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:20px;">
    <h2 class="section-title" style="margin-bottom:0; border:none; padding:0;">我的商品/服务</h2>
    <a href="/product/publish" class="btn btn-success">发布新帖</a>
</div>

<table class="table">
    <thead>
        <tr>
            <th>标题</th>
            <th>类型</th>
            <th>价格</th>
            <th>服务方式</th>
            <th>浏览量</th>
            <th>状态</th>
            <th>创建时间</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="item" items="${result.data.records}">
            <tr>
                <td><a href="/product/${item.id}">${item.title}</a></td>
                <td>
                    <c:choose>
                        <c:when test="${item.type == 3}"><span class="tag tag-service">服务</span></c:when>
                        <c:otherwise><span class="tag tag-demand">需求</span></c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${not empty item.priceDesc}">${item.priceDesc}</c:when>
                        <c:otherwise>面议</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${item.serviceMethod == 'online'}">线上</c:when>
                        <c:when test="${item.serviceMethod == 'offline'}">线下</c:when>
                        <c:otherwise>-</c:otherwise>
                    </c:choose>
                </td>
                <td>${item.viewCount}</td>
                <td>
                    <c:choose>
                        <c:when test="${item.status == 2}"><span style="color:#34a853;">已上架</span></c:when>
                        <c:when test="${item.status == 3}"><span style="color:#999;">已下架</span></c:when>
                        <c:otherwise><span style="color:#fbbc04;">审核中</span></c:otherwise>
                    </c:choose>
                </td>
                <td>${item.createTime}</td>
            </tr>
        </c:forEach>
        <c:if test="${empty result.data.records}">
            <tr><td colspan="7" style="text-align:center; padding:40px; color:#999;">
                还没有发布任何内容，<a href="/product/publish">去发布</a>
            </td></tr>
        </c:if>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
