package com.gestaoEscolar.GestaoEscolar.dao;

import com.gestaoEscolar.GestaoEscolar.database.Conexao;
import com.gestaoEscolar.GestaoEscolar.model.Curso;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

@Repository

public class CursoDAO {

    public void inserirCurso(Curso curso) throws SQLException {

        String query = "INSERT INTO curso (nome, codigo)VALUES(?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
             stmt.setString(1, curso.getNome());
             stmt.setString(2, curso.getCodigo());
             stmt.executeUpdate();
        }
    }

    public List<Curso> listaCurso () throws SQLException{

        List<Curso> cursos = new ArrayList<>();

        String query = "SELECT id, nome, codigo FROM curso";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String codigo = rs.getString("codigo");
                var curso = new Curso(id, nome, codigo);
                cursos.add(curso);
            }
        }
        return cursos;
    }

    public boolean cursoExiste(int id) throws SQLException{

        String query = "SELECT id, nome, codigo  FROM curso WHERE id = ?";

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

    public void atualizarCurso(Curso curso) throws SQLException {

        String query = "UPTADE curso SET nome = ?, codigo = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, curso.getId());
            stmt.executeUpdate();
        }
    }

    public void deletarCurso(int id) throws SQLException{

        String query = "DELET FROM curso WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
