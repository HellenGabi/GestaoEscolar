package com.gestaoEscolar.GestaoEscolar.DTO.AlunoDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CriacaoAlunoRespostaDTO (

        int id,
        String nome,
        String email,
        String matricula,
        LocalDate data_nascimento
){
}
