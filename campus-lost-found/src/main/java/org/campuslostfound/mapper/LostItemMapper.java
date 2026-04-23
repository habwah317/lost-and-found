package org.campuslostfound.mapper;

import org.campuslostfound.pojo.LostItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface LostItemMapper {
    void insert(LostItem item);

    List<LostItem> listByCondition(
            @Param("category") String category,
            @Param("location") String location,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("status") String status
    );

    LostItem selectById(Integer id);


    /**
     * 双向切换失物状态
     * @param id 物品ID
     * @param status 当前状态
     * @param recoveredBy 找回人
     * @param recoveredTime 找回时间
     */
    void updateLostStatus(
            @Param("id") Integer id,
            @Param("status") String status,
            @Param("recoveredBy") String recoveredBy,
            @Param("recoveredTime") LocalDateTime recoveredTime
    );
}