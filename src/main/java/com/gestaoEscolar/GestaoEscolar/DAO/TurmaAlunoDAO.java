package com.gestaoEscolar.GestaoEscolar.DAO;

import com.gestaoEscolar.GestaoEscolar.DATABASE.Conexao;
import com.gestaoEscolar.GestaoEscolar.MODEL.TurmaAluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TurmaAlunoDAO{

    public void inserirTurmaAluno(TurmaAluno turmaAluno) throws SQLException {

        String query = "INSERT INTO turma_aluno (turma_id, aluno_id) VALUES (?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, turmaAluno.getTurmaId());
            stmt.setInt(2, turmaAluno.getAlunoId());
            stmt.executeUpdate();
        }
    }

    public List<TurmaAluno> listaTurmaAluno () throws SQLException{

        List<TurmaAluno> turmaAlunos = new ArrayList<>();

        String query = "SELECT turma_id, aluno_id FROM turma_aluno";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int turma_id = rs.getInt("turma_id");
                int aluno_id = rs.getInt("aluno_id");
                var ta = new TurmaAluno(turma_id, aluno_id);
                turmaAlunos.add(ta);
            }
        }
        return turmaAlunos;
    }
}
