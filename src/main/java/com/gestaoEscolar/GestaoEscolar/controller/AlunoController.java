package com.gestaoEscolar.GestaoEscolar.controller;

import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRequisicaoDTO;
import com.gestaoEscolar.GestaoEscolar.dto.AlunoDTO.CriacaoAlunoRespostaDTO;
import com.gestaoEscolar.GestaoEscolar.model.Aluno;
import com.gestaoEscolar.GestaoEscolar.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CriacaoAlunoRespostaDTO> inserirAluno(
           @Valid @RequestBody CriacaoAlunoRequisicaoDTO requisicaoDTO
    ) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(service.inserirAluno(requisicaoDTO));
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CriacaoAlunoRespostaDTO>> listaAluno() {
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(service.listaAluno());
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(
            @PathVariable int id) {
        try {
            service.deletarAluno(id);
            return ResponseEntity.status(HttpStatus.OK)
                    .build();
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizarAluno(
            @PathVariable int id, @RequestBody Aluno aluno) {
        Aluno newAluno = new Aluno();
        try {
            newAluno = service.atualizarAluno(id, aluno);
        }catch (SQLException e){
            e.printStackTrace();
        }
            return ResponseEntity.status(HttpStatus.OK)
                    .body(newAluno);
    }
}