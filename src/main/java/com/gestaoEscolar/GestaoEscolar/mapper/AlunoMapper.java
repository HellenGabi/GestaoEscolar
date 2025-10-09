package com.gestaoEscolar.GestaoEscolar.mapper;

import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.model.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {

    public Aluno paraEntidade (CriacaoAlunoRequisicaoDTO requisicaoDTO){
        return new Aluno(requisicaoDTO.nome(),
                requisicaoDTO.email(),
                requisicaoDTO.matricula(),
                requisicaoDTO.data_nascimento());
    }
    public CriacaoAlunoRespostaDTO paraResposta(Aluno aluno){
        return new CriacaoAlunoRespostaDTO(aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getMatricula(),
                aluno.getData_nascimento());
    }
}