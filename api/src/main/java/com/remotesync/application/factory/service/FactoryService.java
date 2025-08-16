package com.remotesync.application.factory.service;

import com.remotesync.application.factory.record.response.FactoryDropDownDTO;
import com.remotesync.application.factory.record.response.RcFactoriesCountDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface FactoryService {
    Long getTotalFactoriesCount();
    List<FactoryDropDownDTO> getRcFactories();
    List<FactoryDropDownDTO> getRcAllFactories();
    List<FactoryDropDownDTO> getRcFactoriesByLabel(String label);

    RcFactoriesCountDTO getRcTotalFactoriesCount();
}
