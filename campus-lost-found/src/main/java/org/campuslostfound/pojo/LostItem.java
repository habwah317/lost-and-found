package org.campuslostfound.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class LostItem {
        private Integer id;
        private String itemCategory;
        private String imageUrl;
        private LocalDateTime lostTime;
        private String lostLocation;
        private String description;
        private String contact;
        private String phone;
        private String status;
        private String recoveredBy;
        private LocalDateTime recoveredTime;
        private LocalDateTime createTime;
}
