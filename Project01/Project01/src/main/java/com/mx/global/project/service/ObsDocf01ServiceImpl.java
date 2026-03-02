package com.mx.global.project.service;

import com.mx.global.project.entity.ObsDocf01;
import com.mx.global.project.repository.ObsDocf01Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ObsDocf01ServiceImpl implements ObsDocf01Service {

    private final ObsDocf01Repository obsRepository;

    public ObsDocf01ServiceImpl(ObsDocf01Repository obsRepository) {
        this.obsRepository = obsRepository;
    }

    @Override
    public Integer saveObservacion(String textoObservacion) {
        if (textoObservacion == null || textoObservacion.trim().isEmpty()) {
            return 0; // 0 significa "sin observación" en las tablas de SAE
        }

        // 1. Obtener el último ID y sumar 1
        Integer currentMaxId = obsRepository.findMaxCveObs();
        Integer nextObsId = currentMaxId + 1;

        // 2. Guardar la nueva observación
        ObsDocf01 nuevaObservacion = new ObsDocf01();
        nuevaObservacion.setCveObs(nextObsId);
        nuevaObservacion.setStrObs(textoObservacion.trim());
        obsRepository.save(nuevaObservacion);

        // 3. Devolver el ID generado para que se use en la tabla principal
        return nextObsId;
    }
}