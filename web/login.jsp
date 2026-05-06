<!DOCTYPE html>
<html>
<head lang="en">
    <meta charset="UTF-8">
    <title>系统登录 - 超市订单管理系统</title>
    <link type="text/css" rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
    <style>
        /* 模态框样式 */
        .modal {
            display: none; /* 默认隐藏 */
            position: fixed;
            z-index: 1000;
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            overflow: auto;
            background-color: rgba(0,0,0,0.4);
        }

        .modal-content {
            background-color: #fefefe;
            margin: 15% auto;
            padding: 20px;
            border: 1px solid #888;
            width: 80%;
            max-width: 300px;
            text-align: center;
        }

        .close {
            color: #aaa;
            float: right;
            font-size: 28px;
            font-weight: bold;
        }

        .close:hover,
        .close:focus {
            color: black;
            text-decoration: none;
            cursor: pointer;
        }
    </style>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script type="text/javascript">
        $(document).ready(function() {
            $('#actionForm').submit(function(event) {
                event.preventDefault(); // 阻止表单提交

                // 获取用户输入的用户名、密码和验证码
                var userCode = $('#userCode').val();
                var userPassword = $('#userPassword').val();
                var captcha = $('#captcha').val();

                $.ajax({
                    type: 'POST',
                    url: '${pageContext.request.contextPath}/login.do',
                    data: {
                        userCode: userCode,
                        userPassword: userPassword,
                        captcha: captcha
                    },
                    success: function(response) {
                        if (response.success) {
                            window.location.href = '${pageContext.request.contextPath}/jsp/frame.jsp';
                        } else {
                            showModal(response.errorMsg);
                        }
                    },
                    error: function() {
                        showModal('请求失败，请重试。');
                    }
                });
            });
        });

        function showModal(message) {
            document.getElementById('modalMessage').innerText = message;
            document.getElementById('errorModal').style.display = 'block';
        }

        function closeModal() {
            document.getElementById('errorModal').style.display = 'none';
        }

        // 关闭模态框的点击事件
        window.onclick = function(event) {
            if (event.target == document.getElementById('errorModal')) {
                closeModal();
            }
        }

        // 刷新验证码的函数
        function refreshCaptcha() {
            var captchaImage = document.getElementById('captchaImage');
            captchaImage.src = '${pageContext.request.contextPath}/codeAction.do?id=' + new Date().getTime();
        }
    </script>
</head>
<body class="login_bg">
<section class="loginBox">
    <header class="loginHeader">
        <h1>超市订单管理系统</h1>
    </header>
    <section class="loginCont">
        <form class="loginForm" id="actionForm">
            <div class="inputbox">
                <label>用户名：</label>
                <input type="text" class="input-text" id="userCode" name="userCode" placeholder="请输入用户名" required/>
            </div>
            <div class="inputbox">
                <label>密码：</label>
                <input type="password" id="userPassword" name="userPassword" placeholder="请输入密码" required/>
            </div>
            <div class="inputbox" style="display: flex; align-items: center;">
                <img id="captchaImage" src="${pageContext.request.contextPath}/codeAction.do" onclick="refreshCaptcha()" alt="验证码" style="cursor: pointer; border: 1px solid #ccc; padding: 5px; margin-right: 10px;"/>
                <input type="text" class="input-text" id="captcha" name="captcha" placeholder="请输入验证码" required style="width: 66%;"/>
            </div>
            <div class="subBtn" style="margin-top: 15px;">
                <input type="submit" value="登录"/>
                <input type="reset" value="重置"/>
            </div>
        </form>
    </section>
</section>

<!-- 模态框 -->
<div id="errorModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeModal()">&times;</span>
        <p id="modalMessage">错误信息</p>
    </div>
</div>
</body>
</html>
