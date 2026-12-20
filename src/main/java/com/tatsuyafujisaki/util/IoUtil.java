package com.tatsuyafujisaki.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class IoUtil {
    private IoUtil() {}

    public static String readTextFile(String fileName) {
        try (var inputStream = IoUtil.class.getResourceAsStream(fileName)) {
            return inputStream != null ?
                    new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).strip() :
                    "";
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return "";
        }
    }
}
