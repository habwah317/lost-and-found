package org.campuslostfound.controller;

import org.campuslostfound.pojo.LostItem;
import org.campuslostfound.pojo.Result;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.LostService;
import org.campuslostfound.utils.AiClassificationUtil;
import org.campuslostfound.utils.FileUtils;
import org.campuslostfound.utils.UserContextUtil;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/lost")
public class LostController {

    private final LostService lostService;
    private final AiClassificationUtil aiClassificationUtil;

    public LostController(LostService lostService, AiClassificationUtil aiClassificationUtil) {
        this.lostService = lostService;
        this.aiClassificationUtil = aiClassificationUtil;
    }

    // 发布失物
    @PostMapping("/add")
    public Result add(MultipartFile file,
                      // 改为 LocalDateTime
                      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime lostTime,
                      String lostLocation,
                      String description,
                      String contact,
                      HttpServletRequest request) {
        try {
            String category = aiClassificationUtil.getImageCategory(file);
            String imageUrl = FileUtils.uploadImage(file);
            User loginUser = UserContextUtil.getCurrentUser(request);

            LostItem item = new LostItem();
            item.setItemCategory(category);
            item.setImageUrl(imageUrl);
            item.setLostTime(lostTime);
            item.setLostLocation(lostLocation);
            item.setDescription(description);
            item.setContact(contact);

            lostService.add(item, loginUser);
            return Result.success("失物发布成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("发布失败");
        }
    }

    // 列表接口（参数改为 LocalDateTime）
    @GetMapping("/list")
    public Result list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime,
            @RequestParam(required = false) String status
    ) {
        List<LostItem> list = lostService.list(category, location, startTime, endTime, status);
        return Result.success(list);
    }

    // 详情
    @GetMapping("/detail/{id}")
    public Result detail(@PathVariable Integer id) {
        LostItem item = lostService.detail(id);
        return Result.success(item);
    }

    // 修改状态
    @PostMapping("/updateStatus")
    public Result updateLostStatus(@RequestBody LostItem lostItem, HttpServletRequest request) {
        // 获取当前登录用户
        User loginUser = UserContextUtil.getCurrentUser(request);
        if (loginUser == null) {
            return Result.error("请先登录");
        }
        // 调用Service，传入用户对象
        lostService.switchLostStatus(lostItem.getId(), loginUser);
        return Result.success("状态更新成功");
    }
}