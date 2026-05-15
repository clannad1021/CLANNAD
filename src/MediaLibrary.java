import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MediaLibrary {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "medialibrary";
    private static final String USER = "root";
    private static final String PASSWORD = "114514";

    private Connection lianji;

    // 构造方法：初始化数据库连接
    public MediaLibrary() {
        try {
            Connection tempConnection = DriverManager.getConnection(URL, USER, PASSWORD);
            if (!kuzaibuzai(tempConnection, DB_NAME)) {
                createDatabase(tempConnection);
            }
            lianji = DriverManager.getConnection(URL + DB_NAME, USER, PASSWORD);
            if (!biaozaibuzai("media_items")) {
                createbiao();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 判断数据库是否存在
    private   boolean kuzaibuzai(Connection conn, String dbName) {
        try (ResultSet rs = conn.getMetaData().getCatalogs()) {
            while (rs.next()) {
                if (rs.getString(1).equals(dbName)) {
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 创建数据库
    private void createDatabase(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE " + DB_NAME);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 判断表是否存在
    private boolean biaozaibuzai(String tableName) {
        try (ResultSet rs = lianji.getMetaData().getTables(null, null, tableName, null)) {
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 创建表结构
    private void createbiao() {
        String sql = "CREATE TABLE media_items (" +
                "id INT PRIMARY KEY, " +
                "type VARCHAR(255), " +
                "title VARCHAR(255), " +
                "author VARCHAR(255), " +
                "rating VARCHAR(255), " +
                "details TEXT)";
        try (Statement stmt = lianji.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 添加物品
    public boolean addItem(MediaItem item) {
        String sql = "INSERT INTO media_items (id, type, title, author, rating, details) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setInt(1, item.getId());
            pstmt.setString(2, item.getType());
            pstmt.setString(3, item.getTitle());
            pstmt.setString(4, item.getAuthor());
            pstmt.setString(5, item.getRating());
            pstmt.setString(6, item.getDetails());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("添加失败：" + e.getMessage());
            return false;
        }
    }

    // 按标题查询
    public MediaItem findTitle(String title) {
        String sql = "SELECT * FROM media_items WHERE title = ?";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setString(1, title);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return change(rs);
            }
        } catch (SQLException e) {
            System.out.println("查询失败：" + e.getMessage());
        }
        System.out.println("该标题不存在！");
        return null;
    }

    // 按编号查询
    public MediaItem findId(int id) {
        String sql = "SELECT * FROM media_items WHERE id = ?";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return change(rs);
            }
        } catch (SQLException e) {
            System.out.println("查询失败：" + e.getMessage());
        }
        System.out.println("该编号不存在！");
        return null;
    }

    // 按类别查询
    public List<MediaItem> findlei(String type) {
        List<MediaItem> items = new ArrayList<>();
        String sql = "SELECT * FROM media_items WHERE type = ?";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setString(1, type);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(change(rs));
            }
        } catch (SQLException e) {
            System.out.println("查询失败：" + e.getMessage());
        }
        if (items.isEmpty()) {
            System.out.println("该类别没有物品！");
        }
        return items;
    }

    // 辅助方法：将 ResultSet 映射为 MediaItem
    private MediaItem change(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String type = rs.getString("type");
        String title = rs.getString("title");
        String author = rs.getString("author");
        String rating = rs.getString("rating");
        String details = rs.getString("details");

        try {
            switch (type) {
                case "Book": {
                    String[] bookDetails = details.split(",");
                    if (bookDetails.length < 3) {
                        throw new IllegalArgumentException("图书的详情字段格式错误：" + details);
                    }
                    String chuban = bookDetails[0].split(":")[1].trim();
                    String isbn = bookDetails[1].split(":")[1].trim();
                    int pages = Integer.parseInt(bookDetails[2].split(":")[1].trim());
                    return new Book(id, title, author, rating, chuban, isbn, pages);
                }
                case "DVD": {
                    String[] dvdDetails = details.split(",");
                    if (dvdDetails.length < 3) {
                        throw new IllegalArgumentException("视频光盘的详情字段格式错误：" + details);
                    }
                    String chupingfang = dvdDetails[0].split(":")[1].trim();
                    int year = Integer.parseInt(dvdDetails[1].split(":")[1].trim());
                    String durationStr = dvdDetails[2].split(":")[1].trim().replace(" mins", "");
                    int time = Integer.parseInt(durationStr);
                    return new DVD(id, title, author, rating, chupingfang, year, time);
                }
                case "Picture": {
                    String[] pictureDetails = details.split(",");
                    if (pictureDetails.length < 2) {
                        throw new IllegalArgumentException("图画的详情字段格式错误：" + details);
                    }
                    String country = pictureDetails[0].split(":")[1].trim();
                    String chicun = pictureDetails[1].split(":")[1].trim();

                    if (!chicun.matches("\\d+x\\d+ cm")) {
                        throw new IllegalArgumentException("图画的尺寸字段格式错误：" + chicun);
                    }

                    String[] sizeParts = chicun.replace(" cm", "").split("x");
                    int length = Integer.parseInt(sizeParts[0]);
                    int width = Integer.parseInt(sizeParts[1]);

                    return new Picture(id, title, author, rating, country, length, width);
                }
                default:
                    throw new IllegalArgumentException("未知类型: " + type);
            }
        } catch (Exception e) {
            System.err.println("Error mapping item with ID: " + id + ", Details: " + details);
            e.printStackTrace();
            throw e;
        }
    }



    // 删除物品
    public boolean deletebiao(int id) {
        String sql = "DELETE FROM media_items WHERE id = ?";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("删除失败：" + e.getMessage());
            return false;
        }
    }

    // 显示所有物品
    public void printAllItems() {
        String sql = "SELECT * FROM media_items";
        try (Statement stmt = lianji.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.println(change(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 统计信息
    public void tongji() {
        String sql = "SELECT type, COUNT(*) AS count FROM media_items GROUP BY type";
        try (Statement stmt = lianji.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("统计信息：");
            while (rs.next()) {
                System.out.printf("%s: %d%n", rs.getString("type"), rs.getInt("count"));
            }
        } catch (SQLException e) {
            System.out.println("统计信息获取失败：" + e.getMessage());
        }
    }

    // 更新物品
    public boolean gaiItem(MediaItem item) {
        String sql = "UPDATE media_items SET title = ?, author = ?, rating = ?, details = ? WHERE id = ?";
        try (PreparedStatement pstmt = lianji.prepareStatement(sql)) {
            pstmt.setString(1, item.getTitle());
            pstmt.setString(2, item.getAuthor());
            pstmt.setString(3, item.getRating());
            pstmt.setString(4, item.getDetails());
            pstmt.setInt(5, item.getId());

            int rowsgai = pstmt.executeUpdate();
            return rowsgai > 0;
        } catch (SQLException e) {
            System.out.println("更新失败：" + e.getMessage());
            return false;
        }
    }



}