<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1 class="main-title">Error</h1>
        <div class="alert alert-error">
            Đã xảy ra lỗi. Vui lòng thử lại sau.
        </div>
        <a href="${pageContext.request.contextPath}/player-index" class="btn-back">Quay lại trang chủ</a>
    </div>
</body>
</html>
