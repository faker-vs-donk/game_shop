package com.qile.game_shop.controller;

import com.github.pagehelper.PageInfo;
import com.qile.game_shop.domain.AppInfo;
import com.qile.game_shop.service.AppInfoService;
import com.qile.game_shop.vo.ResultVo;
import com.sun.xml.internal.bind.v2.schemagen.xmlschema.Appinfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.smartcardio.TerminalFactory;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/appInfo")
public class AppInfoController {

    @Autowired
    AppInfoService appInfoService;

    @Value("${upload.path}")
    String uploadPath;
    @Value("${upload.apk-path}")
    String uploadApkPath;

    @DeleteMapping("/{id}")
    public ResultVo del(@PathVariable Long id){
        appInfoService.del(id,uploadApkPath);
        return ResultVo.success("删除成功",null);
    }

    //查询app基本信息的同时把该app的版本都返回
    @GetMapping("/appWithVersion/{appid}")
    public ResultVo appWithVersion(@PathVariable Long appid) {
        AppInfo appInfo=appInfoService.getAppWithVersion(appid);
        return ResultVo.success("",appInfo);
    }

    //上传logo图片
    @PostMapping("/uplogo/{id}")
    public ResultVo upLogo(@PathVariable Long id, MultipartFile logo){
        if(logo!=null && !logo.isEmpty()){
            //说明前端传了文件
            String originalFilename = logo.getOriginalFilename();
           String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            //不超过1M
           if(logo.getSize() > 1024*1024){

               return ResultVo.error("文件过大，请不要超过1M");

           } else if(
                   suffix.equalsIgnoreCase(".jpg")||
                           suffix.equalsIgnoreCase(".jpeg")||
                           suffix.equalsIgnoreCase(".gif")||
                           suffix.equalsIgnoreCase(".png")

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
                           logo.transferTo(saveFile);

                        //文件已经上传成功

                        //保存到数据库
                        AppInfo appInfo = appInfoService.getById(id);

                        appInfo.setLogopicpath(newName+suffix);

                        appInfoService.saveOrUpdate(appInfo);

                        return ResultVo.success("上传logo成功",null);

                       }catch (IOException e){
                           throw new RuntimeException("文件上传过程异常");
                       }




           }else{
                return ResultVo.error("文件格式不对，必须是图片");
           }
        }else{
            return ResultVo.error("文件必须传");
        }
    }

    //校验apkname不能重复
    @GetMapping("/validateApkName")
    public ResultVo validateApkName(@RequestParam(required = true)String apkname, @RequestParam(required = false)Long id){
        Boolean flag= appInfoService.validateApkName(apkname,id);
        return ResultVo.success(null,flag);
    }

    //新增修改接口
    @PostMapping("/add")
    public ResultVo add(@RequestBody AppInfo appInfo){
        appInfoService.saveOrUpdate(appInfo);
        return ResultVo.success("操作成功",null);
    }


    @PostMapping("/page")
    public ResultVo page(@RequestBody AppInfo appInfo, @RequestParam(defaultValue = "1") Integer pageNum){

        // 打印接收到的参数
        log.info("分页查询参数：");
        log.info("pageNum: {}", pageNum);
        log.info("AppInfo参数：{}", appInfo);

        // 打印具体字段值
        if(appInfo != null) {
            log.info("softwareName: {}", appInfo.getSoftwarename());
            log.info("apkName: {}", appInfo.getApkname());
            log.info("status: {}", appInfo.getStatus());
            log.info("categoryLevel1: {}", appInfo.getCategorylevel1());
            log.info("categoryLevel2: {}", appInfo.getCategorylevel2());
            log.info("categoryLevel3: {}", appInfo.getCategorylevel3());
        }

        //数据 List total pages
        PageInfo pageInfo= appInfoService.getPage(appInfo,pageNum);



        return ResultVo.success("",pageInfo);

    }
}
