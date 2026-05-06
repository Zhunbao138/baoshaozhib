var vipObj;

// 会员管理页面上点击删除按钮弹出删除框(viplist.jsp)
function deleteVip(obj) {
    $.ajax({
        type: "GET",
        url: path + "/jsp/vip.do",
        data: { method: "delvip", vipid: obj.attr("vipid") },
        dataType: "json",
        success: function (data) {
            if (data.delResult == "true") { // 删除成功：移除删除行
                cancelBtn();
                obj.parents("tr").remove();
            } else if (data.delResult == "false") { // 删除失败
                changeDLGContent("对不起，删除会员【" + obj.attr("vipname") + "】失败");
            } else if (data.delResult == "notexist") {
                changeDLGContent("对不起，会员【" + obj.attr("vipname") + "】不存在");
            }
        },
        error: function (data) {
            alert("对不起，删除失败");
        }
    });
}

function openYesOrNoDLG() {
    $('.zhezhao').css('display', 'block');
    $('#removeVip').fadeIn();
}

function cancelBtn() {
    $('.zhezhao').css('display', 'none');
    $('#removeVip').fadeOut();
}

function changeDLGContent(contentStr) {
    var p = $(".removeMain").find("p");
    p.html(contentStr);
}

$(function () {
    // 查看会员详情
    $(".viewVip").on("click", function () {
        var obj = $(this);
        window.location.href = path + "/jsp/vip.do?method=view&vipid=" + obj.attr("vipid");
    });

    // 修改会员信息
    $(".modifyVip").on("click", function () {
        var obj = $(this);
        window.location.href = path + "/jsp/vip.do?method=modify&vipid=" + obj.attr("vipid");
    });

    // 取消按钮
    $('#no').click(function () {
        cancelBtn();
    });

    // 确认删除按钮
    $('#yes').click(function () {
        deleteVip(vipObj);
    });

    // 删除会员
    $(".deleteVip").on("click", function () {
        vipObj = $(this);
        changeDLGContent("你确定要删除会员【" + vipObj.attr("vipname") + "】吗？");
        openYesOrNoDLG();
    });
});