package cn.smbms.servlet.user;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class VerifyCaptchaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userInputCaptcha = request.getParameter("captcha"); // 获取用户输入的验证码
        String sessionCaptcha = (String) request.getSession().getAttribute("captcha"); // 获取存储的验证码

        if (userInputCaptcha != null && userInputCaptcha.equals(sessionCaptcha)) {
            // 验证成功
            response.getWriter().write("验证码验证成功！");
        } else {
            // 验证失败
            response.getWriter().write("验证码验证失败，请重试。");
        }
    }
}
