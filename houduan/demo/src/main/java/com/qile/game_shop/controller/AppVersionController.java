package com.qile.game_shop.controller;

import com.qile.game_shop.domain.AppInfo;
import com.qile.game_shop.domain.AppVersion;
import com.qile.game_shop.service.AppVersionService;
import com.qile.game_shop.vo.ResultVo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/version")
public class AppVersionController {

    @Value("${upload.apk-path}")
    String uploadPath;

    @Autowired
    AppVersionService appVersionService;

    @PostMapping
    public ResultVo add(AppVersion appVersion, MultipartFile apkFile){
        if(apkFile!=null && !apkFile.isEmpty()){
            //说明前端传了文件
            String originalFilename = apkFile.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            //不超过10M
            if(apkFile.getSize() > 1024*1024*10){

                return ResultVo.error("文件过大，请不要超过10M");

            } else if(
                    suffix.equalsIgnoreCase(".apk")

            ){
                //上传文件
                File savePath =new File(uploadPath);

                if(!savePath.exists()){
                    savePath.mkdirs();
                }
                //文件起新名字
                String newName= UUID.randomUUID().toString().replace("-","");
                File saveFile = new File(uploadPath+newName+suffix);
                try{
                    apkFile.transferTo(saveFile);

                    //文件已经上传成功
                    appVersion.setDownloadlink(newName+suffix);

                    //保存到数据库
                    appVersion.setCreationdate(new Date());
                    appVersion.setPublishstatus(3L);

                    appVersionService.save(appVersion);
                    return ResultVo.success("添加成功",null);




                }catch (IOException e){
                    throw new RuntimeException("文件上传过程异常");
                }




            }else{
                return ResultVo.error("文件格式不对，必须是图片");
            }
        }else{
            return ResultVo.error("apk文件必传");
        }
    }

}
