package com.ai.SpringAiDemo.Service;

import org.springframework.ai.image.ImageResponse;

public interface ImageService {

    ImageResponse generateImages(String prompt, String quality, int n, int width, int height);

}


