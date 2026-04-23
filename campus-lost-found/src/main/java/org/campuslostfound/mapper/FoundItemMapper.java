package org.campuslostfound.mapper;

import org.campuslostfound.pojo.FoundItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface FoundItemMapper {
    void insert(FoundItem item);

    List<FoundItem> listByCondition(
            @Param("category") String category,
            @Param("location") String location,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("status") String status
    );

    FoundItem selectById(Integer id);

    // 加注解
    void updateFoundStatus(
            @Param("id") Integer id,
            @Param("status") String status,
            @Param("claimedBy") String claimedBy,
            @Param("claimedTime") LocalDateTime claimedTime
    );
}