<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div class="search-bar">
    <form action="/" method="get" style="display:flex; gap:10px; width:100%;">
        <input type="text" name="keyword" placeholder="搜索服务或需求..." value="${keyword}">
        <select name="type">
            <option value="">全部类型</option>
            <option value="3" ${type == 3 ? 'selected' : ''}>服务帖</option>
            <option value="2" ${type == 2 ? 'selected' : ''}>需求帖</option>
        </select>
        <input type="text" name="location" placeholder="城市" value="${location}" style="width:120px;">
        <button type="submit" class="btn btn-primary">搜索</button>
    </form>
</div>

<c:if test="${not empty user}">
    <div style="margin-bottom:20px;">
        <a href="/product/publish" class="btn btn-success">发布服务/需求</a>
    </div>
</c:if>

<h2 class="section-title">
    <c:choose>
        <c:when test="${type == 3}">服务市场</c:when>
        <c:when test="${type == 2}">需求大厅</c:when>
        <c:otherwise>热门推荐</c:otherwise>
    </c:choose>
</h2>

<div class="grid">
    <c:forEach var="item" items="${result.data.records}">
        <a href="/product/${item.id}" style="text-decoration:none; color:inherit;">
            <div class="card">
                <div class="card-body">
                    <div style="margin-bottom:8px;">
                        <c:choose>
                            <c:when test="${item.type == 3}">
                                <span class="tag tag-service">服务</span>
                            </c:when>
                            <c:otherwise>
                                <span class="tag tag-demand">需求</span>
                            </c:otherwise>
                        </c:choose>
                        <c:if test="${not empty item.serviceMethod}">
                            <c:choose>
                                <c:when test="${item.serviceMethod == 'online'}">
                                    <span class="tag tag-online">线上</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="tag tag-offline">线下</span>
                                </c:otherwise>
                            </c:choose>
                        </c:if>
                    </div>
                    <div class="card-title">${item.title}</div>
                    <div class="card-text" style="height:40px; overflow:hidden;">${item.content}</div>
                    <div style="display:flex; justify-content:space-between; align-items:center; margin-top:12px;">
                        <span class="price">
                            <c:choose>
                                <c:when test="${not empty item.priceDesc}">${item.priceDesc}</c:when>
                                <c:when test="${item.priceCent != null}">&yen;${item.priceCent / 100}</c:when>
                                <c:otherwise>面议</c:otherwise>
                            </c:choose>
                        </span>
                        <c:if test="${not empty item.serviceLocation}">
                            <span style="font-size:12px; color:#999;">${item.serviceLocation}</span>
                        </c:if>
                    </div>
                </div>
            </div>
        </a>
    </c:forEach>
</div>

<c:if test="${empty result.data.records}">
    <div style="text-align:center; padding:60px 0; color:#999;">
        <p style="font-size:18px;">暂无内容</p>
        <p style="margin-top:8px;">试试其他关键词，或<a href="/product/publish">发布一个</a></p>
    </div>
</c:if>

<%@ include file="common/footer.jsp" %>
