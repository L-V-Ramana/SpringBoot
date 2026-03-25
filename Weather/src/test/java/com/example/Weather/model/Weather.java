package com.example.Weather.model;

import lombok.val;
import net.minidev.json.JSONObject;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@RestController

public class Weather {




        StringBuilder stringBuilder = new StringBuilder();
        String s1;

        @PostMapping("/weather")

        public String getWeather(String city) {
            try {
                String api = "fc933168b3b031a0eff80d9042d8ff41";

                String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + api;

                CloseableHttpClient httpClient = HttpClients.createDefault();
                HttpGet httpget = new HttpGet(url);
                CloseableHttpResponse httpresponse = httpClient.execute(httpget);
            //    System.out.println(httpresponse.getEntity().getContent().toString());

                JSONObject json = new JSONObject((Map<String, ?>) httpresponse);
                if (json.containsKey("main")) {
                    Map main = (Map) json.get("main");
                    JSONObject json1   = new JSONObject(main);
                    if (json1.containsKey("temp"))
                    {

                        s1 = json1.get("temp").toString();
                        System.out.println(s1);
                     }

                }
                Scanner scan = new Scanner(httpresponse.getEntity().getContent());
//                while (scan.hasNext()) {
//                    String s = scan.nextLine();
//                    System.out.println(s);
//                    stringBuilder.append(s);
//                }


            } catch (Exception e) {
                e.printStackTrace();
            }

            return s1;
        }



}


