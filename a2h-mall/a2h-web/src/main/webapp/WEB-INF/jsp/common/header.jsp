<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>A2H Mall - O2O交易市场</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; background: #f5f5f5; color: #333; }
        .navbar { background: #1a73e8; color: #fff; padding: 0 20px; display: flex; align-items: center; height: 56px; box-shadow: 0 2px 4px rgba(0,0,0,.1); }
        .navbar .logo { font-size: 20px; font-weight: 700; margin-right: 40px; text-decoration: none; color: #fff; }
        .navbar .nav-links { display: flex; gap: 20px; flex: 1; }
        .navbar .nav-links a { color: rgba(255,255,255,.85); text-decoration: none; font-size: 14px; padding: 8px 0; }
        .navbar .nav-links a:hover { color: #fff; }
        .navbar .nav-right { display: flex; align-items: center; gap: 16px; }
        .navbar .nav-right a { color: #fff; text-decoration: none; font-size: 14px; }
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .btn { display: inline-block; padding: 8px 20px; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; text-decoration: none; text-align: center; }
        .btn-primary { background: #1a73e8; color: #fff; }
        .btn-primary:hover { background: #1557b0; }
        .btn-success { background: #34a853; color: #fff; }
        .btn-danger { background: #ea4335; color: #fff; }
        .btn-warning { background: #fbbc04; color: #333; }
        .btn-sm { padding: 4px 12px; font-size: 12px; }
        .search-bar { display: flex; gap: 10px; margin-bottom: 24px; }
        .search-bar input, .search-bar select { padding: 10px 16px; border: 1px solid #ddd; border-radius: 4px; font-size: 14px; }
        .search-bar input[type="text"] { flex: 1; }
        .card { background: #fff; border-radius: 8px; box-shadow: 0 1px 3px rgba(0,0,0,.08); overflow: hidden; transition: box-shadow .2s; }
        .card:hover { box-shadow: 0 4px 12px rgba(0,0,0,.12); }
        .card-body { padding: 16px; }
        .card-title { font-size: 16px; font-weight: 600; margin-bottom: 8px; }
        .card-text { font-size: 13px; color: #666; line-height: 1.5; }
        .grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 20px; }
        .tag { display: inline-block; padding: 2px 8px; border-radius: 3px; font-size: 12px; margin-right: 6px; }
        .tag-service { background: #e8f0fe; color: #1a73e8; }
        .tag-demand { background: #fce8e6; color: #ea4335; }
        .tag-online { background: #e6f4ea; color: #34a853; }
        .tag-offline { background: #fff3e0; color: #e65100; }
        .price { color: #ea4335; font-weight: 700; font-size: 16px; }
        .form-group { margin-bottom: 16px; }
        .form-group label { display: block; margin-bottom: 6px; font-weight: 500; font-size: 14px; }
        .form-group input, .form-group textarea, .form-group select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; font-size: 14px; }
        .form-group textarea { resize: vertical; min-height: 120px; }
        .alert { padding: 12px 16px; border-radius: 4px; margin-bottom: 16px; font-size: 14px; }
        .alert-error { background: #fce8e6; color: #c5221f; }
        .alert-success { background: #e6f4ea; color: #137333; }
        .table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 8px; overflow: hidden; }
        .table th, .table td { padding: 12px 16px; text-align: left; border-bottom: 1px solid #eee; font-size: 14px; }
        .table th { background: #f8f9fa; font-weight: 600; }
        .status-badge { padding: 4px 10px; border-radius: 12px; font-size: 12px; font-weight: 500; }
        .status-pending { background: #fff3e0; color: #e65100; }
        .status-confirmed { background: #e8f0fe; color: #1a73e8; }
        .status-paid { background: #e6f4ea; color: #137333; }
        .status-completed { background: #e6f4ea; color: #0d652d; }
        .status-rejected { background: #fce8e6; color: #c5221f; }
        .status-cancelled { background: #f1f3f4; color: #5f6368; }
        .pagination { display: flex; justify-content: center; gap: 8px; margin-top: 24px; }
        .pagination a { padding: 8px 14px; border: 1px solid #ddd; border-radius: 4px; text-decoration: none; color: #333; font-size: 14px; }
        .pagination a.active { background: #1a73e8; color: #fff; border-color: #1a73e8; }
        .section-title { font-size: 20px; font-weight: 600; margin-bottom: 16px; padding-bottom: 8px; border-bottom: 2px solid #1a73e8; }
        .tabs { display: flex; gap: 0; margin-bottom: 20px; border-bottom: 2px solid #eee; }
        .tabs a { padding: 10px 24px; text-decoration: none; color: #666; font-size: 14px; border-bottom: 2px solid transparent; margin-bottom: -2px; }
        .tabs a.active { color: #1a73e8; border-bottom-color: #1a73e8; font-weight: 600; }
    </style>
</head>
<body>
<nav class="navbar">
    <a href="/" class="logo">A2H Mall</a>
    <div class="nav-links">
        <a href="/">首页</a>
        <a href="/?type=3">服务市场</a>
        <a href="/?type=2">需求大厅</a>
    </div>
    <div class="nav-right">
        <c:choose>
            <c:when test="${not empty user}">
                <a href="/user/messages">消息</a>
                <a href="/order/purchase">我的订单</a>
                <a href="/user/center">${user.nickname}</a>
                <a href="/logout">退出</a>
            </c:when>
            <c:otherwise>
                <a href="/login" class="btn btn-primary btn-sm">登录</a>
                <a href="/register">注册</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>
<div class="container">
