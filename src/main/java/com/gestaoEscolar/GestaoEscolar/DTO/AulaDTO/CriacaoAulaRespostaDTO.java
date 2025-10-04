package com.gestaoEscolar.GestaoEscolar.DTO.AulaDTO;

import java.time.LocalDate;

public record CriacaoAulaRespostaDTO (
        int id,
        String nome,
        String email,
        String matricula,
        LocalDate data_nascimento
){
}
