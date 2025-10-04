package com.gestaoEscolar.GestaoEscolar.DAO;

import com.gestaoEscolar.GestaoEscolar.DATABASE.Conexao;
import com.gestaoEscolar.GestaoEscolar.MODEL.Professor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public Professor inserirProfessor(Professor prof) throws SQLException{

        String query = "INSERT INTO professor (nome, email, disciplina)VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, prof.getNome());
            stmt.setString(2, prof.getEmail());
            stmt.setString(3, prof.getDisciplina());
            stmt.executeUpdate();
        }
        return prof;
    }

    public List<Professor> listaProfessor () throws SQLException {

        List<Professor> profes = new ArrayList<>();

        String query = "SELECT id, nome, email, disciplina FROM professor";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String disciplina = rs.getString("disciplina");
                var prof = new Professor(id, nome, email, disciplina);
                profes.add(prof);
            }
        }
        return profes;
    }

    public List<Professor> listaProfID () throws SQLException{

        List<Professor> listasID = new ArrayList<>();

        String query = "SELECT id, nome, email, disciplina FROM professor WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String disciplina = rs.getString("disciplina");
                var profID = new Professor(id, nome, email, disciplina);
                listasID.add(profID);
            }
        }
        return listasID;
    }

    public boolean atualizarProfessor(Professor professor) throws SQLException {
        String query = "UPDATE professor SET nome = ?, email = ?, disciplina = ? WHERE id = ? ";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, professor.getId());
            stmt.executeUpdate();
        }
        return false;
    }


        public void deletarProfessor ( int id) throws SQLException {
        String query = "DELETE FROM professor WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

            public boolean ProfessorExiste ( int id) throws SQLException {
                String query = "SELECT id, nome, email, disciplina FROM professor WHERE id = ?";

                try (Connection conn = Conexao.conectar();
                     PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, id);
                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        return true;
                    }
                }
                return false;
            }

        }

