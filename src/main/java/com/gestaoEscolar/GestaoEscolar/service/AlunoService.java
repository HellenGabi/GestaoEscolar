package com.gestaoEscolar.GestaoEscolar.service;

import com.gestaoEscolar.GestaoEscolar.dao.AlunoDAO;
import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.mapper.AlunoMapper;
import com.gestaoEscolar.GestaoEscolar.model.Aluno;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlunoService {
    private final AlunoMapper mapper;
    private final AlunoDAO dao;

    public AlunoService(AlunoMapper mapper, AlunoDAO dao) {
        this.mapper = mapper;
        this.dao = dao;
    }

    public CriacaoAlunoRespostaDTO inserirAluno(CriacaoAlunoRequisicaoDTO requisicaoDTO) throws SQLException {
        return mapper.paraResposta(dao.inserirAluno(mapper.paraEntidade(requisicaoDTO)));
    }

    public List<CriacaoAlunoRespostaDTO> listaAluno() throws SQLException {
        List<Aluno> alunos = dao.listaAluno();
        List<CriacaoAlunoRespostaDTO> respostaDTOS = new ArrayList<>();
        for (Aluno aluno : alunos) {
            respostaDTOS.add(mapper.paraResposta(aluno));
        }
        return respostaDTOS;
    }

    public void deletarAluno(int id) throws SQLException {
        if (!dao.alunoExiste(id)) {
            throw new RuntimeException("o ID do Aluno nao Existe");
        }
        dao.deletarAluno(id);
    }

    public Aluno atualizarAluno (int id, Aluno aluno) throws SQLException{
        List<Aluno> alunos = dao.listaAluno();

        for(Aluno al : alunos){
            if(al.getId() == id){
                aluno.setId(id);
                dao.atualizarAluno(aluno);
                return aluno;
            }
        }
        throw new RuntimeException("O id do Aluno não existe");
    }

}


