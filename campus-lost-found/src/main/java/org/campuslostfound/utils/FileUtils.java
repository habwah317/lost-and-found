package org.campuslostfound.utils;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class FileUtils {

    public static final String BASE_PATH = System.getProperty("user.dir") + "/images/";

    public static String uploadImage(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.matches("^.+\\.(jpg|png|jpeg)$")) {
            throw new IllegalArgumentException("图片格式错误，仅支持jpg、png、jpeg");
        }

        File dir = new File(BASE_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String time = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String uuid = UUID.randomUUID().toString().replace("-", "");
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = time + uuid + suffix;

        File destFile = new File(BASE_PATH + fileName);
        file.transferTo(destFile);

        // 返回标准路径 /images/xxx（SpringBoot默认访问static下资源）
        return "/images/" + fileName;
    }
}