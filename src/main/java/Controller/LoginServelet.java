package Controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; 
import Model.UsuariosDAO;

@WebServlet("/LoginServelet")
public class LoginServelet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String senha = request.getParameter("senha");
        
        UsuariosDAO dao = new UsuariosDAO(); 

        // 1. Validação Simples (Campos vazios)
        if (username == null || username.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            request.setAttribute("mensagem", "Preencha todos os campos.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // 2. Validação das Credenciais com tratamento de erro
        try {
            if (dao.validarLogin(username, senha)) {
                // LOGIN BEM-SUCEDIDO: Criar a sessão
                HttpSession session = request.getSession(); 
                session.setAttribute("usuarioLogado", username); 
                session.setMaxInactiveInterval(30 * 60); 
                
                response.sendRedirect("home.jsp"); 
                
            } else {
                // LOGIN FALHOU
                request.setAttribute("mensagem", "Usuário ou senha incorreta!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            // Captura falhas de conexão ou outras exceções
            System.err.println("Erro inesperado no LoginServlet: " + e.getMessage());
            request.setAttribute("mensagem", "Erro interno do servidor. Verifique a conexão.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}