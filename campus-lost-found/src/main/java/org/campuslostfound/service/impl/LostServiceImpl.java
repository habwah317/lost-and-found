package org.campuslostfound.service.impl;

import org.campuslostfound.mapper.LostItemMapper;
import org.campuslostfound.pojo.LostItem;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.LostService;
import org.campuslostfound.utils.DesensitizeUtil;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LostServiceImpl implements LostService {
    private final LostItemMapper lostItemMapper;

    public LostServiceImpl(LostItemMapper lostItemMapper) {
        this.lostItemMapper = lostItemMapper;
    }

    @Override
    public void add(LostItem item, User user) {
        item.setPhone(user.getPhone());
        lostItemMapper.insert(item);
    }

    // 已使用 LocalDateTime
    @Override
    public List<LostItem> list(String category, String location, LocalDateTime startTime, LocalDateTime endTime, String status) {
        List<LostItem> list = lostItemMapper.listByCondition(category, location, startTime, endTime, status);
        list.forEach(i -> i.setPhone(DesensitizeUtil.phone(i.getPhone())));
        return list;
    }

    @Override
    public LostItem detail(Integer id) {
        LostItem item = lostItemMapper.selectById(id);
        item.setPhone(DesensitizeUtil.phone(item.getPhone()));
        return item;
    }

    public void switchLostStatus(Integer id, User user) {
        LostItem item = lostItemMapper.selectById(id);
        String currentStatus = item.getStatus();
        // 🔴 加这一行，立刻知道问题所在
        System.out.println("🔍 当前登录用户对象：" + user);
        System.out.println("🔍 用户的name字段值：" + user.getName());

        String targetStatus;
        LocalDateTime operateTime = null;
        String operateUser = null;

        // 状态切换（核心逻辑在Service，XML不处理）
        if ("未找回".equals(currentStatus)) {
            targetStatus = "已找回";
            operateTime = LocalDateTime.now();
            operateUser = user.getName();
        } else {
            targetStatus = "未找回";
            operateTime = null;
            operateUser = null;
        }

        // 直接传最终值给XML
        lostItemMapper.updateLostStatus(id, targetStatus, operateUser, operateTime);
    }
}