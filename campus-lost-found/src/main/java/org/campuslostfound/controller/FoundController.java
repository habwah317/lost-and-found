package org.campuslostfound.controller;

import org.campuslostfound.pojo.FoundItem;
import org.campuslostfound.pojo.Result;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.FoundService;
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
@RequestMapping("/api/found")
public class FoundController {

    private final FoundService foundService;
    private final AiClassificationUtil aiClassificationUtil;

    public FoundController(FoundService foundService, AiClassificationUtil aiClassificationUtil) {
        this.foundService = foundService;
        this.aiClassificationUtil = aiClassificationUtil;
    }

    /**
     * 发布招领
     */
    @PostMapping("/add")
    public Result add(MultipartFile file,
                      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime foundTime,
                      String foundLocation,
                      String description,
                      String contact,
                      HttpServletRequest request) {
        try {
            // AI识别分类
            String category = aiClassificationUtil.getImageCategory(file);
            // 上传文件
            String imageUrl = FileUtils.uploadImage(file);
            // 获取当前登录用户
            User loginUser = UserContextUtil.getCurrentUser(request);

            FoundItem item = new FoundItem();
            item.setItemCategory(category);
            item.setImageUrl(imageUrl);
            item.setFoundTime(foundTime);
            item.setFoundLocation(foundLocation);
            item.setDescription(description);
            item.setContact(contact);

            foundService.add(item, loginUser);
            return Result.success("招领发布成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("发布失败：" + e.getMessage());
        }
    }

    /**
     * 招领列表（多条件筛选）
     */
    @GetMapping("/list")
    public Result list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime,
            @RequestParam(required = false) String status
    ) {
        List<FoundItem> list = foundService.list(category, location, startTime, endTime, status);
        return Result.success(list);
    }

    /**
     * 招领详情
     */
    @GetMapping("/detail/{id}")
    public Result detail(@PathVariable Integer id) {
        FoundItem item = foundService.detail(id);
        return Result.success(item);
    }

    /**
     * 修改状态为已认领
     */
    @PostMapping("/updateStatus")
    public Result updateFoundStatus(@RequestBody FoundItem foundItem, HttpServletRequest request) {
        User loginUser = UserContextUtil.getCurrentUser(request);
        if (loginUser == null) {
            return Result.error("请先登录");
        }
        foundService.switchFoundStatus(foundItem.getId(), loginUser);
        return Result.success("状态更新成功");
    }
}