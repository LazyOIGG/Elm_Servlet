package ynu.edu.entity;

import lombok.Data;

@Data
public class Food {
    private Integer foodId;
    private String foodName;
    private String foodExplain;
    private String foodImg;
    private Double foodPrice;
    private String remarks;
    private Integer businessId;
}