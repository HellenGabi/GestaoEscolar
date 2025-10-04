package com.gestaoEscolar.GestaoEscolar.DAO;

import com.gestaoEscolar.GestaoEscolar.DATABASE.Conexao;
import com.gestaoEscolar.GestaoEscolar.MODEL.Aula;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AulaDAO {

    public void inserirAula(Aula aula) throws SQLException{

        String query = "INSERT INTO aula (turma_id, data_hora, assunto) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, aula.getTurmaId());
            stmt.setObject(2, aula.getDataHora());
            stmt.setString(3, aula.getAssunto());
            stmt.executeUpdate();

        }
        }

        public List<Aula> listaAula () throws SQLException{

        List<Aula> aulas = new ArrayList<>();

        String query = "SELECT id, turma_id, data_hora, assunto FROM aula";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                int turma_id = rs.getInt("turma_id");
                LocalDateTime data_hora = rs.getObject("data_hora",LocalDateTime.class);
                String assunto = rs.getString("assunto");
                var aula = new Aula(id, turma_id, data_hora, assunto);
                aulas.add(aula);
            }
        }
        return aulas;
        }


    }

