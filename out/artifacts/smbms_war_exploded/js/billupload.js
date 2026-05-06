$(function(){
  // 获取DOM元素
  var fileInput = $("#file");
  var form = $("#billUploadForm");

  // 表单提交
  form.on("submit", function(e){
    e.preventDefault(); // 防止表单默认提交

    var file = fileInput[0].files[0]; // 获取文件
    if (!file) {
      alert("请选择一个文件！");
      return;
    }

    var formData = new FormData();
    formData.append("file", file); // 添加文件到 FormData 对象

    // 使用 AJAX 上传文件
    $.ajax({
      url: "/jsp/billupload.do",
      type: "POST",
      data: formData,
      processData: false, // 禁止 jQuery 自动处理数据
      contentType: false, // 不设置 Content-Type
      success: function(response) {
        alert("文件上传成功！");
      },
      error: function() {
        alert("文件上传失败，请稍后重试！");
      }
    });
  });
});
