package chapter16;

import java.io.IOException;

import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter16/attribute"})
public class Attribute extends HttpServlet {

    public void doGet (
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {

        // 1. データの作成（本来はDBから取るけど、ここでは直接作ってるね）
        Product p=new Product();
        p.setId(1);
        p.setName("まぐろ");
        p.setPrice(100);

        // 2. リクエスト属性にデータを保存（"product"という名前で箱を入れる）
        request.setAttribute("product", p);

        // 3. JSPファイル（attribute.jsp）に画面表示を丸投げする
        request.getRequestDispatcher("attribute.jsp")
            .forward(request, response);
    }
}