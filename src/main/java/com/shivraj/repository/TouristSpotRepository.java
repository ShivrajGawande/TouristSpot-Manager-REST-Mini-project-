package com.shivraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivraj.entity.TouristSpot;

public interface TouristSpotRepository extends  JpaRepository<TouristSpot,Integer> {
	
	List<TouristSpot> findByCityIgnoreCase(String city);
    List<TouristSpot> findByTypeIgnoreCase(String type);
    List<TouristSpot> findByRatingGreaterThanEqual(Double minRating);

}
