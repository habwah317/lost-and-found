package org.campuslostfound.service;

import org.campuslostfound.pojo.LostItem;
import org.campuslostfound.pojo.User;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface LostService {
    void add(LostItem item, User user);

    List<LostItem> list(String category, String location, LocalDateTime startTime, LocalDateTime endTime, String status);

    LostItem detail(Integer id);

    public void switchLostStatus(Integer id, User user);
}