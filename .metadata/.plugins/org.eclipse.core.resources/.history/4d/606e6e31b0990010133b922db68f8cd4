<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!-- Topbar -->
<div class="topbar">
    <div class="container">
        <div class="row">
            <div class="col-md-6">
                <ul class="list-inline left-topbar">
                    <li><a href="${pageContext.request.contextPath}/">Trang chủ</a></li>
                    <li><a href="${pageContext.request.contextPath}/about">Giới thiệu</a></li>
                    <li><a href="${pageContext.request.contextPath}/contact">Liên hệ</a></li>
                </ul>
            </div>
            <div class="col-md-6">
                <c:choose>
                    
                    <c:when test="${empty sessionScope.account}">
                        <ul class="list-inline right-topbar pull-right">
                            <li><a href="${pageContext.request.contextPath}/login">Đăng nhập</a></li>
                            <li><a href="${pageContext.request.contextPath}/register">Đăng ký</a></li>
                        </ul>
                    </c:when>
                    
                    
                    <c:otherwise>
                        <ul class="list-inline right-topbar pull-right">
                            <li>
                                <a href="${pageContext.request.contextPath}/member/myaccount">
                                    ${sessionScope.account.fullname}
                                </a> 
                                | 
                                <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
                            </li>
                            <li><i class="search fa fa-search search-button"></i></li>
                        </ul>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>
