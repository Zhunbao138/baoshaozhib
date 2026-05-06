package cn.smbms.servlet.storage;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import cn.smbms.pojo.Storage;
import cn.smbms.service.storage.StorageService;
import cn.smbms.service.storage.StorageServiceImpl;
import com.alibaba.fastjson.JSONArray;

public class StorageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getParameter("method");
        if (method != null && method.equals("query")) {
            this.query(req, resp);
        } else if (method != null && method.equals("add")) {
            this.add(req, resp);
        } else if (method != null && method.equals("view")) {
            this.getStorageById(req, resp, "storageview.jsp");
        } else if (method != null && method.equals("modify")) {
            this.getStorageById(req, resp, "storagemodify.jsp");
        } else if (method != null && method.equals("modifysave")) {
            this.modify(req, resp);
        } else if (method != null && method.equals("delstorage")) {
            this.delStorage(req, resp);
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
        String queryProductName = request.getParameter("productname"); // 获取查询参数
        List<Storage> storageList = new ArrayList<Storage>();
        StorageService storageService = new StorageServiceImpl();
        storageList = storageService.getStorageList(queryProductName); // 执行查询
        request.setAttribute("queryProductName", queryProductName); // 将查询条件设置为请求属性
        request.setAttribute("storageList", storageList); // 将查询结果设置为请求属性
        request.getRequestDispatcher("storagelist.jsp").forward(request, response); // 转发到结果页面
    }

    private void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String productname = request.getParameter("productname");
        String number = request.getParameter("number");
        String unit = request.getParameter("unit");
        String totalmoney = request.getParameter("totalmoney");

        Storage storage = new Storage();
        storage.setId(Integer.parseInt(idStr));
        storage.setProductname(productname);
        storage.setNumber(Integer.parseInt(number));
        storage.setUnit(unit);
        storage.setTotalmoney(new BigDecimal(totalmoney).setScale(2, BigDecimal.ROUND_DOWN));
        storage.setCreateTime(new Date());
        boolean flag = false;
        StorageService storageService = new StorageServiceImpl();
        flag = storageService.add(storage);
        System.out.println("add flag -- > " + flag);
        if (flag) {
            response.sendRedirect(request.getContextPath() + "/jsp/storage.do?method=query");
        } else {
            request.getRequestDispatcher("storageadd.jsp").forward(request, response);
        }
    }

    private void getStorageById(HttpServletRequest request, HttpServletResponse response, String url)
            throws ServletException, IOException {
        String id = request.getParameter("storageid");
        if (!id.isEmpty()) {
            StorageService storageService = new StorageServiceImpl();
            Storage storage = storageService.getStorageById(id);
            request.setAttribute("storage", storage);
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

    private void modify(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String productname = request.getParameter("productname");
        String numberStr = request.getParameter("number");
        String unit = request.getParameter("unit");
        String totalmoney = request.getParameter("totalmoney");

        // 检查参数是否为空
        if (idStr == null || idStr.trim().isEmpty() ||
                productname == null || productname.trim().isEmpty() ||
                numberStr == null || numberStr.trim().isEmpty() ||
                unit == null || unit.trim().isEmpty() ||
                totalmoney == null || totalmoney.trim().isEmpty()) {
            // 如果任何参数为空，设置错误消息并转发到错误页面或回到表单页面
            request.setAttribute("errorMessage", "所有字段都是必填项，请确保填写完整。");
            request.getRequestDispatcher("storagemodify.jsp").forward(request, response);
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            int number = Integer.parseInt(numberStr);
            BigDecimal totalmoneyDecimal = new BigDecimal(totalmoney).setScale(2, BigDecimal.ROUND_DOWN);

            // 获取当前时间
            Date currentTime = new Date();

            Storage storage = new Storage();
            storage.setId(id);
            storage.setProductname(productname);
            storage.setNumber(number);
            storage.setUnit(unit);
            storage.setTotalmoney(totalmoneyDecimal);
            // 设置当前时间为 createTime
            storage.setCreateTime(currentTime);
            boolean flag = false;
            StorageService storageService = new StorageServiceImpl();
            flag = storageService.modify(storage);
            if (flag) {
                response.sendRedirect(request.getContextPath() + "/jsp/storage.do?method=query");
            } else {
                request.setAttribute("errorMessage", "修改失败，请重试。");
                request.getRequestDispatcher("storagemodify.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            // 如果转换失败，设置错误消息并转发到错误页面或回到表单页面
            request.setAttribute("errorMessage", "请确保编号和数量为有效的整数。");
            request.getRequestDispatcher("storagemodify.jsp").forward(request, response);
        }
    }

    private void delStorage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("storageid");
        HashMap<String, String> resultMap = new HashMap<String, String>();
        if (!id.isEmpty()) {
            StorageService storageService = new StorageServiceImpl();
            boolean flag = storageService.deleteStorageById(id);
            if (flag) { //删除成功
                resultMap.put("delResult", "true");
            } else { //删除失败
                resultMap.put("delResult", "false");
            }
        } else {
            resultMap.put("delResult", "notexist");
        }
        //把resultMap转换成json对象输出
        response.setContentType("application/json");
        PrintWriter outPrintWriter = response.getWriter();
        outPrintWriter.write(JSONArray.toJSONString(resultMap));
        outPrintWriter.flush();
        outPrintWriter.close();
    }
}