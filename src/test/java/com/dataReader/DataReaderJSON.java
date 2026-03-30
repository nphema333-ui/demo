package com.dataReader;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReaderJSON {
	
	public List<HashMap<String, String>> getJsonDataToMap(String file) throws IOException {
		  String jsonContent = Files.readString(Paths.get(file), StandardCharsets.UTF_8);
	      ObjectMapper mapper = new ObjectMapper();
	      List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
	      return data;
	  }
	
	
}
