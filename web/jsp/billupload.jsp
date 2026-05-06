<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="/jsp/common/head.jsp"%>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>订单管理页面 >> 订单上传页面</span>
    </div>
    <div class="billUpload">
        <form id="billUploadForm" method="post" enctype="multipart/form-data" action="${pageContext.request.contextPath}/jsp/billupload.do">
            <label for="file">上传订单文件：</label>
            <input type="file" name="file" id="file" />
            <input type="submit" value="上传">
        </form>

    </div>
</div>

<%@include file="/jsp/common/foot.jsp" %>
