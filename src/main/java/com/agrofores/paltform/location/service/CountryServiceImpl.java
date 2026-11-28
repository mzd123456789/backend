package com.agrofores.paltform.location.service;

import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.common.exception.BusinessException;
import com.agrofores.paltform.common.exception.NotFoundException;
import com.agrofores.paltform.location.mapper.CountryMapper;
import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.entity.Country;
import com.agrofores.paltform.location.repository.CountryRepository;
import com.agrofores.paltform.location.service.interfaces.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CountryServiceImpl implements CountryService {

    @Autowired
    private CountryRepository countryRepository;
    @Autowired
    private CountryMapper countryMapper;

    @Override
    public List<CountryResponse> getAllCountries() {
        List<Country> countryList = countryRepository.findAll();
        return countryList.stream().map(country -> countryMapper.toDto(country)).toList();
    }

    @Override
    public CountryResponse getCountryById(UUID id) {
        return countryMapper.toDto(countryRepository.findById(id).orElseThrow(()->new NotFoundException("Country not Found")));
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.COUNTRY,
            description = "Update Country"
    )
    public CountryResponse updateCountry(UUID id, CountryRequest requestCountry) {
        Country country = countryRepository.findById(id).orElseThrow(()->new NotFoundException("Country not Found"));
        return countryMapper.toDto(countryRepository.save(countryMapper.updateEntity(requestCountry,country)));
    }

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.COUNTRY,
            description = "Create new Country"
    )
    public CountryResponse createCountry(CountryRequest country) {
            Country countryEntity = countryMapper.toEntity(country);
        System.out.println(country.getCode());
        return countryMapper.toDto(countryRepository.save(countryEntity));

    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.COUNTRY,
            description = "Delete Country"
    )
    public UUID deleteCountry(UUID id) {
        Country country= countryRepository.findById(id).orElseThrow(()->new NotFoundException("Country not Found"));
        countryRepository.delete(country);
        return country.getId();
    }
}
