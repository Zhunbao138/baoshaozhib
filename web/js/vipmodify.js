var vipID = null;
var vipName = null;
var vipPhone = null;
var vipBalance = null;
var vipPoints = null;
var vipBirthday = null;
var saveBtn = null;
var backBtn = null;

function validateTip(element, options, message, isValid){
    element.html(message);
    if(isValid){
        element.css("color", options.color);
    }else{
        element.css("color", "red");
    }
}

$(function(){
    vipID = $("#id");
    vipName = $("#vipname");
    vipPhone = $("#phone");
    vipBalance = $("#balance");
    vipPoints = $("#points");
    vipBirthday = $("#birthday");
    saveBtn = $("#save");
    backBtn = $("#back");

    // 初始化时，把所有的提示信息设置为“*”以提示必填项
    vipID.next().html("*");
    vipName.next().html("*");
    vipPhone.next().html("*");
    vipBalance.next().html("*");
    vipPoints.next().html("*");
    vipBirthday.next().html("*");

    // 验证会员ID
    vipID.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员ID", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员ID不能为空，请重新输入", false);
        }
    });

    // 验证会员名称
    vipName.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员名称", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员名称不能为空，请重新输入", false);
        }
    });

    // 验证会员电话
    vipPhone.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员电话", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员电话不能为空，请重新输入", false);
        }
    });

    // 验证会员余额
    vipBalance.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员余额", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != "" && !isNaN($(this).val())){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员余额必须为有效数字", false);
        }
    });

    // 验证会员积分
    vipPoints.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员积分", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != "" && !isNaN($(this).val())){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员积分必须为有效数字", false);
        }
    });

    // 验证会员生日
    vipBirthday.on("focus", function(){
        validateTip($(this).next(), {"color": "#666666"}, "* 请输入会员生日", false);
    }).on("blur", function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(), {"color": "green"}, "√", true);
        }else{
            validateTip($(this).next(), {"color": "red"}, "× 会员生日不能为空，请重新输入", false);
        }
    });

    // 点击保存按钮
    saveBtn.on("click", function() {
        var isValid = true;

        if (!vipID.val().trim()) {
            validateTip($(vipID).next(), {"color": "red"}, "会员ID不能为空", false);
            isValid = false;
        }
        if (!vipName.val().trim()) {
            validateTip($(vipName).next(), {"color": "red"}, "会员名称不能为空", false);
            isValid = false;
        }
        if (!vipPhone.val().trim()) {
            validateTip($(vipPhone).next(), {"color": "red"}, "会员电话不能为空", false);
            isValid = false;
        }
        if (!vipBalance.val().trim() || isNaN(vipBalance.val())) {
            validateTip($(vipBalance).next(), {"color": "red"}, "会员余额必须为有效数字", false);
            isValid = false;
        }
        if (!vipPoints.val().trim() || isNaN(vipPoints.val())) {
            validateTip($(vipPoints).next(), {"color": "red"}, "会员积分必须为有效数字", false);
            isValid = false;
        }
        if (!vipBirthday.val().trim()) {
            validateTip($(vipBirthday).next(), {"color": "red"}, "会员生日不能为空", false);
            isValid = false;
        }

        if (isValid) {
            if (confirm("是否确认提交数据")) {
                $("#vipForm").submit();
            }
        }
    });

    // 点击返回按钮
    backBtn.on("click", function(){
        if(referer != undefined
            && null != referer
            && "" != referer
            && "null" != referer
            && referer.length > 4){
            window.location.href = referer;
        }else {
            history.back(-1);
        }
    });
});
