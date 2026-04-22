package handlers;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.util.stream.Collectors;
import models.Funcionario;
import repository.FuncionarioRepository;

public class FuncionarioHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");

        if (method.equalsIgnoreCase("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        String response = "";
        int statusCode = 200;

        if (method.equalsIgnoreCase("GET")) {
            response = "[" + FuncionarioRepository.listarTodos().stream()
                .map(Funcionario::toJson).collect(Collectors.joining(",")) + "]";
        } else if (method.equalsIgnoreCase("POST")) {
            String body;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()))) {
                body = reader.lines().collect(Collectors.joining("\n"));
            }
            Funcionario novo = parseFuncionario(body);
            FuncionarioRepository.adicionar(novo);
            response = "{\"message\":\"Salvo\"}";
            statusCode = 201;
        } else if (method.equalsIgnoreCase("DELETE")) {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.startsWith("id=")) {
                int id = Integer.parseInt(query.substring(3));
                FuncionarioRepository.deletar(id);
                response = "{\"message\":\"Deletado\"}";
            }
        }

        byte[] bytes = response.getBytes("UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private Funcionario parseFuncionario(String json) {
        return new Funcionario(0, extract(json, "nome"), extract(json, "cpf"), 
            extract(json, "cep"), extract(json, "logradouro"), 
            extract(json, "bairro"), extract(json, "cidade"), extract(json, "estado"));
    }

    private String extract(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int start = json.indexOf(pattern) + pattern.length();
        int end = json.indexOf("\"", start);
        return (start > pattern.length() - 1 && end > start) ? json.substring(start, end) : "";
    }
}
