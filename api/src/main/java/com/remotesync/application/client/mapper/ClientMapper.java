package com.remotesync.application.client.mapper;

import com.remotesync.application.client.record.response.ClientDTO;
import com.remotesync.application.client.record.response.ClientDropDownDTO;
import com.remotesync.domain.client.model.Client;
import com.remotesync.domain.client.projection.ClientListProjection;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toClientDTO(Client client);
    ClientDropDownDTO toClientDropDownDTO(ClientListProjection clientListProjection);
    ClientDropDownDTO toClientDropDownDTO(Client client);

}
