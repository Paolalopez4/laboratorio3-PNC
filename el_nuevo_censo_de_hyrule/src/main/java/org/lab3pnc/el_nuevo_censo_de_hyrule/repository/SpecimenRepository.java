package org.lab3pnc.el_nuevo_censo_de_hyrule.repository;

import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.entities.Specimen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpecimenRepository extends JpaRepository<Specimen, UUID> {
}
