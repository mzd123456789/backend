package com.agrofores.paltform.location.service.interfaces;


import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.dto.LocationRequest;
import com.agrofores.paltform.location.model.dto.LocationResponse;
import com.agrofores.paltform.location.model.entity.Country;

import java.util.List;
import java.util.UUID;

public interface LocationService {

    public List<LocationResponse> getAllLocations();
    public LocationResponse getLocationById(UUID id);
    public LocationResponse updateLocation(UUID id, LocationRequest country);
    public LocationResponse createLocation(LocationRequest country);
    public UUID deleteLocation(UUID id);
}

