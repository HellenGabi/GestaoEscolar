package com.gestaoEscolar.GestaoEscolar.dao;

import com.gestaoEscolar.GestaoEscolar.database.Conexao;
import com.gestaoEscolar.GestaoEscolar.model.Aluno;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AlunoDAO {

    public Aluno inserirAluno(Aluno aluno) throws SQLException {

        String query = "INSERT INTO aluno(nome, email, matricula, data_nascimento)VALUES(?,?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
                stmt.setString(1, aluno.getNome());
                stmt.setString(2, aluno.getEmail());
                stmt.setString(3, aluno.getMatricula());
                stmt.setDate(4, Date.valueOf(aluno.getData_nascimento()));
                stmt.executeUpdate();

        }
        return aluno;
    }

    public List<Aluno> listaAluno () throws SQLException{

        List<Aluno> alunos = new ArrayList<>();

        String query = "SELECT id, nome, email, matricula, data_nascimento FROM aluno";


        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String matricula = rs.getString("matricula");
                LocalDate data_nascimento = rs.getDate("data_nascimento").toLocalDate();
                var aluno = new Aluno(id, nome, email, matricula, data_nascimento);
                alunos.add(aluno);
            }
        }
        return alunos;
    }


    public void deletarAluno(int id) throws SQLException{
        String query = "DELETE FROM aluno WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public boolean alunoExiste (int id) throws SQLException{
        String query = "SELECT id, nome, email, matricula, data_nascimento FROM aluno WHERE id = ?";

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

    public void atualizarAluno(Aluno aluno) throws SQLException {
        String query = "UPDATE aluno SET nome = ?, email = ?, matricula = ?, data_nascimento = ? WHERE id = ? ";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1, aluno.getId());
            stmt.executeUpdate();
        }
    }
}
