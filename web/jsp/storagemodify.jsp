<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="/jsp/common/head.jsp"%>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>库存管理页面 >> 库存修改页面</span>
    </div>
    <div class="providerAdd">
        <form id="storageForm" name="storageForm" method="post" action="${pageContext.request.contextPath}/jsp/storage.do">
            <input type="hidden" name="method" value="modifysave">
            <input type="hidden" name="id" value="${storage.id}">
            <div>
                <label for="id">商品编码：</label>
                <input type="text" name="id" id="id" class="text" value="">
                <font color="red"></font>
            </div>
            <div>
                <label for="productname">商品名称：</label>
                <input type="text" name="productname" id="productname" value="${storage.productname}">
                <font color="red"></font>
            </div>
            <div>
                <label for="number">商品数量：</label>
                <input type="text" name="number" id="number" value="${storage.number}">
                <font color="red"></font>
            </div>
            <div>
                <label for="unit">商品单位：</label>
                <input type="text" name="unit" id="unit" value="${storage.unit}">
                <font color="red"></font>
            </div>
            <div>
                <label for="totalmoney">总金额：</label>
                <input type="text" name="totalmoney" id="totalmoney" value="${storage.totalmoney}">
                <font color="red"></font>
            </div>
            <div class="providerAddBtn">
                <input type="submit" name="save" id="save" value="保存">
                <input type="button" id="back" name="back" value="返回" onclick="history.back();">
            </div>
        </form>
    </div>
</div>

<%@include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/storagemodify.js"></script>