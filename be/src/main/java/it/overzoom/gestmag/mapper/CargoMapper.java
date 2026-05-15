package it.overzoom.gestmag.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import it.overzoom.gestmag.domain.Cargo;
import it.overzoom.gestmag.dto.CargoDto;

@Mapper(componentModel = "spring")
public interface CargoMapper {

    @Mapping(source = "item.id", target = "itemId")
    @Mapping(source = "item.name", target = "itemName")
    CargoDto toDto(Cargo cargo);

    @Mapping(source = "itemId", target = "item.id")
    Cargo toEntity(CargoDto cargoDto);

}
