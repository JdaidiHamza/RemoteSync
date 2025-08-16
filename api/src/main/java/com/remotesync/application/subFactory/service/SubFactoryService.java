package com.remotesync.application.subFactory.service;

import com.remotesync.application.globalDTO.GlobalDTO;
import com.remotesync.application.subFactory.record.response.RcSubFactoriesCapacityCountDTO;
import com.remotesync.application.subFactory.record.response.SubFactoryDropDownDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SubFactoryService {
    List<SubFactoryDropDownDTO> getRcSubFactories();

    RcSubFactoriesCapacityCountDTO getRcSubFactoriesTotalCapacity();

    List<SubFactoryDropDownDTO> getRcAllSubFactoriesByFactory(GlobalDTO globalDTO);
}
