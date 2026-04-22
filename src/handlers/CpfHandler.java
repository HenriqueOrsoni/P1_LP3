package handlers;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;

public class CpfHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        String cpf = (query != null && query.startsWith("cpf=")) ? query.substring(4) : "";
        boolean valido = validarCpf(cpf);
        
        String response = "{\"valido\":" + valido + "}";
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.length());
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }

    private boolean validarCpf(String cpf) {
        cpf = cpf.replaceAll("\\D", "");
        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) return false;
        
        try {
            int sm = 0, i, r, num, peso;
            for (i = 9, peso = 10; i > 0; i--, peso--) {
                num = (int) (cpf.charAt(10 - peso) - 48);
                sm = sm + (num * peso);
            }
            r = 11 - (sm % 11);
            char dig10 = (r == 10 || r == 11) ? '0' : (char) (r + 48);
            
            sm = 0;
            for (i = 10, peso = 11; i > 0; i--, peso--) {
                num = (int) (cpf.charAt(11 - peso) - 48);
                sm = sm + (num * peso);
            }
            r = 11 - (sm % 11);
            char dig11 = (r == 10 || r == 11) ? '0' : (char) (r + 48);
            
            return (dig10 == cpf.charAt(9)) && (dig11 == cpf.charAt(10));
        } catch (Exception e) { return false; }
    }
}
