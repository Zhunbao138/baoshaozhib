<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/jsp/common/head.jsp"%>

<div class="right">
  <div class="location">
    <strong>你现在所在的位置是:</strong>
    <span>会员管理页面</span>
  </div>
  <div class="search">
    <form method="get" action="${pageContext.request.contextPath}/jsp/vip.do">
      <input name="method" value="query" class="input-text" type="hidden">
      <span>会员姓名：</span>
      <input name="name" type="text" value="${queryName}">
      <input value="查 询" type="submit" id="searchbutton">
      <a href="${pageContext.request.contextPath}/jsp/vipadd.jsp">添加会员</a>
    </form>
  </div>
  <!-- 会员表格 样式 -->
  <table class="providerTable" cellpadding="0" cellspacing="0">
    <tr class="firstTr">
      <th width="10%">会员编号</th>
      <th width="20%">会员姓名</th>
      <th width="15%">手机号</th>
      <th width="10%">余额</th>
      <th width="10%">积分</th>
      <th width="10%">生日</th>
      <th width="25%">操作</th>
    </tr>
    <c:forEach var="vip" items="${vipList}" varStatus="status">
      <tr>
        <td><span>${vip.id}</span></td>
        <td><span>${vip.name}</span></td>
        <td><span>${vip.phone}</span></td>
        <td><span>${vip.balance}</span></td>
        <td><span>${vip.points}</span></td>
        <td><span><fmt:formatDate value="${vip.birthday}" pattern="yyyy-MM-dd"/></span></td>
        <td>
          <span><a class="viewVip" href="javascript:;" vipid=${vip.id}><img src="${pageContext.request.contextPath}/images/read.png" alt="查看" title="查看"/></a></span>
          <span><a class="modifyVip" href="javascript:;" vipid=${vip.id}><img src="${pageContext.request.contextPath}/images/xiugai.png" alt="修改" title="修改"/></a></span>
          <span><a class="deleteVip" href="javascript:;" vipid=${vip.id} vipname="${vip.name}"><img src="${pageContext.request.contextPath}/images/schu.png" alt="删除" title="删除"/></a></span>
        </td>
      </tr>
    </c:forEach>
  </table>
</div>

<!-- 点击删除按钮后弹出的确认框 -->
<div class="zhezhao"></div>
<div class="remove" id="removeVip">
  <div class="removerChid">
    <h2>提示</h2>
    <div class="removeMain">
      <p>你确定要删除该会员吗？</p>
      <a href="#" id="yes">确定</a>
      <a href="#" id="no">取消</a>
    </div>
  </div>
</div>

<%@ include file="/jsp/common/foot.jsp" %>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/viplist.js"></script>