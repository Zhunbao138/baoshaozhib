package cn.smbms.servlet.vip;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.smbms.pojo.Vip;
import cn.smbms.service.vip.VipService;
import cn.smbms.service.vip.VipServiceImpl;
import com.alibaba.fastjson.JSONArray;

public class VipServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getParameter("method");
        if (method != null && method.equals("query")) {
            this.query(req, resp);
        } else if (method != null && method.equals("add")) {
            this.add(req, resp);
        } else if (method != null && method.equals("view")) {
            this.getVipById(req, resp, "vipview.jsp");
        } else if (method != null && method.equals("modify")) {
            this.getVipById(req, resp, "vipmodify.jsp");
        } else if (method != null && method.equals("modifysave")) {
            this.modify(req, resp);
        } else if (method != null && method.equals("delvip")) {
            this.delVip(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    public void destroy() {
        super.destroy();
    }

    private void query(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String queryName = request.getParameter("name"); // 获取查询参数
        List<Vip> vipList = new ArrayList<>();
        VipService vipService = new VipServiceImpl();
        vipList = vipService.getVipList(queryName); // 执行查询
        request.setAttribute("queryName", queryName); // 将查询条件设置为请求属性
        request.setAttribute("vipList", vipList); // 将查询结果设置为请求属性
        request.getRequestDispatcher("viplist.jsp").forward(request, response); // 转发到结果页面
    }

    private void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String balance = request.getParameter("balance");
        String points = request.getParameter("points");
        String birthdayStr = request.getParameter("birthday");

        // 将 birthdayStr 转换为 Date 类型
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date birthday = null;
        try {
            birthday = sdf.parse(birthdayStr);
        } catch (Exception e) {
            // 处理日期转换异常
            e.printStackTrace();
            request.setAttribute("errorMessage", "生日格式不正确，正确格式为：yyyy-MM-dd");
            request.getRequestDispatcher("vipadd.jsp").forward(request, response);
            return;
        }

        Vip vip = new Vip();
        vip.setId(Integer.parseInt(idStr));
        vip.setName(name);
        vip.setPhone(phone);
        vip.setBalance(new BigDecimal(balance).setScale(2, BigDecimal.ROUND_DOWN));
        vip.setPoints(Integer.parseInt(points));
        vip.setBirthday(birthday); // 传递转换后的 Date 对象
        boolean flag = false;
        VipService vipService = new VipServiceImpl();
        flag = vipService.add(vip);
        if (flag) {
            response.sendRedirect(request.getContextPath() + "/jsp/vip.do?method=query");
        } else {
            request.getRequestDispatcher("vipadd.jsp").forward(request, response);
        }
    }

    private void getVipById(HttpServletRequest request, HttpServletResponse response, String url)
            throws ServletException, IOException {
        String id = request.getParameter("vipid");
        if (!id.isEmpty()) {
            VipService vipService = new VipServiceImpl();
            Vip vip = vipService.getVipById(id);
            request.setAttribute("vip", vip);
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

    private void modify(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String balanceStr = request.getParameter("balance");
        String pointsStr = request.getParameter("points");
        String birthdayStr = request.getParameter("birthday");

        // 检查参数是否为空
        if (idStr == null || idStr.trim().isEmpty() ||
                name == null || name.trim().isEmpty() ||
                phone == null || phone.trim().isEmpty() ||
                balanceStr == null || balanceStr.trim().isEmpty() ||
                pointsStr == null || pointsStr.trim().isEmpty() ||
                birthdayStr == null || birthdayStr.trim().isEmpty()) {
            request.setAttribute("errorMessage", "所有字段都是必填项，请确保填写完整。");
            request.getRequestDispatcher("vipmodify.jsp").forward(request, response);
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            BigDecimal balance = new BigDecimal(balanceStr).setScale(2, BigDecimal.ROUND_DOWN);
            int points = Integer.parseInt(pointsStr);

            // 将 birthdayStr 转换为 Date 类型
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date birthday = sdf.parse(birthdayStr);

            Vip vip = new Vip();
            vip.setId(id);
            vip.setName(name);
            vip.setPhone(phone);
            vip.setBalance(balance);
            vip.setPoints(points);
            vip.setBirthday(birthday);

            boolean flag = false;
            VipService vipService = new VipServiceImpl();
            flag = vipService.modify(vip);
            if (flag) {
                response.sendRedirect(request.getContextPath() + "/jsp/vip.do?method=query");
            } else {
                request.setAttribute("errorMessage", "修改失败，请重试。");
                request.getRequestDispatcher("vipmodify.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "请确保编号、余额和积分为有效的数字。");
            request.getRequestDispatcher("vipmodify.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "生日格式不正确，正确格式为：yyyy-MM-dd");
            request.getRequestDispatcher("vipmodify.jsp").forward(request, response);
        }
    }

    private void delVip(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("vipid");
        HashMap<String, String> resultMap = new HashMap<>();
        if (!id.isEmpty()) {
            VipService vipService = new VipServiceImpl();
            boolean flag = vipService.deleteVipById(id);
            if (flag) {
                resultMap.put("delResult", "true");
            } else {
                resultMap.put("delResult", "false");
            }
        } else {
            resultMap.put("delResult", "notexist");
        }
        response.setContentType("application/json");
        PrintWriter outPrintWriter = response.getWriter();
        outPrintWriter.write(JSONArray.toJSONString(resultMap));
        outPrintWriter.flush();
        outPrintWriter.close();
    }
}
