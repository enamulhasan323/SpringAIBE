package com.ai.SpringAiDemo.ServiceImpl;

import com.ai.SpringAiDemo.Service.ImageService;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

@Service
public class ImageServiceImpl implements ImageService {

    private final OpenAiImageModel openAiImageModel;
    public ImageServiceImpl(OpenAiImageModel openAiImageModel) {
        this.openAiImageModel = openAiImageModel;
    }


    @Override
    public ImageResponse generateImages(String prompt,String quality,int n,int width,int height) {

//        ImageResponse imageResponse = openAiImageModel.call(
//          new ImagePrompt(prompt)
//        );

        ImageResponse imageResponse = openAiImageModel.call(
                new ImagePrompt(prompt,
                        OpenAiImageOptions.builder()
                                .model("dall-e-2")
                                .N(n)
                                .height(height)
                                .width(width).build())
        );
        return imageResponse;
    }
}
