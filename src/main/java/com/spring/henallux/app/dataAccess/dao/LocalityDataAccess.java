package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import com.spring.henallux.app.model.Locality;

public interface LocalityDataAccess {
    LocalityEntity findOrCreate(Locality locality);
}
