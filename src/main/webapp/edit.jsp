<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Player Information</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <h1 class="main-title">Edit Player Information</h1>
        
        <c:if test="${empty playerIndex}">
            <div class="alert alert-error">Không tìm thấy dữ liệu để chỉnh sửa</div>
            <a href="${pageContext.request.contextPath}/player-index" class="btn-back">Quay lại</a>
        </c:if>
        
        <c:if test="${not empty playerIndex}">
            <div class="form-section">
                <form action="${pageContext.request.contextPath}/player-index" method="post" class="player-form">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="${playerIndex.id}">
                    
                    <div class="form-grid">
                        <div class="form-group">
                            <label for="playerName">Player name:</label>
                            <input type="text" id="playerName" name="playerName" 
                                   value="${playerIndex.playerName}" 
                                   placeholder="Player name" required maxlength="64">
                        </div>
                        
                        <div class="form-group">
                            <label for="playerAge">Player age:</label>
                            <input type="text" id="playerAge" name="playerAge" 
                                   value="${playerIndex.playerAge}" 
                                   placeholder="Player age" required maxlength="10">
                        </div>
                        
                        <div class="form-group">
                            <label for="indexId">Index name:</label>
                            <select id="indexId" name="indexId" required>
                                <option value="">Index name</option>
                                <c:forEach var="indexer" items="${indexers}">
                                    <option value="${indexer.indexId}" 
                                            ${indexer.indexId == playerIndex.indexId ? 'selected' : ''}>
                                        ${indexer.name}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        
                        <div class="form-group">
                            <label for="value">Value:</label>
                            <input type="number" id="value" name="value" 
                                   value="${playerIndex.value}" 
                                   placeholder="value" step="0.1" required>
                        </div>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn-add">
                            <i class="fas fa-save"></i> Update
                        </button>
                        <a href="${pageContext.request.contextPath}/player-index" class="btn-cancel">Cancel</a>
                    </div>
                </form>
            </div>
        </c:if>
    </div>
    
    <footer class="footer">
        Số 8, Tôn Thất Thuyết, Cầu giấy, Hà Nội.
    </footer>
</body>
</html>
