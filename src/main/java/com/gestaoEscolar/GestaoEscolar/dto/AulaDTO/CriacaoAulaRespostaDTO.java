package com.gestaoEscolar.GestaoEscolar.dto.AulaDTO;

import java.time.LocalDate;

public record CriacaoAulaRespostaDTO (
        int id,
        String nome,
        String email,
        String matricula,
        LocalDate data_nascimento
){
}
