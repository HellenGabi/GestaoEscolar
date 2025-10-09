package com.gestaoEscolar.GestaoEscolar.dto.AulaDTO;

import java.time.LocalDateTime;

public record CriacaoAulaRequisicaoDTO (
        int turmaId,
        LocalDateTime dataHora,
        String assunto
){
}
