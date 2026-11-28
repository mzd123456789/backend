package com.agrofores.paltform.location.service.interfaces;

import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.entity.Country;

import java.util.List;
import java.util.UUID;

public interface CountryService {

    public List<CountryResponse> getAllCountries();
    public CountryResponse getCountryById(UUID id);
    public CountryResponse updateCountry(UUID id, CountryRequest country);
    public CountryResponse createCountry(CountryRequest country);
    public UUID deleteCountry(UUID id);
}
