package mygoogle.ai.studio;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/GyutanServlet")
public class GyutanServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // 文字コードの設定
        request.setCharacterEncoding("UTF-8");

        // HTMLから問い合わせ内容を取得
        String inputText = request.getParameter("inquiry");

        // 空欄の場合はトップページへ戻る
        if (inputText == null || inputText.trim().isEmpty()) {

        	request.getRequestDispatcher("/index.html")
            .forward(request, response);

            return;
        }

        // Gemini APIに問い合わせを送信
        Gyutan gyutan = new Gyutan();

        String answer = gyutan.getAnswer(inputText).trim();

        switch (answer) {
            case "概略":
                request.getRequestDispatcher("/jsp/outline.jsp")
                       .forward(request, response);
                break;

            case "メニュー":
                request.getRequestDispatcher("/jsp/menu.jsp")
                       .forward(request, response);
                break;

            case "通販":
                request.getRequestDispatcher("/jsp/online.jsp")
                       .forward(request, response);
                break;

            default:
                response.sendRedirect(
                    request.getContextPath() + "/index.html"
                );
                break;
        }
    }
}