<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div style="max-width:400px; margin:60px auto;">
    <div class="card">
        <div class="card-body" style="padding:32px;">
            <h2 style="text-align:center; margin-bottom:24px;">注册 A2H Mall</h2>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>

            <form action="/register" method="post">
                <div class="form-group">
                    <label for="username">用户名</label>
                    <input type="text" id="username" name="username" required placeholder="请输入用户名">
                </div>
                <div class="form-group">
                    <label for="password">密码</label>
                    <input type="password" id="password" name="password" required placeholder="请输入密码">
                </div>
                <div class="form-group">
                    <label for="nickname">昵称</label>
                    <input type="text" id="nickname" name="nickname" required placeholder="请输入昵称">
                </div>
                <div class="form-group">
                    <label for="phone">手机号</label>
                    <input type="text" id="phone" name="phone" required placeholder="请输入手机号">
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%; padding:12px;">注册</button>
            </form>

            <p style="text-align:center; margin-top:16px; font-size:14px; color:#666;">
                已有账号？<a href="/login">去登录</a>
            </p>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
