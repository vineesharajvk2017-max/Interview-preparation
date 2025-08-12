package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.security.Key;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
public class DemoApplication {
    echo "# Interview-preparation" >> README.md
    git init
    git add README.md
    git commit -m "first commit"
    git branch -M main
    git remote add origin https://github.com/vineesharajvk2017-max/Interview-preparation.git
    git push -u origin main
	public static void main(String[] args) {

        SpringApplication.run(DemoApplication.class, args);
        Map<String,Integer> input=new ConcurrentHashMap<>();
        input.put("vk",1);
        input.put("vineesha",2);
        input.put("pooja",3);
        input.put("sree",5);
        input.put("neen",6);
        input.put("anu",1);
        System.out.println("hi"+input);
        for(Integer out: input.values()){

            List<Integer> output=new ArrayList<>();
            output.add(out);
            System.out.println(output.stream().toList());

        }
	}

}
