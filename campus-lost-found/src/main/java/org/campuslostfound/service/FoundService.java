package org.campuslostfound.service;

import org.campuslostfound.pojo.FoundItem;
import org.campuslostfound.pojo.User;
import java.time.LocalDateTime;
import java.util.List;

public interface FoundService {
    // 添加招领
    void add(FoundItem item, User user);

    // 查询列表 → 全部改为 LocalDateTime
    List<FoundItem> list(String category, String location, LocalDateTime startTime, LocalDateTime endTime, String status);

    // 查询详情
    FoundItem detail(Integer id);

    // 修改状态
    public void switchFoundStatus(Integer id, User user);
}