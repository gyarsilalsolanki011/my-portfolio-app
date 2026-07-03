package com.gyarsilalsolanki011.portfolio.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Projects {
    private String title;
    private String description;
    private String imageUrl;
    private String projectUrl;
}
