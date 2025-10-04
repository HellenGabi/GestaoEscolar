package com.gestaoEscolar.GestaoEscolar.MAPPER;

import com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO.CriacaoAlunoRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO.CriacaoAlunoRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.MODEL.Aluno;
import com.gestaoEscolar.GestaoEscolar.MODEL.Professor;

public class ProfessorMapper {

        public Professor paraEntidade (CriacaoProfessorRequisicaoDTO requisicaoDTO){
            return new Professor(requisicaoDTO.nome(),
                    requisicaoDTO.email(),
                    requisicaoDTO.disciplina());
        }
        public CriacaoProfessorRespostaDTO paraResposta(Professor professor){
            return new CriacaoProfessorRespostaDTO(professor.getId(),
                    professor.getNome(),
                    professor.getEmail(),
                    professor.getDisciplina());
        }
    }

