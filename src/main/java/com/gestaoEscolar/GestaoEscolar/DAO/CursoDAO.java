package com.gestaoEscolar.GestaoEscolar.DAO;

import com.gestaoEscolar.GestaoEscolar.DATABASE.Conexao;
import com.gestaoEscolar.GestaoEscolar.MODEL.Curso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
}
