package com.ai.SpringAiDemo.Service;

import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

public interface AudioTranscribeService {

    AudioTranscriptionResponse transcribeAudio(MultipartFile audioFile) throws IOException;

}
