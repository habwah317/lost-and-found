package org.campuslostfound.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoundItem {
    private Integer id;
    private String itemCategory;
    private String imageUrl;
    private LocalDateTime foundTime;
    private String foundLocation;
    private String description;
    private String contact;
    private String phone;
    private String status;
    private String claimedBy;
    private LocalDateTime claimedTime;
    private LocalDateTime createTime;
}
