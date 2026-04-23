package chapter15;

import java.io.IOException;
import java.io.PrintWriter;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter15/insert"})
public class Insert extends HttpServlet {

    public void doPost (
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {
        PrintWriter out=response.getWriter();
        Page.header(out);
        try {
            // 1. 画面からの入力値（名前と価格）を受け取る
            String name=request.getParameter("name");
            int price=Integer.parseInt(request.getParameter("price"));

            // 2. Productオブジェクト（Bean）に値をセットする
            Product p=new Product();
            p.setName(name);
            p.setPrice(price);

            // 3. DAOを使ってデータベースに保存する
            ProductDAO dao=new ProductDAO();
            int line=dao.insert(p);

            // 4. 成功したらメッセージを表示する
            if (line>0) {
                out.println("追加に成功しました。");
            }
        } catch (Exception e) {
            e.printStackTrace(out);
        }
        Page.footer(out);
    }
}