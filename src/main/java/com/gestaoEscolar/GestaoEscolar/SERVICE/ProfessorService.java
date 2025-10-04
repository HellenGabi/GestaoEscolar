package com.gestaoEscolar.GestaoEscolar.SERVICE;

import com.gestaoEscolar.GestaoEscolar.DAO.ProfessorDAO;
import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.MAPPER.ProfessorMapper;
import com.gestaoEscolar.GestaoEscolar.MODEL.Professor;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorService {

    private final ProfessorMapper mapper;
    private final ProfessorDAO dao;

    public ProfessorService(ProfessorMapper mapper, ProfessorDAO dao){
        this.mapper = mapper;
        this.dao = dao;
    }

    public CriacaoProfessorRespostaDTO inserirProfessor(CriacaoProfessorRequisicaoDTO requisicaoDTO) throws SQLException{
        return mapper.paraResposta(dao.inserirProfessor(mapper.paraEntidade(requisicaoDTO)));
    }

    public List<CriacaoProfessorRespostaDTO> listaProfessor () throws  SQLException{
        List<Professor> professors = dao.listaProfessor();
        List<CriacaoProfessorRespostaDTO> respostaDTOS= new ArrayList<>();

        for(Professor prof : professors){
            respostaDTOS.add(mapper.paraResposta(prof));
        }
        return respostaDTOS;
    }

    public void deletar (int id) throws SQLException{
        if(!dao.ProfessorExiste(id)){
            throw new RuntimeException("o ID do professor não existe")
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
