package com.tatsuyafujisaki.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class IoUtils {
    private IoUtils() {}

    public static String readTextFile(String fileName) {
        try (var inputStream = IoUtils.class.getResourceAsStream(fileName)) {
            return inputStream != null ?
                    new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).strip() :
                    "";
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return "";
        }
    }
}
