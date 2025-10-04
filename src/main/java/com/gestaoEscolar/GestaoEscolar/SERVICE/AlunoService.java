package com.gestaoEscolar.GestaoEscolar.SERVICE;

import com.gestaoEscolar.GestaoEscolar.DAO.AlunoDAO;
import com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO.CriacaoAlunoRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO.CriacaoAlunoRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.MAPPER.AlunoMapper;
import com.gestaoEscolar.GestaoEscolar.MODEL.Aluno;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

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


