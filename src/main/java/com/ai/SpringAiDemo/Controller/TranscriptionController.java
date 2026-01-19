package com.ai.SpringAiDemo.Controller;

import com.ai.SpringAiDemo.Service.AudioTranscribeService;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/transcribe")
public class TranscriptionController {

    private final AudioTranscribeService audioTranscribeService;


    public TranscriptionController(AudioTranscribeService audioTranscribeService){
        this.audioTranscribeService = audioTranscribeService;
    }

    @PostMapping
    public ResponseEntity<String> transcribe(@RequestParam("file")MultipartFile audioFile) throws IOException {
        AudioTranscriptionResponse response =audioTranscribeService.transcribeAudio(audioFile);
        return new ResponseEntity<>(response.getResult().getOutput(), HttpStatus.OK);

    }
}
