package com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO;

import java.time.LocalDate;

public record CriacaoAlunoRespostaDTO (

        int id,
        String nome,
        String email,
        String matricula,
        LocalDate data_nascimento
){
}
