package com.gestaoEscolar.GestaoEscolar.controller;

import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.ProfessorDTO.CriacaoProfessorRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.model.Professor;
import com.gestaoEscolar.GestaoEscolar.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController (ProfessorService service){
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<CriacaoProfessorRespostaDTO> salvarProfessor(
           @Valid @RequestBody CriacaoProfessorRequisicaoDTO requisicaoDTO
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
    @GetMapping
    public ResponseEntity<List<CriacaoProfessorRespostaDTO>> listarProfs(){
        List<CriacaoProfessorRespostaDTO> professorRespostaDTOS = null;
        try {
            professorRespostaDTOS = service.listaProfessor();
        } catch (SQLException e){
            return ResponseEntity.status(HttpStatus.OK)
                    .build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .build();
    }
    @GetMapping
    public ResponseEntity<CriacaoProfessorRespostaDTO>buscarProfessorPorId(@PathVariable int id){
        try{
            return ResponseEntity.status(HttpStatus.OK)
                    .body(service.buscarProfessorPorId(id));
        }catch (SQLException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfessor(
            @PathVariable int id){
        try {
            service.deletar(id);
            return  ResponseEntity.status(HttpStatus.OK)
                    .build();
        } catch (SQLException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
    @PutMapping ("/{id}")
    public ResponseEntity<Professor> atualizarProfessor(
            @PathVariable int id, @RequestBody Professor professor
    ){
        Professor newProfessor = new Professor();
        try {
            newProfessor = service.atualizarProfessor(id, professor);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body(newProfessor);
    }
}