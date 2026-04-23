package org.campuslostfound.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AiClassificationUtil {

    private final RestTemplate restTemplate;

    //  本地AI接口地址
    private static final String AI_API_URL = "http://localhost:8000/ai/classify/item";

    // 调用本地AI识别图片
    public String getImageCategory(MultipartFile file) {
        try {
            // 1. 构建请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            // 2. 封装图片参数
            MultiValueMap<String, Object> paramMap = new LinkedMultiValueMap<>();
            paramMap.add("file", file.getResource());

            // 3. 调用AI接口
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(paramMap, headers);
            Map<String, Object> result = restTemplate.postForObject(AI_API_URL, requestEntity, Map.class);

            // 4. 解析AI返回结果
            if (result != null && (Integer) result.get("code") == 0) {
                return (String) result.get("data");
            }
        } catch (Exception e) {
            // 调用失败，打印日志，兜底返回"其他"
            e.printStackTrace();
        }

        // 兜底：AI异常/识别失败 → 返回"其他"
        return "其他";
    }
}