import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import handlers.StaticHandler;
import handlers.FuncionarioHandler;
import handlers.CpfHandler;

public class Servidor {
    public static void main(String[] args) throws IOException {
        // Criar o servidor na porta 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Rota para o Frontend (HTML/JS/CSS)
        server.createContext("/", new StaticHandler());
        
        // Rota para API de Funcionários (CRUD)
        server.createContext("/api/funcionarios", new FuncionarioHandler());
        
        // Rota para Validação de CPF
        server.createContext("/api/cpf/validar", new CpfHandler());

        server.setExecutor(null);
        System.out.println("🚀 Servidor iniciado em http://localhost:8080");
        server.start();
    }
}
