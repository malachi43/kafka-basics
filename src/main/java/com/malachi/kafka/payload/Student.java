package com.malachi.kafka.payload;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Student {
    private Integer id;
    private String firstname;
    private String lastname;
}
