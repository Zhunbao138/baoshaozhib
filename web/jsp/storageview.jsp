<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="/jsp/common/head.jsp"%>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>库存管理页面 >> 信息查看</span>
    </div>
    <div class="providerView">
        <p><strong>商品编码：</strong><span>${storage.id}</span></p>
        <p><strong>商品名称：</strong><span>${storage.productname}</span></p>
        <p><strong>商品数量：</strong><span>${storage.number}</span></p>
        <p><strong>商品单位：</strong><span>${storage.unit}</span></p>
        <p><strong>总金额：</strong><span>${storage.totalmoney}</span></p>
        <p><strong>创建时间：</strong><span><fmt:formatDate value="${storage.createTime}" pattern="yyyy-MM-dd"/></span></p>
        <div class="providerAddBtn">
            <input type="button" id="back" name="back" value="返回" onclick="location.href='jsp/storage.do?method=query';">
        </div>
    </div>
</div>

<%@include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/storageview.js"></script>