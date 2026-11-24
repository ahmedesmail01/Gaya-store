package com.gaya_ecommerce.dao;

import com.gaya_ecommerce.entity.Country;
//import com.gaya_ecommerce.projection.CountryProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin("http://localhost:4200")
@RepositoryRestResource(collectionResourceRel = "countries", path = "countries"
//        , excerptProjection = CountryProjection.class
)

public interface CountryRepository extends JpaRepository<Country, Integer> {
}
