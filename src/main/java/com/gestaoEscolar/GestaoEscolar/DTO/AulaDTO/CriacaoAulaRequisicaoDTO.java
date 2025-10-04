package com.gestaoEscolar.GestaoEscolar.DTO.AulaDTO;

import java.time.LocalDateTime;

public record CriacaoAulaRequisicaoDTO (
        int turmaId,
        LocalDateTime dataHora,
        String assunto
){
}
