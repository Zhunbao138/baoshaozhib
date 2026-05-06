var storageObj;

// 库存管理页面上点击删除按钮弹出删除框(storagelist.jsp)
function deleteStorage(obj){
    $.ajax({
        type: "GET",
        url: path + "/jsp/storage.do",
        data: { method: "delstorage", storageid: obj.attr("storageid") },
        dataType: "json",
        success: function(data){
            if(data.delResult == "true"){ //删除成功：移除删除行
                cancelBtn();
                obj.parents("tr").remove();
            }else if(data.delResult == "false"){ //删除失败
                changeDLGContent("对不起，删除库存【" + obj.attr("storagecc") + "】失败");
            }else if(data.delResult == "notexist"){
                changeDLGContent("对不起，库存【" + obj.attr("storagecc") + "】不存在");
            }
        },
        error: function(data){
            alert("对不起，删除失败");
        }
    });
}

function openYesOrNoDLG(){
    $('.zhezhao').css('display', 'block');
    $('#removeStorage').fadeIn();
}

function cancelBtn(){
    $('.zhezhao').css('display', 'none');
    $('#removeStorage').fadeOut();
}

function changeDLGContent(contentStr){
    var p = $(".removeMain").find("p");
    p.html(contentStr);
}

$(function(){
    $(".viewStorage").on("click", function(){
        var obj = $(this);
        window.location.href = path + "/jsp/storage.do?method=view&storageid=" + obj.attr("storageid");
    });

    $(".modifyStorage").on("click", function(){
        var obj = $(this);
        window.location.href = path + "/jsp/storage.do?method=modify&storageid=" + obj.attr("storageid");
    });

    $('#no').click(function () {
        cancelBtn();
    });

    $('#yes').click(function () {
        deleteStorage(storageObj);
    });

    $(".deleteStorage").on("click", function(){
        storageObj = $(this);
        changeDLGContent("你确定要删除库存【" + storageObj.attr("storagecc") + "】吗？");
        openYesOrNoDLG();
    });
});