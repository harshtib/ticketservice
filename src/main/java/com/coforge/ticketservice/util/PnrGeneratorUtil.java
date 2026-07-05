package com.coforge.ticketservice.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PnrGeneratorUtil {

    public String generatePNR() {

        Random random = new Random();

        int number = 100000 + random.nextInt(900000);

        return "PNR" + number;
    }
}