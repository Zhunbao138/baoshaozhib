var backBtn = null;

$(function() {
    // 绑定DOM加载完成后的事件
    backBtn = $("#back");
    backBtn.on("click", function() {
        // 获取referer变量，检查其是否有效
        var referer = window.location.referer;
        if (referer != undefined &&
            null != referer &&
            "" != referer &&
            "null" != referer &&
            referer.length > 4) {
            // 如果referer有效，则跳转到referer指定的页面
            window.location.href = referer;
        } else {
            // 如果referer无效，则执行浏览器的后退操作
            history.back(-1);
        }
    });
});