package com.ygordsc.bus_tickets_api.controllers;

import com.ygordsc.bus_tickets_api.dtos.PassagemRequestDTO;
import com.ygordsc.bus_tickets_api.dtos.PassagemResponseDTO;
import com.ygordsc.bus_tickets_api.services.PassagemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passagens")
public class PassagemController {
    private final PassagemService passagemService;

    public PassagemController(PassagemService passagemService) {
        this.passagemService = passagemService;
    }

    @GetMapping
    public List<PassagemResponseDTO> getAllPassagens() {
        return passagemService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<PassagemResponseDTO> cadastrar(@RequestBody PassagemRequestDTO dto) {
        PassagemResponseDTO novaPassagem = passagemService.gerar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPassagem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassagemResponseDTO> getPassagemById(@PathVariable Long id) {
        PassagemResponseDTO dto = passagemService.buscarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PassagemResponseDTO> atualizar(@PathVariable Long id, @RequestBody PassagemRequestDTO dto) {
        PassagemResponseDTO passagemAtualizada = passagemService.atualizar(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(passagemAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PassagemResponseDTO> deleteById(@PathVariable Long id) {
        passagemService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/busca")
    public ResponseEntity<List<PassagemResponseDTO>> buscarPorDestino(@RequestParam String destino) {
        List<PassagemResponseDTO> resultado = passagemService.buscarPorDestino(destino);
        return ResponseEntity.ok(resultado);
    }
}
