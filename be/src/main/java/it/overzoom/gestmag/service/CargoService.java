package it.overzoom.gestmag.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.overzoom.gestmag.domain.Cargo;
import it.overzoom.gestmag.dto.CargoDto;
import it.overzoom.gestmag.repository.CargoRepository;

@Service
public class CargoService {

    @Autowired
    private CargoRepository cargoRepository;

    public Cargo findById(Long id) {
        return cargoRepository.findById(id).orElse(null);
    }

    public Cargo save(Cargo cargo) {
        return cargoRepository.save(cargo);
    }

}
