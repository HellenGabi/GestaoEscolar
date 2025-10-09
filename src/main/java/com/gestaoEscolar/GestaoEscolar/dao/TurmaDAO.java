package com.gestaoEscolar.GestaoEscolar.dao;

import com.gestaoEscolar.GestaoEscolar.database.Conexao;
import com.gestaoEscolar.GestaoEscolar.model.Turma;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

@Repository

public class TurmaDAO {

    public void inserirTurma (Turma turma) throws SQLException {

        String query = "INSERT INTO turma (nome, curso_id, professor_id) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, turma.getNome());
            stmt.setInt(2, turma.getCursoId());
            stmt.setInt(3, turma.getProfessorId());
            stmt.executeUpdate();
        }
    }

    public List<Turma> listaTurma () throws SQLException {

        List<Turma> turmas = new ArrayList<>();

        String query = "SELECT id, nome, curso_id, professor_id FROM turma";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                int curso_id = rs.getInt("curso_id");
                int professor_id = rs.getInt("professor_id");
                var turma = new Turma(id, nome, curso_id, professor_id);
                turmas.add(turma);
            }
        }
        return turmas;
    }

    public boolean turmaExiste (int id) throws SQLException{

        String query = "SELECT id, nome, curso_id, professor_id WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public void atualizarTurma (int id) throws SQLException{

        String query = "UPDATE turma SET nome = ?, curso_id = ?, professor_id = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void deletarTurma(int id) throws SQLException{

        String query = "DELET FROM turma WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}