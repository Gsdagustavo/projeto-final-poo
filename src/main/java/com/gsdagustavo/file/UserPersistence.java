package com.gsdagustavo.file;

import com.gsdagustavo.model.user.User;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class UserPersistence {
    private static final String FILE_PATH = "data/users.dat";

    public static void save(List<User> users) throws IOException {
        final var file = new File(FILE_PATH);
        file.getParentFile().mkdirs();
        try (final var out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new ArrayList<>(users));
        }
    }

    public static List<User> load() throws IOException, ClassNotFoundException {
        final var file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (final var in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) in.readObject();
        }
    }
}
