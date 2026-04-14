<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../common/header.jsp" %>

<div style="max-width:600px; margin:0 auto;">
    <h2 class="section-title">发布服务/需求</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <div class="card">
        <div class="card-body" style="padding:24px;">
            <form action="/product/publish" method="post">
                <div class="form-group">
                    <label>类型</label>
                    <select name="type" required>
                        <option value="3">我要卖 - 发布服务</option>
                        <option value="2">我要买 - 发布需求</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>标题</label>
                    <input type="text" name="title" required placeholder="简明扼要描述你的服务或需求" maxlength="100">
                </div>
                <div class="form-group">
                    <label>详细描述</label>
                    <textarea name="content" required placeholder="详细描述内容、范围、要求等" maxlength="2000"></textarea>
                </div>
                <div class="form-group">
                    <label>价格描述</label>
                    <input type="text" name="priceDesc" placeholder="如: 100-200元/次、面议">
                </div>
                <div class="form-group">
                    <label>服务方式</label>
                    <select name="serviceMethod">
                        <option value="">请选择</option>
                        <option value="online">线上</option>
                        <option value="offline">线下</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>服务地点</label>
                    <input type="text" name="serviceLocation" placeholder="如: 北京、上海、全国">
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%; padding:12px;">发布</button>
            </form>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>
