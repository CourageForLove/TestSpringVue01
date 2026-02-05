package com.ChIoe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class EchartsController {
    @GetMapping("/line")
    public Map line(){
        List<String> names = new ArrayList<>();
        names.add("秋怡");
        names.add("秀英");
        names.add("嘉晓");
        names.add("艺琦");
        List<Integer> scores = new ArrayList<>();
        scores.add(100);
        scores.add(66);
        scores.add(81);
        scores.add(87);
        Map<String,List> map = new HashMap<>();
        map.put("names",names);
        map.put("scores",scores);
        return map;
    }
}
