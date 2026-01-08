package com.demo.sbs.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SportsApiResponse {

    private String status;
    private String msg;
    private String err;
    private List<SportData> data;

    @Getter @Setter
    public static class SportData {
        private String sport_id;
        private String sport_code;
        private String sport_name;
    }
}

