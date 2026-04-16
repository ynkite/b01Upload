package com.example.b01.dto.upload;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data // get set 접근이 가능하도록 하는 어노테이션
public class UploadFileDTO {
    private List<MultipartFile> files;
}
