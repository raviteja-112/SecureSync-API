package com.example.demo.pojo;


import java.util.List;

import lombok.Data;

@Data
public class QuoteResponse {
    private List<Quote> quotes;
    private int total;
    private int skip;
    private int limit;
    
}