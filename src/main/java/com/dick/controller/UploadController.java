package com.dick.controller;

import com.dick.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.channels.MulticastChannel;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @PostMapping("/upload")
    //MultipartFile可以接受到前端传过来的文件
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收参数: {},{},{}",name,age,file);
        //获取原始文件名
        String originalFilename = file.getOriginalFilename();
        //新的文件名
        String extention = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + "." + extention;
        //保存文件
        file.transferTo(new File("/Users/jinyongqingyang/Desktop/CS_learn/java_learn/javaweb/web-ai-project02/" + newFileName));
        return Result.success();
    }
}
//文件能接受到但不会保存，放在临时存储区域后自动删除
/*
*可以写在service层
* */