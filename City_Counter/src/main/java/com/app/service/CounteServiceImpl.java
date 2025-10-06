package com.app.service;


import java.util.List;
import java.util.Map;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class CounteServiceImpl implements CounterService {
	
	private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "https://samples.openweathermap.org/data/2.5/box/city?bbox=12,32,15,37,10&appid=b6907d289e10d714a6e88b30761fae22";

    @Cacheable("cityList")
    public List<Map<String, Object>> fetchCityData() {
        ResponseEntity<Map> response = restTemplate.getForEntity(API_URL, Map.class);
        if (response.getBody() == null || !response.getBody().containsKey("list")) {
            throw new RestClientException("Invalid response from API");
        }
        return (List<Map<String, Object>>) response.getBody().get("list");
    }

	@Override
	public int countCitiesByLetter(String letter) {
		
        List<Map<String, Object>> cities = fetchCityData();
        long count = cities.stream()
                .map(c -> c.get("name").toString())
                .filter(name -> name.toLowerCase().startsWith(letter.toLowerCase()))
                .count();

        return (int)count;
	}
	

}
