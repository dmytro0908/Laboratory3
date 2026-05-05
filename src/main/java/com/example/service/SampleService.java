package com.example.service;

import com.example.model.SampleModel;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleService {

    private static final String FILE_PATH = "src/main/resources/data.json";
    private ObjectMapper mapper = new ObjectMapper();

    public List<SampleModel> getAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return Arrays.asList(mapper.readValue(file, SampleModel[].class));
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveAll(List<SampleModel> list) {
        try {
            mapper.writeValue(new File(FILE_PATH), list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void add(SampleModel sample) {
        List<SampleModel> list = getAll();
        list.add(sample);
        saveAll(list);
    }

    public void update(SampleModel updated) {
        List<SampleModel> list = getAll();
        for (SampleModel s : list) {
            if (s.getId() == updated.getId()) {
                s.setName(updated.getName());
            }
        }
        saveAll(list);
    }

    public void delete(int id) {
        List<SampleModel> list = getAll();
        list.removeIf(s -> s.getId() == id);
        saveAll(list);
    }
}