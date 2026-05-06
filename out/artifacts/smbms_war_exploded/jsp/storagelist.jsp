<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="/jsp/common/head.jsp"%>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>库存管理页面</span>
    </div>
    <div class="search">
        <form method="get" action="${pageContext.request.contextPath}/jsp/storage.do">
            <input name="method" value="query" class="input-text" type="hidden">
            <span>商品名称：</span>
            <input name="productname" type="text" value="${queryProductName}">
            <input value="查 询" type="submit" id="searchbutton">

        </form>
    </div>
    <!--库存表格 样式-->
    <table class="providerTable" cellpadding="0" cellspacing="0">
        <tr class="firstTr">

            <th width="25%">商品名称</th>
            <th width="25%">商品数量</th>
            <th width="25%">商品单位</th>
            <th width="25%">总金额</th>

        </tr>
        <c:forEach var="storage" items="${storageList}" varStatus="status">
            <tr>

                <td>
                    <span>${storage.productname}</span>
                </td>
                <td>
                    <span>${storage.number}</span>
                </td>
                <td>
                    <span>${storage.unit}</span>
                </td>
                <td>
                    <span>${storage.totalmoney}</span>
                </td>

            </tr>
        </c:forEach>
    </table>
</div>
<!--点击删除按钮后弹出的页面-->
<div class="zhezhao"></div>
<div class="remove" id="removeStorage">
    <div class="removerChid">
        <h2>提示</h2>
        <div class="removeMain">
            <p>你确定要删除该库存项吗？</p>
            <a href="#" id="yes">确定</a>
            <a href="#" id="no">取消</a>
        </div>
    </div>
</div>

<%@include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/storagelist.js"></script>