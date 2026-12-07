package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.BeerCSVRecord;

import java.io.File;
import java.util.List;


public interface BeerCSVService {
    List<BeerCSVRecord> convertCSV(File csvFile);
}
