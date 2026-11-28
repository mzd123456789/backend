package com.agrofores.paltform.location.repository;

import com.agrofores.paltform.location.model.entity.Country;
import com.agrofores.paltform.user.model.data.UserRole;
import com.agrofores.paltform.user.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryRepository extends JpaRepository<Country, UUID> {

}
