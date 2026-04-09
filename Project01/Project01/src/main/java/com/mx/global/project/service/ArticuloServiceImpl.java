package com.mx.global.project.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.entity.Articulo;
import com.mx.global.project.mapper.ArticuloMapper;
import com.mx.global.project.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate; // 🔥 CHANGE

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.MediaType;

@Service
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository repository;
    private final ArticuloMapper mapper;

    @Autowired
    private TransactionTemplate transactionTemplate; // 🔥 CHANGE

    @Autowired
    public ArticuloServiceImpl(ArticuloRepository repository, ArticuloMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<Object[]> buscarPorDescripcion(String term) {
        return repository.buscarCveYDescripcion(term);
    }

    // =========================================================
    // CREATE (transaction block)
    // =========================================================
    @Override
    public ResponseEntity<ArticuloDto> createArticulo(ArticuloDto dto) {

        Articulo saved = transactionTemplate.execute(status -> { // 🔥 CHANGE
            Articulo entity = mapper.toEntity(dto);
            Articulo result = repository.save(entity);
            repository.flush(); // 🔥 CHANGE
            return result;
        });

        return ResponseEntity.ok(mapper.toDto(saved));
    }

    @Override
    public ResponseEntity<List<ArticuloDto>> getAllArticulos() {
        List<ArticuloDto> list = repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<ArticuloDto> getArticuloByClave(String cveArt) {
        Articulo entity = repository.findById(cveArt)
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado con clave: " + cveArt));
        return ResponseEntity.ok(mapper.toDto(entity));
    }

    // =========================================================
    // UPDATE (transaction block)
    // =========================================================
    @Override
    public ResponseEntity<ArticuloDto> updateArticulo(String cveArt, ArticuloDto dto) {

        Articulo updated = transactionTemplate.execute(status -> { // 🔥 CHANGE

            Articulo existing = repository.findById(cveArt)
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con clave: " + cveArt));

            // (same mapping as before)
            existing.setCveArt(dto.getCveArt());
            existing.setDescr(dto.getDescr());
            existing.setLinProd(dto.getLinProd());
            existing.setConSerie(dto.getConSerie());
            existing.setUniMed(dto.getUniMed());
            existing.setUniEmp(dto.getUniEmp());
            existing.setCtrlAlm(dto.getCtrlAlm());
            existing.setTiemSurt(dto.getTiemSurt());
            existing.setStockMin(dto.getStockMin());
            existing.setStockMax(dto.getStockMax());
            existing.setTipCosteo(dto.getTipCosteo());
            existing.setNumMon(dto.getNumMon());
            existing.setFchUltcom(dto.getFchUltcom());
            existing.setCompXRec(dto.getCompXRec());
            existing.setFchUlvtta(dto.getFchUlvtta());
            existing.setPendSurt(dto.getPendSurt());
            existing.setExist(dto.getExist());
            existing.setCostoProm(dto.getCostoProm());
            existing.setUltCosto(dto.getUltCosto());
            existing.setCveObs(dto.getCveObs());
            existing.setTipoEle(dto.getTipoEle());
            existing.setAltura(dto.getAltura());
            existing.setFacConv(dto.getFacConv());
            existing.setApart(dto.getApart());
            existing.setConLote(dto.getConLote());
            existing.setConPedimento(dto.getConPedimento());
            existing.setPeso(dto.getPeso());
            existing.setVolumen(dto.getVolumen());
            existing.setCveEsqimpu(dto.getCveEsqimpu());
            existing.setCveBita(dto.getCveBita());
            existing.setVtasAnlC(dto.getVtasAnlC());
            existing.setVtasAnlM(dto.getVtasAnlM());
            existing.setCompAnlC(dto.getCompAnlC());
            existing.setCompAnlM(dto.getCompAnlM());
            existing.setPrefijo(dto.getPrefijo());
            existing.setTalla(dto.getTalla());
            existing.setColor(dto.getColor());
            existing.setCuentCont(dto.getCuentCont());
            existing.setCveImagen(dto.getCveImagen());
            existing.setBlkCstArt(dto.getBlkCstArt());
            existing.setStatus(dto.getStatus());
            existing.setAplManIeps(dto.getAplManIeps());
            existing.setAplManImp(dto.getAplManImp());
            existing.setCuotaIeps(dto.getCuotaIeps());
            existing.setUuid(dto.getUuid());
            existing.setVersionSinc(dto.getVersionSinc());
            existing.setVersionSincFechaImg(dto.getVersionSincFechaImg());
            existing.setCveProdserv(dto.getCveProdserv());
            existing.setCveUnidad(dto.getCveUnidad());
            existing.setEdoPublMl(dto.getEdoPublMl());
            existing.setCvePublMl(dto.getCvePublMl());
            existing.setCondicionMl(dto.getCondicionMl());
            existing.setTipoPublMl(dto.getTipoPublMl());
            existing.setModoEnvioMl(dto.getModoEnvioMl());
            existing.setLargoMl(dto.getLargoMl());
            existing.setAltoMl(dto.getAltoMl());
            existing.setAnchoMl(dto.getAnchoMl());
            existing.setEnvioMl(dto.getEnvioMl());
            existing.setCategMl(dto.getCategMl());
            existing.setCamposCategMl(dto.getCamposCategMl());
            existing.setDisponiblePubl(dto.getDisponiblePubl());
            existing.setCveCateMl(dto.getCveCateMl());
            existing.setLastUpdateMl(dto.getLastUpdateMl());
            existing.setfCreaMl(dto.getfCreaMl());
            existing.setImagenMl(dto.getImagenMl());
            existing.setEnCatalogo(dto.getEnCatalogo());
            existing.setIdCatalogo(dto.getIdCatalogo());
            existing.setTituloMl(dto.getTituloMl());
            existing.setMatPeli(dto.getMatPeli());
            existing.setFraccAranc(dto.getFraccAranc());
            existing.setUniAduana(dto.getUniAduana());
            existing.setFacUnidCce(dto.getFacUnidCce());
            existing.setDescEspecifica(dto.getDescEspecifica());

            Articulo result = repository.save(existing);
            repository.flush(); // 🔥 CHANGE
            return result;
        });

        return ResponseEntity.ok(mapper.toDto(updated));
    }

    // =========================================================
    // DELETE
    // =========================================================
    @Override
    public ResponseEntity<Void> deleteArticulo(String cveArt) {

        transactionTemplate.execute(status -> { // 🔥 CHANGE
            Articulo entity = repository.findById(cveArt)
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con clave: " + cveArt));

            repository.delete(entity);
            repository.flush(); // 🔥 CHANGE
            return null;
        });

        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<String> viewProductos() throws JsonProcessingException {
        List<ArticuloDto> entity = repository.viewProducts();

        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        String json = mapper.writeValueAsString(entity);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    // =========================================================
    // UPDATE PENDIENTE (critical transactional op)
    // =========================================================
    @Override
    public int updatePendiente(Double pendSurt, String cveArt) {

        return transactionTemplate.execute(status -> { // 🔥 CHANGE

            Articulo existing = repository.findById(cveArt)
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con clave: " + cveArt));

            int filas = repository.actualizarClaveArticulo(pendSurt, cveArt);

            repository.flush(); // 🔥 CHANGE

            return filas;
        });
    }
}
