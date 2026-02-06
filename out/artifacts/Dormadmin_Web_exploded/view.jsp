<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>SSM整合测试</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body
        {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px 0;
        }
        .card
        {
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
            border: none;
            margin-bottom: 20px;
        }
        .card-header
        {
            border-radius: 15px 15px 0 0 !important;
            background: linear-gradient(to right, #4b6cb7, #182848);
        }
        .table-custom
        {
            background-color: #fff;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }
        .table-custom thead
        {
            background: linear-gradient(to right, #ff7e5f, #feb47b);
        }
        .table-custom th
        {
            color: white;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }
        .table-custom tbody tr:hover
        {
            background-color: #f8f9fa;
            transform: scale(1.01);
            transition: all 0.2s ease;
        }
        .user-count
        {
            background: linear-gradient(to right, #00b09b, #96c93d);
            color: white;
            border-radius: 20px;
            padding: 8px 20px;
            font-weight: bold;
        }
        .empty-message
        {
            background: linear-gradient(to right, #ffecd2, #fcb69f);
            border-radius: 10px;
            padding: 20px;
            text-align: center;
            font-weight: 500;
        }
        .action-btn
        {
            margin: 0 2px;
        }
        .modal-content
        {
            border-radius: 15px;
            border: none;
        }
        .modal-header
        {
            background: linear-gradient(to right, #4b6cb7, #182848);
            color: white;
            border-radius: 15px 15px 0 0 !important;
        }
        .btn-add
        {
            background: linear-gradient(to right, #00b09b, #96c93d);
            border: none;
            border-radius: 20px;
            padding: 8px 20px;
            font-weight: bold;
        }
        .btn-delete
        {
            background: linear-gradient(to right, #ff416c, #ff4b2b);
            border: none;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <div class="row">
        <div class="col-md-12">
            <!-- 用户列表卡片 -->
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h3 class="card-title mb-0">👥 用户信息管理系统</h3>
                </div>
                <div class="card-body">
                    <h5 class="card-subtitle mb-3">📋 读取用户信息如下：</h5>

                    <c:if test="${empty list}">
                        <div class="empty-message">
                            📭 暂无用户信息
                        </div>
                    </c:if>

                    <c:if test="${not empty list}">
                        <div class="table-responsive">
                            <table class="table table-custom">
                                <thead>
                                <tr>
                                    <th scope="col" class="text-center">🆔 ID</th>
                                    <th scope="col">👤 用户名</th>
                                    <th scope="col">🔒 密码</th>
                                    <th scope="col" class="text-center">⚙️ 操作</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${list}" var="person">
                                    <tr>
                                        <td class="text-center fw-bold">${person.id}</td>
                                        <td>
                                            <span class="badge bg-success me-2">✓</span>
                                                ${person.name}
                                        </td>
                                        <td>
                                            <span class="badge bg-warning me-2">🔑</span>
                                                ${person.password}
                                        </td>
                                        <td class="text-center">
                                            <button type="button" class="btn btn-danger btn-sm action-btn delete-btn"
                                                    data-id="${person.id}" data-name="${person.name}">
                                                🗑️ 删除
                                            </button>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:if>
                </div>
                <div class="card-footer text-center">
                    <span class="user-count">
                        📊 总计: ${empty list ? 0 : list.size()} 个用户
                    </span>
                </div>
            </div>

            <!-- 新增用户卡片 -->
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h3 class="card-title mb-0">➕ 新增用户</h3>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/person/add" method="post">
                        <div class="row">
                            <div class="col-md-4">
                                <label for="name" class="form-label">👤 用户名</label>
                                <input type="text" class="form-control" id="name" name="name" required>
                            </div>
                            <div class="col-md-4">
                                <label for="password" class="form-label">🔒 密码</label>
                                <input type="password" class="form-control" id="password" name="password" required>
                            </div>
                            <div class="col-md-4 d-flex align-items-end">
                                <button type="submit" class="btn btn-add w-100">
                                    📤 添加用户
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- 删除确认模态框 -->
<div class="modal fade" id="deleteModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">⚠️ 确认删除</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                确定要删除用户 <strong id="deleteUserName"></strong> 吗？此操作不可恢复！
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                <button type="button" class="btn btn-danger" id="confirmDelete">确认删除</button>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function()
    {
        let deleteId = null;

        // 删除按钮点击事件
        document.querySelectorAll('.delete-btn').forEach(button =>
        {
            button.addEventListener('click', function()
            {
                deleteId = this.getAttribute('data-id');
                const userName = this.getAttribute('data-name');
                document.getElementById('deleteUserName').textContent = userName;
                const deleteModal = new bootstrap.Modal(document.getElementById('deleteModal'));
                deleteModal.show();
            });
        });

        // 确认删除按钮点击事件
        document.getElementById('confirmDelete').addEventListener('click', function()
        {
            if (deleteId)
            {
                window.location.href = '${pageContext.request.contextPath}/person/delete/' + deleteId;
            }
        });
    });
</script>
</body>
</html>