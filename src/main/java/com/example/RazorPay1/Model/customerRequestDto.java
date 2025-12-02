package com.example.RazorPay1.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class customerRequestDto
{
        private String name;
        private String email;
        private String contact;
        @JsonProperty("fail_existing")
        private String failExisting;
        private String gstin;
        private Map<String, String> notes;
}
