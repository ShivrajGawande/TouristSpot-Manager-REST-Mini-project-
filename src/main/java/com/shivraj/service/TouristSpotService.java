package com.shivraj.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.shivraj.dto.TouristSpotDTO;

public interface TouristSpotService {
	
    public TouristSpotDTO createSpot(TouristSpotDTO spot);

    public TouristSpotDTO getById(Integer id);

    public List<TouristSpotDTO> getAll();

    public TouristSpotDTO updateSpot(Integer id, TouristSpotDTO updatedSpot);

    public void deleteSpot(Integer id);

    public List<TouristSpotDTO> findByCity(String city);

    public List<TouristSpotDTO> findByType(String type);

    public List<TouristSpotDTO> findByRating(Double minRating);


}
