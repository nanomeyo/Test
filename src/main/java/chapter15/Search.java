package chapter15;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter15/search"})
public class Search extends HttpServlet {

    public void doPost (
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {
        PrintWriter out=response.getWriter();
        Page.header(out);
        try {
            // 1. 画面から検索キーワードを受け取る
            String keyword=request.getParameter("keyword");

            // 2. DAOを使って検索を実行し、リストを受け取る
            ProductDAO dao=new ProductDAO();
            List<Product> list=dao.search(keyword);

            // 3. 検索結果をループで一行ずつ表示する
            for (Product p : list) {
                out.println(p.getId());
                out.println(":");
                out.println(p.getName());
                out.println(":");
                out.println(p.getPrice());
                out.println("<br>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
        Page.footer(out);
    }
}