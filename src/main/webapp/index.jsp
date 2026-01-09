<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Player Information</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <h1 class="main-title">Player Information</h1>
        
        <c:if test="${not empty param.success}">
            <div class="alert alert-success">
                <c:choose>
                    <c:when test="${param.success == 'added'}">Thêm thành công!</c:when>
                    <c:when test="${param.success == 'updated'}">Cập nhật thành công!</c:when>
                    <c:when test="${param.success == 'deleted'}">Xóa thành công!</c:when>
                </c:choose>
            </div>
        </c:if>
        
        <c:if test="${not empty param.error}">
            <div class="alert alert-error">
                <c:choose>
                    <c:when test="${param.error == 'playernamerequired'}">Vui lòng nhập tên cầu thủ</c:when>
                    <c:when test="${param.error == 'playeragerequired'}">Vui lòng nhập tuổi cầu thủ</c:when>
                    <c:when test="${param.error == 'indexrequired'}">Vui lòng chọn chỉ số</c:when>
                    <c:when test="${param.error == 'valuerequired'}">Vui lòng nhập giá trị</c:when>
                    <c:when test="${param.error == 'valueoutofrange'}">Giá trị nằm ngoài phạm vi cho phép</c:when>
                    <c:when test="${param.error == 'addfailed'}">Không thể thêm dữ liệu</c:when>
                    <c:when test="${param.error == 'updatefailed'}">Không thể cập nhật dữ liệu</c:when>
                    <c:when test="${param.error == 'deletefailed'}">Không thể xóa dữ liệu</c:when>
                    <c:otherwise>Đã xảy ra lỗi: ${param.error}</c:otherwise>
                </c:choose>
            </div>
        </c:if>
        
        <div class="form-section">
            <form action="${pageContext.request.contextPath}/player-index" method="post" class="player-form">
                <input type="hidden" name="action" value="add">
                <div class="form-grid">
                    <div class="form-group">
                        <label for="playerName">Player name:</label>
                        <input type="text" id="playerName" name="playerName" placeholder="Player name" required maxlength="64">
                    </div>
                    
                    <div class="form-group">
                        <label for="playerAge">Player age:</label>
                        <input type="text" id="playerAge" name="playerAge" placeholder="Player age" required maxlength="10">
                    </div>
                    
                    <div class="form-group">
                        <label for="indexId">Index name:</label>
                        <select id="indexId" name="indexId" required>
                            <option value="">Index name</option>
                            <c:forEach var="indexer" items="${indexers}">
                                <option value="${indexer.indexId}">${indexer.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="value">Value:</label>
                        <input type="number" id="value" name="value" placeholder="value" step="0.1" required>
                    </div>
                </div>
                
                <button type="submit" class="btn-add">
                    <i class="fas fa-plus"></i> Add
                </button>
            </form>
        </div>
        
        <div class="table-section">
            <table class="player-table">
                <thead>
                    <tr>
                        <th>Id</th>
                        <th>Player name</th>
                        <th>Player age</th>
                        <th>Index name</th>
                        <th>Value</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="playerIndex" items="${playerIndices}">
                        <tr>
                            <td>${playerIndex.id}</td>
                            <td>${playerIndex.playerName}</td>
                            <td>${playerIndex.playerAge}</td>
                            <td>${playerIndex.indexName}</td>
                            <td>${playerIndex.value}</td>
                            <td>
                                <div class="action-buttons">
                                    <a href="${pageContext.request.contextPath}/player-index?action=edit&id=${playerIndex.id}" 
                                       class="btn-edit" title="Edit">
                                        <i class="fas fa-pencil-alt"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/player-index?action=delete&id=${playerIndex.id}" 
                                       class="btn-delete" title="Delete"
                                       onclick="return confirm('Bạn có chắc chắn muốn xóa bản ghi này?');">
                                        <i class="fas fa-trash"></i>
                                    </a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
    
    <footer class="footer">
        Số 8, Tôn Thất Thuyết, Cầu giấy, Hà Nội.
    </footer>
</body>
</html>
