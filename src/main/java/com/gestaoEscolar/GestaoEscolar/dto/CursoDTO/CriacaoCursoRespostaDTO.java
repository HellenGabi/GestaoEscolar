package com.gestaoEscolar.GestaoEscolar.dto.CursoDTO;

import java.time.LocalDateTime;

public record CriacaoCursoRespostaDTO (

         int id,
         int turmaId,
         LocalDateTime dataHora,
         String assunto

) {
}
