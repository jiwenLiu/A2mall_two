<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div style="max-width:400px; margin:60px auto;">
    <div class="card">
        <div class="card-body" style="padding:32px;">
            <h2 style="text-align:center; margin-bottom:24px;">登录 A2H Mall</h2>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>

            <form action="/login" method="post">
                <div class="form-group">
                    <label for="username">用户名</label>
                    <input type="text" id="username" name="username" required placeholder="请输入用户名">
                </div>
                <div class="form-group">
                    <label for="password">密码</label>
                    <input type="password" id="password" name="password" required placeholder="请输入密码">
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%; padding:12px;">登录</button>
            </form>

            <p style="text-align:center; margin-top:16px; font-size:14px; color:#666;">
                还没有账号？<a href="/register">立即注册</a>
            </p>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
