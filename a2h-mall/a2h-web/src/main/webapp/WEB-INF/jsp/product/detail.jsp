<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<div style="max-width:800px; margin:0 auto;">
    <div class="card">
        <div class="card-body" style="padding:32px;">
            <div style="margin-bottom:12px;">
                <c:choose>
                    <c:when test="${product.type == 3}"><span class="tag tag-service">服务</span></c:when>
                    <c:otherwise><span class="tag tag-demand">需求</span></c:otherwise>
                </c:choose>
                <c:if test="${product.serviceMethod == 'online'}"><span class="tag tag-online">线上</span></c:if>
                <c:if test="${product.serviceMethod == 'offline'}"><span class="tag tag-offline">线下</span></c:if>
            </div>

            <h1 style="font-size:24px; margin-bottom:16px;">${product.title}</h1>

            <div style="display:flex; gap:24px; margin-bottom:20px; color:#666; font-size:14px;">
                <c:if test="${not empty product.serviceLocation}">
                    <span>📍 ${product.serviceLocation}</span>
                </c:if>
                <span>👁 ${product.viewCount} 次浏览</span>
            </div>

            <div class="price" style="font-size:24px; margin-bottom:24px;">
                <c:choose>
                    <c:when test="${not empty product.priceDesc}">${product.priceDesc}</c:when>
                    <c:when test="${product.priceCent != null}">&yen;${product.priceCent / 100}</c:when>
                    <c:otherwise>面议</c:otherwise>
                </c:choose>
            </div>

            <div style="border-top:1px solid #eee; padding-top:20px; line-height:1.8; white-space:pre-wrap;">${product.content}</div>

            <c:if test="${not empty user}">
                <div style="margin-top:32px; padding-top:20px; border-top:1px solid #eee;">
                    <c:choose>
                        <c:when test="${product.type == 3}">
                            <p style="margin-bottom:12px; color:#666;">想购买此服务？联系卖家下单</p>
                        </c:when>
                        <c:otherwise>
                            <p style="margin-bottom:12px; color:#666;">能满足此需求？联系买家接单</p>
                        </c:otherwise>
                    </c:choose>
                    <a href="/user/messages" class="btn btn-primary">发消息</a>
                </div>
            </c:if>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>
