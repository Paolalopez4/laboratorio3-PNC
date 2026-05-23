package org.lab3pnc.el_nuevo_censo_de_hyrule.services.impl;

import lombok.RequiredArgsConstructor;
import org.lab3pnc.el_nuevo_censo_de_hyrule.common.mapper.SpecimenMapper;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.CreateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.UpdateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.response.SpecimenResponse;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.entities.Specimen;
import org.lab3pnc.el_nuevo_censo_de_hyrule.exceptions.ResourceNotFoundException;
import org.lab3pnc.el_nuevo_censo_de_hyrule.repository.SpecimenRepository;
import org.lab3pnc.el_nuevo_censo_de_hyrule.services.SpecimenService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {
    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        return specimenMapper.toDto(
                specimenRepository.save(specimenMapper.toEntityCreate(request))
        );
    }

    @Override
    public Page<SpecimenResponse> getAllSpecimens(Pageable pageable) {
        Page<Specimen> page = specimenRepository.findAll(pageable);
        if (page.isEmpty()) {
            throw new ResourceNotFoundException("No specimens are registered in Hyrule");
        }
        return page.map(specimenMapper::toDto);
    }

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        return specimenMapper.toDto(specimenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specimen not found in Hyrule Records"))
        );
    }

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request) {
        this.getSpecimenById(id);
        return specimenMapper.toDto(specimenRepository.save(specimenMapper.toEntityUpdate(request, id)));
    }

    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {
        SpecimenResponse existSpecimen = this.getSpecimenById(id);
        specimenRepository.deleteById(id);
        return existSpecimen;
    }
}
