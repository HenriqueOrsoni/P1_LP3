package repository;

import models.Funcionario;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioRepository {
    private static List<Funcionario> funcionarios = new ArrayList<>();
    private static int proximoId = 1;

    public static List<Funcionario> listarTodos() {
        return funcionarios;
    }

    public static void adicionar(Funcionario f) {
        // Criar novo objeto com o ID correto
        Funcionario novo = new Funcionario(
            proximoId++, f.getNome(), f.getCpf(), f.getCep(), 
            f.getLogradouro(), f.getBairro(), f.getCidade(), f.getEstado()
        );
        funcionarios.add(novo);
    }

    public static void deletar(int id) {
        funcionarios.removeIf(f -> f.getId() == id);
    }
}
