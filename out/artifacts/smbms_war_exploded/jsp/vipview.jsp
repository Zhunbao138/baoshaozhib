<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/jsp/common/head.jsp" %>

<div class="right">
    <div class="location">
        <strong>你现在所在的位置是:</strong>
        <span>会员管理页面 >> 信息查看</span>
    </div>
    <div class="providerView">
        <p><strong>会员编号：</strong><span>${vip.id}</span></p>
        <p><strong>会员姓名：</strong><span>${vip.name}</span></p>
        <p><strong>手机号：</strong><span>${vip.phone}</span></p>
        <p><strong>余额：</strong><span>${vip.balance}</span></p>
        <p><strong>积分：</strong><span>${vip.points}</span></p>
        <p><strong>生日：</strong><span>${vip.birthday}</span></p>
        <div class="providerAddBtn">
            <input type="button" id="back" name="back" value="返回" onclick="location.href='jsp/vip.do?method=query';">
        </div>
    </div>
</div>

<%@ include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/vipview.js"></script>
