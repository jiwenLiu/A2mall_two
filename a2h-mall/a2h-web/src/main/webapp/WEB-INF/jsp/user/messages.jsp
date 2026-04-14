<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<h2 class="section-title">我的消息</h2>

<div style="display:flex; flex-direction:column; gap:12px;">
    <c:forEach var="msg" items="${result.data.records}">
        <div class="card">
            <div class="card-body" style="display:flex; justify-content:space-between; align-items:flex-start;">
                <div>
                    <div style="display:flex; align-items:center; gap:8px; margin-bottom:6px;">
                        <c:choose>
                            <c:when test="${msg.messageType == 'ORDER'}"><span class="tag tag-service">订单</span></c:when>
                            <c:when test="${msg.messageType == 'PAYMENT'}"><span class="tag tag-demand">支付</span></c:when>
                            <c:when test="${msg.messageType == 'SYSTEM'}"><span class="tag" style="background:#f1f3f4; color:#5f6368;">系统</span></c:when>
                            <c:otherwise><span class="tag tag-online">聊天</span></c:otherwise>
                        </c:choose>
                        <c:if test="${msg.readStatus == 0}">
                            <span style="width:8px; height:8px; border-radius:50%; background:#ea4335; display:inline-block;"></span>
                        </c:if>
                    </div>
                    <div style="font-size:14px; line-height:1.6;">${msg.content}</div>
                    <div style="font-size:12px; color:#999; margin-top:6px;">${msg.createTime}</div>
                </div>
                <c:if test="${msg.ackStatus == 0}">
                    <form action="/api/message/${msg.id}/ack" method="post">
                        <button type="submit" class="btn btn-primary btn-sm">已处理</button>
                    </form>
                </c:if>
            </div>
        </div>
    </c:forEach>

    <c:if test="${empty result.data.records}">
        <div style="text-align:center; padding:60px 0; color:#999;">
            <p style="font-size:18px;">暂无消息</p>
        </div>
    </c:if>
</div>

<%@ include file="../common/footer.jsp" %>
