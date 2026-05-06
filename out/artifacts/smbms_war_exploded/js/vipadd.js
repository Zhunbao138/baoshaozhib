var vipId = null;
var vipName = null;
var vipPhone = null;
var vipBalance = null;
var vipPoints = null;
var vipBirthday = null;
var addBtn = null;
var backBtn = null;

function priceReg(value) {
    value = value.replace(/[^\d.]/g, "");  //清除“数字”和“.”以外的字符
    value = value.replace(/^\./g, "");  //验证第一个字符是数字而不是.
    value = value.replace(/\.{2,}/g, "."); //只保留第一个. 清除多余的.
    value = value.replace(".", "$#$").replace(/\./g, "").replace("$#$", "."); //去掉特殊符号￥
    if (value.indexOf(".") > 0) {
        value = value.substring(0, value.indexOf(".") + 3);
    }
    return value;
}

function validateTip(element, options, message, isValid) {
    element.html(message);
    if (isValid) {
        element.css("color", options.color);
    } else {
        element.css("color", "red");
    }
}

$(function () {
    vipId = $("#id");
    vipName = $("#name");
    vipPhone = $("#phone");
    vipBalance = $("#balance");
    vipPoints = $("#points");
    vipBirthday = $("#birthday");
    addBtn = $("#add");
    backBtn = $("#back");

    //初始化的时候，要把所有的提示信息变为：* 以提示必填项，更灵活，不要写在页面上
    vipId.next().html("*");
    vipName.next().html("*");
    vipPhone.next().html("*");
    vipBalance.next().html("*");
    vipPoints.next().html("*");
    vipBirthday.next().html("*");
    // 验证会员编号
    vipId.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请输入会员编号", false);
    }).on("blur", function () {
        if ($(this).val() != null && $(this).val() != "") {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 会员编号不能为空，请重新输入", false);
        }
    });

    // 验证会员姓名
    vipName.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请输入会员姓名", false);
    }).on("blur", function () {
        if ($(this).val() != null && $(this).val() != "") {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 会员姓名不能为空，请重新输入", false);
        }
    });

    // 验证会员手机号
    vipPhone.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请输入手机号", false);
    }).on("blur", function () {
        if ($(this).val() != null && $(this).val() != "" && /^[1][3-9][0-9]{9}$/.test($(this).val())) {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 手机号格式不正确，请重新输入", false);
        }
    });

    // 验证余额
    vipBalance.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请输入会员余额", false);
    }).on("keyup", function () {
        this.value = priceReg(this.value);
    }).on("blur", function () {
        this.value = priceReg(this.value);
        if ($(this).val() != null && $(this).val() != "" && !isNaN($(this).val()) && parseFloat($(this).val()) >= 0) {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 余额必须为正数", false);
        }
    });

    // 验证积分
    vipPoints.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请输入会员积分", false);
    }).on("blur", function () {
        if ($(this).val() != null && $(this).val() != "" && !isNaN($(this).val()) && parseInt($(this).val()) >= 0) {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 积分必须为正整数", false);
        }
    });

    // 验证生日
    vipBirthday.on("focus", function () {
        validateTip($(this).next(), { "color": "#666666" }, "* 请选择会员生日", false);
    }).on("blur", function () {
        if ($(this).val() != null && $(this).val() != "") {
            validateTip($(this).next(), { "color": "green" }, "√", true);
        } else {
            validateTip($(this).next(), { "color": "red" }, "× 生日不能为空，请重新选择", false);
        }
    });

    // 添加按钮点击事件
    addBtn.on("click", function () {
        var isValid = true;
        if (!vipId.val().trim()) {
            validateTip($(vipId).next(), { "color": "red" }, "会员编号不能为空", false);
            isValid = false;
        }
        if (!vipName.val().trim()) {
            validateTip($(vipName).next(), { "color": "red" }, "会员姓名不能为空", false);
            isValid = false;
        }
        if (!vipPhone.val().trim() || !/^[1][3-9][0-9]{9}$/.test(vipPhone.val())) {
            validateTip($(vipPhone).next(), { "color": "red" }, "手机号格式不正确", false);
            isValid = false;
        }
        if (!vipBalance.val().trim() || isNaN(vipBalance.val()) || parseFloat(vipBalance.val()) < 0) {
            validateTip($(vipBalance).next(), { "color": "red" }, "余额必须为正数", false);
            isValid = false;
        }
        if (!vipPoints.val().trim() || isNaN(vipPoints.val()) || parseInt(vipPoints.val()) < 0) {
            validateTip($(vipPoints).next(), { "color": "red" }, "积分必须为正整数", false);
            isValid = false;
        }
        if (!vipBirthday.val().trim()) {
            validateTip($(vipBirthday).next(), { "color": "red" }, "生日不能为空", false);
            isValid = false;
        }

        if (isValid) {
            if (confirm("是否确认提交数据")) {
                $("#vipForm").submit();
            }
        }
    });

    // 返回按钮点击事件
    backBtn.on("click", function () {
        history.back(-1);
    });
});
