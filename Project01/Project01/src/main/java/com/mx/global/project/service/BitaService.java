package com.mx.global.project.service;

import com.mx.global.project.dto.BitaDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

public interface BitaService {

    ResponseEntity<BitaDto> createBita(BitaDto bitaDto);

    ResponseEntity<List<BitaDto>> getAllBitas();

    ResponseEntity<BitaDto> getBitaByClave(Integer cveBita);

    ResponseEntity<List<BitaDto>> getBitasByCliente(String cveClie);

    ResponseEntity<BitaDto> updateBita(Integer cveBita, BitaDto bitaDto);

    ResponseEntity<Void> deleteBita(Integer cveBita);
}