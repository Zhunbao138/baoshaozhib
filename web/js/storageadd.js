var productCode = null;
var productName = null;
var productNumber = null;
var productUnit = null;
var productTotalMoney = null;
var addBtn = null;
var backBtn = null;

function priceReg(value){
    value = value.replace(/[^\d.]/g,"");  //清除“数字”和“.”以外的字符
    value = value.replace(/^\./g,"");  //验证第一个字符是数字而不是.
    value = value.replace(/\.{2,}/g,"."); //只保留第一个. 清除多余的.
    value = value.replace(".","$#$").replace(/\./g,"").replace("$#$",".");//去掉特殊符号￥
    if(value.indexOf(".")>0){
        value = value.substring(0,value.indexOf(".")+3);
    }
    return value;
}

function validateTip(element, options, message, isValid){
    element.html(message);
    if(isValid){
        element.css("color", options.color);
    }else{
        element.css("color", "red");
    }
}

$(function(){
    productCode = $("#id");
    productName = $("#productname");
    productNumber = $("#number");
    productUnit = $("#unit");
    productTotalMoney = $("#totalmoney");
    addBtn = $("#add");
    backBtn = $("#back");

    //初始化的时候，要把所有的提示信息变为：* 以提示必填项，更灵活，不要写在页面上
    productCode.next().html("*");
    productName.next().html("*");
    productNumber.next().html("*");
    productUnit.next().html("*");
    productTotalMoney.next().html("*");

    // 验证商品编码
    productCode.on("focus",function(){
        validateTip($(this).next(),{"color":"#666666"},"* 请输入商品编码",false);
    }).on("blur",function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(),{"color":"green"},"√",true);
        }else{
            validateTip($(this).next(),{"color":"red"},"× 商品编码不能为空，请重新输入",false);
        }
    });

    // 验证商品名称
    productName.on("focus",function(){
        validateTip($(this).next(),{"color":"#666666"},"* 请输入商品名称",false);
    }).on("blur",function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(),{"color":"green"},"√",true);
        }else{
            validateTip($(this).next(),{"color":"red"},"× 商品名称不能为空，请重新输入",false);
        }
    });

    // 验证商品数量
    productNumber.on("focus",function(){
        validateTip($(this).next(),{"color":"#666666"},"* 请输入大于0的正自然数，小数点后保留2位",false);
    }).on("keyup",function(){
        this.value = priceReg(this.value);
    }).on("blur",function(){
        this.value = priceReg(this.value);
        if($(this).val() != null && $(this).val() != "" && !isNaN($(this).val())){
            validateTip($(this).next(),{"color":"green"},"√",true);
        }else{
            validateTip($(this).next(),{"color":"red"},"× 商品数量必须为正数",false);
        }
    });

    // 验证商品单位
    productUnit.on("focus",function(){
        validateTip($(this).next(),{"color":"#666666"},"* 请输入商品单位",false);
    }).on("blur",function(){
        if($(this).val() != null && $(this).val() != ""){
            validateTip($(this).next(),{"color":"green"},"√",true);
        }else{
            validateTip($(this).next(),{"color":"red"},"× 单位不能为空，请重新输入",false);
        }
    });

    // 验证总金额
    productTotalMoney.on("focus",function(){
        validateTip($(this).next(),{"color":"#666666"},"* 请输入大于0的正自然数，小数点后保留2位",false);
    }).on("keyup",function(){
        this.value = priceReg(this.value);
    }).on("blur",function(){
        this.value = priceReg(this.value);
        if($(this).val() != null && $(this).val() != "" && !isNaN($(this).val())){
            validateTip($(this).next(),{"color":"green"},"√",true);
        }else{
            validateTip($(this).next(),{"color":"red"},"× 总金额必须为正数",false);
        }
    });

    // 添加按钮点击事件
    addBtn.on("click", function() {
        var isValid = true;
        if (!productCode.val().trim()) {
            validateTip($(productCode).next(), {"color":"red"}, "商品编码不能为空", false);
            isValid = false;
        }
        if (!productName.val().trim()) {
            validateTip($(productName).next(), {"color":"red"}, "商品名称不能为空", false);
            isValid = false;
        }
        if (!productNumber.val().trim() || isNaN(productNumber.val())) {
            validateTip($(productNumber).next(), {"color":"red"}, "商品数量必须为正数", false);
            isValid = false;
        }
        if (!productUnit.val().trim()) {
            validateTip($(productUnit).next(), {"color":"red"}, "商品单位不能为空", false);
            isValid = false;
        }
        if (!productTotalMoney.val().trim() || isNaN(productTotalMoney.val())) {
            validateTip($(productTotalMoney).next(), {"color":"red"}, "总金额必须为正数", false);
            isValid = false;
        }

        if (isValid) {
            if (confirm("是否确认提交数据")) {
                $("#storageForm").submit();
            }
        }
    });

    // 返回按钮点击事件
    backBtn.on("click",function(){
        history.back(-1);
    });
});