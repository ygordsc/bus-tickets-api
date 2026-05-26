package com.ygordsc.bus_tickets_api.services;

import com.ygordsc.bus_tickets_api.dtos.PassagemRequestDTO;
import com.ygordsc.bus_tickets_api.dtos.PassagemResponseDTO;
import com.ygordsc.bus_tickets_api.models.Passagem;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PassagemService {
    private List<Passagem> passagens = new ArrayList<>();
    private Long idCounter = 1L;

    public PassagemService() {
        Passagem p1 = new Passagem();
        p1.setId(idCounter++);
        p1.setPassageiro("João Costa");
        p1.setAssento(12);
        p1.setOrigem("São Paulo");
        p1.setDestino("Rio de Janeiro");
        p1.setData(LocalDate.of(2026, 6, 15));
        p1.setStatus("CONFIRMADA");
        passagens.add(p1);

        Passagem p2 = new Passagem();
        p2.setId(idCounter++);
        p2.setPassageiro("Pedro Santos");
        p2.setAssento(14);
        p2.setOrigem("Curitiba");
        p2.setDestino("Florianópolis");
        p2.setData(LocalDate.of(2026, 7, 20));
        p2.setStatus("CONFIRMADA");
        passagens.add(p2);

        Passagem p3 = new Passagem();
        p3.setId(idCounter++);
        p3.setPassageiro("Bruno Silva");
        p3.setAssento(22);
        p3.setOrigem("Belo Horizonte");
        p3.setDestino("Vitória");
        p3.setData(LocalDate.of(2026, 8, 10));
        p3.setStatus("PENDENTE");
        passagens.add(p3);
    }

    private Passagem toEntity(PassagemRequestDTO dto) {
        Passagem passagem = new Passagem();
        passagem.setPassageiro(dto.getPassageiro());
        passagem.setAssento(dto.getAssento());
        passagem.setOrigem(dto.getOrigem());
        passagem.setDestino(dto.getDestino());
        passagem.setData(dto.getData());
        return passagem;
    }

    private PassagemResponseDTO toDTO(Passagem passagem) {
        PassagemResponseDTO dto = new PassagemResponseDTO();
        dto.setId(passagem.getId());
        dto.setPassageiro(passagem.getPassageiro());
        dto.setAssento(passagem.getAssento());
        dto.setOrigem(passagem.getOrigem());
        dto.setDestino(passagem.getDestino());
        dto.setData(passagem.getData());
        dto.setStatus(passagem.getStatus());
        return dto;
    }


    public List<PassagemResponseDTO> listarTodos() {
        List<PassagemResponseDTO> listaDtos = new ArrayList<>();

        for (Passagem passagem : passagens) {
            PassagemResponseDTO dto = toDTO(passagem);
            listaDtos.add(dto);
        }

        return listaDtos;
    }


    public PassagemResponseDTO gerar(PassagemRequestDTO dto) {
        for (Passagem p : passagens) {
            if (p.getAssento().equals(dto.getAssento())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O assento " + dto.getAssento() + " já está ocupado.");
            }
        }

        Passagem novaPassagem = toEntity(dto);
        novaPassagem.setId(idCounter++);
        novaPassagem.setStatus("CONFIRMADA");
        passagens.add(novaPassagem);

        return toDTO(novaPassagem);
    }

    public PassagemResponseDTO buscarPorId(Long id) {
        return passagens.stream()
                .filter(passagem -> passagem.getId().equals(id))
                .findFirst()
                .map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }


    public PassagemResponseDTO atualizar (Long id, PassagemRequestDTO dto) {
        for (Passagem passagem : passagens) {
            if (passagem.getId().equals(id)) {
                passagem.setAssento(dto.getAssento());
                passagem.setOrigem(dto.getOrigem());
                passagem.setDestino(dto.getDestino());
                passagem.setData(dto.getData());

                return toDTO(passagem);
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    public void deletar(Long id) {
        boolean deletado = passagens.removeIf(passagem -> passagem.getId().equals(id));
        if (!deletado) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public List <PassagemResponseDTO> buscarPorDestino(String destino) {
        List<PassagemResponseDTO> listaFiltrada = new ArrayList<>();

        for (Passagem passagem : passagens) {
            if (passagem.getDestino().equalsIgnoreCase(destino)) {
                listaFiltrada.add(toDTO(passagem));
            }
        }

        return listaFiltrada;
    }

}
