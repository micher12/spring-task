package com.back.back.utils;

import java.util.UUID;

public class Painel {

    public static String generateRandomUUID() {
        return UUID.randomUUID().toString().split("-")[0];
    }

}
