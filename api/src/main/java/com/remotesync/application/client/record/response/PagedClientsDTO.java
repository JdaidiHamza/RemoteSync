package com.remotesync.application.client.record.response;

import com.remotesync.domain.client.projection.ClientListProjection;

import java.util.List;

public record PagedClientsDTO(
        List<ClientListProjection> clients,
        Integer totalPages,
        Long totalElements,
        Integer currentPage,
        Integer pageSize
) {
}
