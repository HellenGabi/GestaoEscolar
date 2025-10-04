package com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO;

import java.time.LocalDate;

public record CriacaoAlunoRequisicaoDTO (

        String nome,
        String email,
        String matricula,
        LocalDate data_nascimento
){
}

