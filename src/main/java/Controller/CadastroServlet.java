package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Model.UsuariosDAO;

@WebServlet("/CadastroServlet")
public class CadastroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String senha = request.getParameter("senha");
        
        UsuariosDAO dao = new UsuariosDAO(); 

        // 1. Validação Simples
        if (username == null || username.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            request.setAttribute("mensagem", "Preencha todos os campos.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
            return;
        }

        // 2. Tenta criar o usuário
        if (dao.criarUsuario(username, senha)) {
            // CADASTRO BEM-SUCEDIDO: Redireciona para o login
            request.setAttribute("mensagemSucesso", "Usuário criado com sucesso! Faça login.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            
        } else {
            // CADASTRO FALHOU (provavelmente usuário já existe ou falha no banco)
            request.setAttribute("mensagem", "Falha ao criar usuário. O nome de usuário pode já existir.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
        }
    }
}