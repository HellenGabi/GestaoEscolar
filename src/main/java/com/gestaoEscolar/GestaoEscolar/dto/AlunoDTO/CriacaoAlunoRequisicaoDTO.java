package com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;

@Validated
public record CriacaoAlunoRequisicaoDTO (

        @NotBlank(message = "O nome está inválido!")
        String nome,

        @Email(message = "O Email está inválido!")
        String email,

        @NotBlank(message = "A matricula não pode ser inválida!!")
        String matricula,

        @Past(message = "A data de Nascimento está inválida")
        LocalDate data_nascimento
){
}

