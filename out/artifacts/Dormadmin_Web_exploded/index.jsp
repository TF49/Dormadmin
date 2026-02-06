<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>用户登录</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <!-- 引入 Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- 引入 font-awesome -->
    <link href="https://cdn.bootcss.com/font-awesome/4.7.0/css/font-awesome.min.css" rel="stylesheet">
    <!-- 引入自定义CSS -->
    <link rel="stylesheet" href="<%= request.getContextPath()%>/css/style.css">
</head>
<body>
<div class="container">
    <div class="row">
        <div class="col-md-12">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h3 class="card-title mb-0">宿舍管理系统</h3>
                    <p class="card-subtitle mb-0">管理员登录</p>
                </div>
                <div class="card-body login-form">
                    <form class="form-horizontal" id="login_form" action="/account/login" method="post">
                        <div class="form-group">
                            <i class="fa fa-user fa-lg"></i>
                            <span class="error-message">${usernameError}</span>
                            <input class="form-control required" required placeholder="请输入用户名" type="text" name="username"/>
                        </div>
                        <div class="form-group">
                            <i class="fa fa-lock fa-lg"></i>
                            <span class="error-message">${passwordError}</span>
                            <input class="form-control required" required placeholder="请输入密码" type="password" name="password"/>
                        </div>
                        <div class="form-group">
                            <label class="radio-inline">
                                <input type="radio" name="type" checked value="system" class="radio-inline"> 系统管理员
                            </label>
                            <label class="radio-inline">
                                <input type="radio" name="type" value="dormitory" class="radio-inline"> 宿舍管理员
                            </label>
                        </div>
                        <div class="form-group">
                            <button type="submit" class="btn btn-login">
                                📤 登录
                            </button>
                            <button type="reset" class="btn btn-reset">
                                🔄 重置
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
