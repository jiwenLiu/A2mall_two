<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<div style="max-width:800px; margin:0 auto;">
    <h2 class="section-title">个人中心</h2>

    <div class="card" style="margin-bottom:20px;">
        <div class="card-body" style="padding:24px; display:flex; align-items:center; gap:20px;">
            <div style="width:64px; height:64px; border-radius:50%; background:#1a73e8; color:#fff; display:flex; align-items:center; justify-content:center; font-size:24px; font-weight:700;">
                ${user.nickname.substring(0,1)}
            </div>
            <div>
                <h3 style="font-size:18px;">${user.nickname}</h3>
                <p style="color:#666; font-size:14px; margin-top:4px;">
                    <c:choose>
                        <c:when test="${user.role == 'PROVIDER'}">卖家</c:when>
                        <c:when test="${user.role == 'CUSTOMER'}">买家</c:when>
                        <c:otherwise>买家 &amp; 卖家</c:otherwise>
                    </c:choose>
                    <c:if test="${user.realnameStatus == 2}"> · 已实名认证</c:if>
                </p>
            </div>
        </div>
    </div>

    <div class="grid" style="grid-template-columns: repeat(2, 1fr);">
        <a href="/user/my-products" style="text-decoration:none; color:inherit;">
            <div class="card">
                <div class="card-body" style="text-align:center; padding:24px;">
                    <div style="font-size:32px; margin-bottom:8px;">🏪</div>
                    <div style="font-weight:600;">我的商品/服务</div>
                    <div style="color:#999; font-size:13px; margin-top:4px;">管理已发布的帖子</div>
                </div>
            </div>
        </a>
        <a href="/order/sales" style="text-decoration:none; color:inherit;">
            <div class="card">
                <div class="card-body" style="text-align:center; padding:24px;">
                    <div style="font-size:32px; margin-bottom:8px;">📦</div>
                    <div style="font-weight:600;">我卖出的</div>
                    <div style="color:#999; font-size:13px; margin-top:4px;">销售订单管理</div>
                </div>
            </div>
        </a>
        <a href="/order/purchase" style="text-decoration:none; color:inherit;">
            <div class="card">
                <div class="card-body" style="text-align:center; padding:24px;">
                    <div style="font-size:32px; margin-bottom:8px;">🛍️</div>
                    <div style="font-weight:600;">我买到的</div>
                    <div style="color:#999; font-size:13px; margin-top:4px;">采购订单管理</div>
                </div>
            </div>
        </a>
        <a href="/user/messages" style="text-decoration:none; color:inherit;">
            <div class="card">
                <div class="card-body" style="text-align:center; padding:24px;">
                    <div style="font-size:32px; margin-bottom:8px;">💬</div>
                    <div style="font-weight:600;">我的消息</div>
                    <div style="color:#999; font-size:13px; margin-top:4px;">站内消息与通知</div>
                </div>
            </div>
        </a>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>
