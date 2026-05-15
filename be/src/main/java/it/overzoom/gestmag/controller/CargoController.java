package it.overzoom.gestmag.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.overzoom.gestmag.domain.Cargo;
import it.overzoom.gestmag.dto.CargoDto;
import it.overzoom.gestmag.mapper.CargoMapper;
import it.overzoom.gestmag.service.CargoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/cargos")
public class CargoController {

    @Autowired
    private CargoService cargoService;

    @Autowired
    private CargoMapper cargoMapper;

    @GetMapping("/{id}")
    public CargoDto findById(@PathVariable Long id) {
        return cargoMapper.toDto(cargoService.findById(id));
    }

    @PostMapping("/")
    public CargoDto save(@RequestBody CargoDto cargoDto) {
        return cargoMapper.toDto(cargoService.save(cargoMapper.toEntity(cargoDto)));
    }

}
