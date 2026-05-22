package org.lab3pnc.el_nuevo_censo_de_hyrule.services;

import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.CreateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.UpdateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.response.SpecimenResponse;

import java.util.List;
import java.util.UUID;

public interface SpecimenService {
    SpecimenResponse createSpecimen(CreateSpecimenRequest request);
    List<SpecimenResponse> getAllSpecimens();
    SpecimenResponse getSpecimenById(UUID id);
    SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request);
    SpecimenResponse deleteSpecimen(UUID id);
}
