package com.gestaoEscolar.GestaoEscolar.CONTROLLER;

import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.DTO.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.MODEL.Professor;
import com.gestaoEscolar.GestaoEscolar.SERVICE.ProfessorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

@RestController
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController (ProfessorService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CriacaoProfessorRespostaDTO> salvarProfessor(
            @RequestBody CriacaoProfessorRequisicaoDTO requisicaoDTO
            ){
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(service.inserirProfessor(requisicaoDTO));
        } catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }




}
