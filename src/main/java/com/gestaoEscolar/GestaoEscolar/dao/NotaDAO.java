package com.gestaoEscolar.GestaoEscolar.dao;

import com.gestaoEscolar.GestaoEscolar.database.Conexao;
import com.gestaoEscolar.GestaoEscolar.model.Nota;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository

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

    public boolean notaExiste (int id) throws SQLException{

        String query = "SELECT aluno_id, aula_id, valor WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public void atualizarNota(int id) throws SQLException {

        String query = "UPDATE nota SET aluno_id = ?, aula_id = ?, valor=? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void deletarNota(int id) throws SQLException{

        String query = "DELET FROM nota WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}