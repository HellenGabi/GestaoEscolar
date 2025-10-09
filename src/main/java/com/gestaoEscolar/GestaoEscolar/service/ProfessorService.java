package com.gestaoEscolar.GestaoEscolar.service;

import com.gestaoEscolar.GestaoEscolar.dao.ProfessorDAO;
import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.mapper.ProfessorMapper;
import com.gestaoEscolar.GestaoEscolar.model.Professor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service

public class ProfessorService {

    private final ProfessorMapper mapper;
    private final ProfessorDAO dao;

    public ProfessorService(ProfessorMapper mapper, ProfessorDAO dao) {
        this.mapper = mapper;
        this.dao = dao;
    }

    public CriacaoProfessorRespostaDTO inserirProfessor(CriacaoProfessorRequisicaoDTO requisicaoDTO) throws SQLException {
        return mapper.paraResposta(dao.inserirProfessor(mapper.paraEntidade(requisicaoDTO)));
    }

    public List<CriacaoProfessorRespostaDTO> listaProfessor() throws SQLException {
        List<Professor> professors = dao.listaProfessor();
        List<CriacaoProfessorRespostaDTO> respostaDTOS = new ArrayList<>();

        for (Professor prof : professors) {
            respostaDTOS.add(mapper.paraResposta(prof));
        }
        return respostaDTOS;
    }

    public CriacaoProfessorRespostaDTO buscarProfessorPorId(int id) throws SQLException {
        Professor professor = dao.buscarProfessorPorId(id);

        if (professor == null) {
            throw new RuntimeException("o ID do professor não existe");
        }
        return mapper.paraResposta(professor);

    }


    public void deletar (int id) throws SQLException{
        if(!dao.ProfessorExiste(id)){
            throw new RuntimeException("o ID do professor não existe");
        }
        dao.deletarProfessor(id);
    }

    public Professor atualizarProfessor (int id, Professor professor) throws SQLException{
        List<Professor> profes = dao.listaProfessor();

        for(Professor pf : profes){
            if(pf.getId() == id){
                professor.setId(id);
                dao.atualizarProfessor(professor);
                return professor;
            }
        }
        throw new RuntimeException("ID do professor não existe");
    }
}
