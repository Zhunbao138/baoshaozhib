<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/jsp/common/head.jsp" %>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>会员管理页面 >> 会员修改页面</span>
    </div>
    <div class="providerAdd">
        <form id="vipForm" name="vipForm" method="post" action="${pageContext.request.contextPath}/jsp/vip.do">
            <input type="hidden" name="method" value="modifysave">
            <input type="hidden" name="id" value="${vip.id}">
            <div>
                <label for="id">会员编号：</label>
                <input type="text" name="id" id="id" class="text" value="${vip.id}" readonly>
                <font color="red"></font>
            </div>
            <div>
                <label for="name">会员姓名：</label>
                <input type="text" name="name" id="name" class="text" value="${vip.name}">
                <font color="red"></font>
            </div>
            <div>
                <label for="phone">手机号：</label>
                <input type="text" name="phone" id="phone" class="text" value="${vip.phone}">
                <font color="red"></font>
            </div>
            <div>
                <label for="balance">余额：</label>
                <input type="text" name="balance" id="balance" class="text" value="${vip.balance}">
                <font color="red"></font>
            </div>
            <div>
                <label for="points">积分：</label>
                <input type="text" name="points" id="points" class="text" value="${vip.points}">
                <font color="red"></font>
            </div>
            <div>
                <label for="birthday">生日：</label>
                <input type="text" name="birthday" id="birthday" class="text" value="${vip.birthday}">
                <font color="red"></font>
            </div>
            <div class="providerAddBtn">
                <input type="submit" name="save" id="save" value="保存">
                <input type="button" id="back" name="back" value="返回" onclick="history.back();">
            </div>
        </form>
    </div>
</div>

<%@ include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/vipmodify.js"></script>
