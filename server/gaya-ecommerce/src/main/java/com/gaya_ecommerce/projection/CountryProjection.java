package com.gaya_ecommerce.projection;

import com.gaya_ecommerce.entity.Country;
import com.gaya_ecommerce.entity.State;
import org.springframework.data.rest.core.config.Projection;

import java.util.List;

@Projection(name = "withStates", types = Country.class)
public interface CountryProjection {

    int getId();

    String getCode();

    String getName();

    List<State> getStates();
}