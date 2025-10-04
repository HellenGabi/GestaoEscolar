package com.gestaoEscolar.GestaoEscolar.DAO;

import com.gestaoEscolar.GestaoEscolar.DATABASE.Conexao;
import com.gestaoEscolar.GestaoEscolar.MODEL.Nota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NotaDAO {

    public void inserirNota (Nota nota) throws SQLException{

        String query = "INSERT INTO nota (aluno_id, aula_id, valor) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, nota.getAlunoId());
            stmt.setInt(2, nota.getAulaId());
            stmt.setDouble(3, nota.getValor());
            stmt.executeUpdate();
        }
    }

    public List<Nota> listaNota() throws SQLException {

        List<Nota> notas = new ArrayList<>();

        String query = "SELECT id, aluno_id, aula_id, valor FROM nota";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                int aluno_id = rs.getInt("aluno_id");
                int aula_id = rs.getInt("aula_id");
                var nota = new Nota(id, aluno_id, aula_id);
                notas.add(nota);
            }
        }
        return notas;
    }
}
