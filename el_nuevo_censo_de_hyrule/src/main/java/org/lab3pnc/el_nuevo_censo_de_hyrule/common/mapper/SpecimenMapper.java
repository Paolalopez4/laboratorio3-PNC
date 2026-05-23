package org.lab3pnc.el_nuevo_censo_de_hyrule.common.mapper;

import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.CreateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.request.UpdateSpecimenRequest;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.response.PageableResponse;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.dto.response.SpecimenResponse;
import org.lab3pnc.el_nuevo_censo_de_hyrule.domain.entities.Specimen;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SpecimenMapper {

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public SpecimenResponse toDto(Specimen specimen) {
        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }

    public Page<SpecimenResponse> toDto(Page<Specimen> page) {
        return page == null ? Page.empty() : page.map(this::toDto);
    }

    public PageableResponse<SpecimenResponse> toPageableResponse(Page<SpecimenResponse> page) {
        if (page == null) {
            return PageableResponse.<SpecimenResponse>builder()
                    .content(java.util.Collections.emptyList())
                    .page(0)
                    .size(0)
                    .totalElements(0L)
                    .totalPages(0)
                    .last(true)
                    .build();
        }
        return PageableResponse.<SpecimenResponse>builder()
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
