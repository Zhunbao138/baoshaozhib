package cn.smbms.servlet.bill;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
@WebServlet("/jsp/billupload.do")
public class BillUploadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private String dbUrl;
    private String dbUser;
    private String dbPassword;

    // 在Servlet初始化时加载配置文件
    @Override
    public void init() throws ServletException {
        // 加载数据库配置文件
        try (InputStream input = getServletContext().getResourceAsStream("/WEB-INF/classes/database.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new ServletException("Sorry, unable to find db.properties");
            }
            prop.load(input);
            dbUrl = prop.getProperty("url");
            dbUser = prop.getProperty("user");
            dbPassword = prop.getProperty("password");
        } catch (IOException ex) {
            throw new ServletException("Failed to load database properties", ex);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 获取上传的文件
        Part filePart = request.getPart("file"); // 获取名为 "file" 的文件
        InputStream fileContent = filePart.getInputStream();

        // 假设文件是 CSV 格式，解析 CSV 文件
        BufferedReader reader = new BufferedReader(new InputStreamReader(fileContent));
        String line;
        List<Bill> bills = new ArrayList<>();

        while ((line = reader.readLine()) != null) {
            // 假设CSV字段顺序与数据库字段顺序一致
            String[] fields = line.split(",");

            // CSV 数据映射到实体类（根据你的数据库表结构）
            String billCode = fields[0];
            String productName = fields[1];
            String productDesc = fields[2];
            String productUnit = fields[3];

            // 检查字段是否为空或无效，如果无效，可以设置为null或继续处理
            double productCount = parseDoubleSafe(fields[4]);
            double totalPrice = parseDoubleSafe(fields[5]);

            int isPayment = parseIntSafe(fields[6]);
            int providerId = parseIntSafe(fields[11]);

            // 获取创建和修改人、时间（可以通过 session 或其他方式获取，假设这里使用固定值）
            long createdBy = 1; // 这里用一个固定值，你可以从 session 获取
            long modifyBy = 1;  // 这里用一个固定值，你可以从 session 获取
// 获取当前时间
            String pattern = "yyyy-MM-dd HH:mm:ss";  // 日期格式
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

// 设置当前时间
            String creationDate = LocalDateTime.now().format(formatter);  // 获取当前时间并格式化
            String modifyDate = LocalDateTime.now().format(formatter);    // 获取当前时间并格式化


            // 创建 Bill 对象
            Bill bill = new Bill(billCode, productName, productDesc, productUnit, productCount, totalPrice,
                    isPayment, createdBy, creationDate, modifyBy, modifyDate, providerId);
            bills.add(bill);
            System.out.println(fields[4]+fields[6]);
        }

        // 将批量订单数据插入数据库
        insertBills(bills);

        // 文件处理完成，跳转到成功页面
        response.sendRedirect(request.getContextPath() + "/jsp/success.jsp");
    }

    // 安全地解析double类型数据
    private double parseDoubleSafe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0.0;  // 如果转换失败，返回0.0
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return 0.0;  // 如果转换失败，返回0.0
        }
    }

    // 安全地解析int类型数据
    private int parseIntSafe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0;  // 如果转换失败，返回0
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;  // 如果转换失败，返回0
        }
    }

    private void insertBills(List<Bill> bills) {
        // 使用 JDBC 批量插入到数据库
        String sql = "INSERT INTO smbms_bill (billCode, productName, productDesc, productUnit, productCount, " +
                "totalPrice, isPayment, createdBy, creationDate, modifyBy, modifyDate, providerId) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false); // 关闭自动提交

            for (Bill bill : bills) {
                // 判断字段是否为空，如果为空则设置为SQL NULL
                stmt.setString(1, bill.getBillCode() != null ? bill.getBillCode() : null);
                stmt.setString(2, bill.getProductName() != null ? bill.getProductName() : null);
                stmt.setString(3, bill.getProductDesc() != null ? bill.getProductDesc() : null);
                stmt.setString(4, bill.getProductUnit() != null ? bill.getProductUnit() : null);
                stmt.setDouble(5, bill.getProductCount() != 0 ? bill.getProductCount() : 0.0);  // 可以设置默认值0.0
                stmt.setDouble(6, bill.getTotalPrice() != 0 ? bill.getTotalPrice() : 0.0);  // 可以设置默认值0.0
                stmt.setInt(7, bill.getIsPayment());
                stmt.setLong(8, bill.getCreatedBy());
                stmt.setString(9, bill.getCreationDate() != null ? bill.getCreationDate() : null);
                stmt.setLong(10, bill.getModifyBy());
                stmt.setString(11, bill.getModifyDate() != null ? bill.getModifyDate() : null);
                stmt.setInt(12, bill.getProviderId());

                stmt.addBatch(); // 添加到批量操作
            }

            stmt.executeBatch(); // 执行批量插入
            conn.commit(); // 提交事务

        } catch (SQLException e) {
            e.printStackTrace();
            try {
                // 如果出现错误，回滚事务
                Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
                if (conn != null) {
                    conn.rollback(); // 回滚事务
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
        }
    }
}
