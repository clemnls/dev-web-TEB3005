package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import com.spring.henallux.app.dataAccess.repository.CountryRepository;
import com.spring.henallux.app.dataAccess.repository.LocalityRepository;
import com.spring.henallux.app.exception.CountryNotFoundException;
import com.spring.henallux.app.model.Locality;
import org.springframework.stereotype.Repository;

@Repository
public class LocalityDAO implements LocalityDataAccess {

    private final LocalityRepository localityRepository;
    private final CountryRepository countryRepository;

    public LocalityDAO(LocalityRepository localityRepository,
                       CountryRepository countryRepository) {
        this.localityRepository = localityRepository;
        this.countryRepository = countryRepository;
    }

    /**
     * Finds an existing locality matching the given postal code, name, and country,
     * or creates and saves it when no exists.*
     * @param locality the locality data used to search
     * @return the existing or newly created locality
     * @throws CountryNotFoundException if the country associated with the locality cannot be found in the repository
     */
    @Override
    public LocalityEntity findOrCreate(Locality locality) {
        String countryName = locality.getCountry().getName();

        CountryEntity countryEntity = countryRepository.findByName(countryName);
        if (countryEntity == null) {
            throw new CountryNotFoundException(countryName);
        }

        LocalityEntity localityEntity = localityRepository.findByPostalCodeAndNameAndCountryName(
                locality.getPostalCode(), locality.getName(), countryName);
        if (localityEntity == null) {
            localityEntity = new LocalityEntity(
                    locality.getPostalCode(), locality.getName(), countryEntity);
            localityEntity = localityRepository.save(localityEntity);
        }
        return localityEntity;
    }
}
