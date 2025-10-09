package com.gestaoEscolar.GestaoEscolar.mapper;

import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.model.Professor;
import org.springframework.stereotype.Component;

@Component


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

