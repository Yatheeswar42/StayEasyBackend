package com.project.stayeasy.repository;

import com.project.stayeasy.model.Listing;

import java.util.List;

public interface ListingRepositoryCustom {
    List<Listing> searchWithFilters(String search, String roomType, String category, Integer rentMin, Integer rentMax);
    List<Listing> getSuggestions(String query);
}
