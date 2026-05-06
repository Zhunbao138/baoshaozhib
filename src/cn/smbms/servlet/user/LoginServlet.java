package cn.smbms.servlet.user;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import cn.smbms.pojo.User;
import cn.smbms.service.user.UserService;
import cn.smbms.service.user.UserServiceImpl;
import cn.smbms.tools.Constants;
import cn.smbms.tools.Utils;
import com.google.gson.Gson;

public class LoginServlet extends HttpServlet {

	public LoginServlet() {
		super();
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// 设置请求和响应的字符编码
		request.setCharacterEncoding("UTF-8");
		response.setContentType("application/json;charset=UTF-8");

		// 获取用户输入的用户名、密码和验证码
		String userCode = request.getParameter("userCode");
		String password = request.getParameter("userPassword");
		String userPassword = Utils.toMD5(password);
		String userInputCaptcha = request.getParameter("captcha");


		// 获取存储在 session 中的验证码
		HttpSession session = request.getSession();
		String sessionCaptcha = (String) session.getAttribute("captcha");

		// 验证验证码（忽略大小写）
		if (userInputCaptcha == null || !userInputCaptcha.equalsIgnoreCase(sessionCaptcha)) {
			Gson gson = new Gson();
			String json = gson.toJson(new Response(false, "验证码验证失败，请重试。"));
			response.getWriter().write(json);
			return; // 结束处理
		}

		// 创建 UserService 实例以处理用户登录
		UserService userService = new UserServiceImpl();
		User user = userService.login(userCode, userPassword);

		// 登录处理
		if (user != null) {
			// 登录成功，存储用户信息到 session
			session.setAttribute(Constants.USER_SESSION, user);
			Gson gson = new Gson();
			String json = gson.toJson(new Response(true, null));
			response.getWriter().write(json);
		} else {
			// 登录失败，设置错误信息并返回登录页面
			Gson gson = new Gson();
			String json = gson.toJson(new Response(false, "用户名或密码错误！"));
			response.getWriter().write(json);
		}
	}

	public void init() throws ServletException {
		// 可在此处执行初始化操作
	}

	// 创建一个简单的响应类
	private static class Response {
		boolean success;
		String errorMsg;

		Response(boolean success, String errorMsg) {
			this.success = success;
			this.errorMsg = errorMsg;
		}
	}
}
