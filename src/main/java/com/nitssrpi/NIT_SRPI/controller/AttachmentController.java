package com.nitssrpi.NIT_SRPI.controller;

import com.nitssrpi.NIT_SRPI.service.FileService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("attachments")
@RequiredArgsConstructor
public class AttachmentController {

    private final FileService fileService;
//    final final Att

//    @GetMapping("/template/{fileName}")
    // 1. Flutter chama isso para baixar o modelo em branco
//    public ResponseEntity<Resource> getTemplate(@PathVariable String fileName){
//        Resource resource = file
//
//    }

}
