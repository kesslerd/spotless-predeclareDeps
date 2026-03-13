package com.example.cmd;

import com.example.service.GreetingService;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: cmd <text>");
            System.exit(1);
        }

        String input = String.join(" ", args);
        GreetingService service = new GreetingService();
        System.out.println(service.greet(input));
    }
}
