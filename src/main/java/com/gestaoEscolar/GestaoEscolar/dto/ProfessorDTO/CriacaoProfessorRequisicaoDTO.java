package com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;

@Validated
public record CriacaoProfessorRequisicaoDTO (

        @NotBlank(message = "O nome está inválido!")
    String nome,

        @Email(message = "O email está inválido!")
    String email,

        @NotBlank(message = "A disciplina está incorreta!")
    String disciplina
){
}

