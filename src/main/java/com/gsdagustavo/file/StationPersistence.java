package com.gsdagustavo.file;

import com.gsdagustavo.model.station.Station;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StationPersistence {
    private static final String FILE_PATH = "data/stations.dat";

    public static void save(List<Station> stations) throws IOException {
        final var file = new File(FILE_PATH);
        file.getParentFile().mkdirs();
        try (final var out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new ArrayList<>(stations));
        }
    }

    public static List<Station> load() throws IOException, ClassNotFoundException {
        final var file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (final var in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Station>) in.readObject();
        }
    }
}
