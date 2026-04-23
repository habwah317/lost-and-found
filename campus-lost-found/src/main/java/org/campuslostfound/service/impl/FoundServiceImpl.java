package org.campuslostfound.service.impl;

import org.campuslostfound.mapper.FoundItemMapper;
import org.campuslostfound.pojo.FoundItem;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.FoundService;
import org.campuslostfound.utils.DesensitizeUtil;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FoundServiceImpl implements FoundService {

    private final FoundItemMapper foundItemMapper;

    public FoundServiceImpl(FoundItemMapper foundItemMapper) {
        this.foundItemMapper = foundItemMapper;
    }

    @Override
    public void add(FoundItem item, User user) {
        item.setPhone(user.getPhone());
        foundItemMapper.insert(item);
    }

    @Override
    public List<FoundItem> list(String category, String location, LocalDateTime startTime, LocalDateTime endTime, String status) {
        List<FoundItem> list = foundItemMapper.listByCondition(category, location, startTime, endTime, status);
        // 手机号脱敏
        list.forEach(i -> i.setPhone(DesensitizeUtil.phone(i.getPhone())));
        return list;
    }

    @Override
    public FoundItem detail(Integer id) {
        FoundItem item = foundItemMapper.selectById(id);
        item.setPhone(DesensitizeUtil.phone(item.getPhone()));
        return item;
    }

    public void switchFoundStatus(Integer id, User user) {
        FoundItem item = foundItemMapper.selectById(id);
        String currentStatus = item.getStatus();

        String targetStatus;
        LocalDateTime operateTime = null;
        String operateUser = null;

        if ("未认领".equals(currentStatus)) {
            targetStatus = "已认领";
            operateTime = LocalDateTime.now();
            operateUser = user.getName();
        } else {
            targetStatus = "未认领";
            operateTime = null;
            operateUser = null;
        }

        foundItemMapper.updateFoundStatus(id, targetStatus, operateUser, operateTime);
    }
}