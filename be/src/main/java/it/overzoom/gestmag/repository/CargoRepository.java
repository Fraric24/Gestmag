package it.overzoom.gestmag.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.overzoom.gestmag.domain.Cargo;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, Long> {

}
