package com.qile.game_shop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qile.game_shop.domain.AppInfo;
import com.qile.game_shop.domain.AppVersion;
import com.qile.game_shop.mapper.AppInfoMapper;
import com.qile.game_shop.mapper.AppVersionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.Date;
import java.util.List;

@Service
public class AppInfoService {
    @Autowired
    AppInfoMapper appInfoMapper;

    @Autowired
    AppVersionMapper appVersionMapper;

    public PageInfo getPage(AppInfo appInfo, Integer pageNum) {

        PageHelper.startPage(pageNum,5,"id desc");

    List<AppInfo> list=appInfoMapper.selectBy(appInfo);
        //新加代码
        if (appInfo.getSoftwarename() != null && !appInfo.getSoftwarename().isEmpty()) {
            appInfo.setSoftwarename(appInfo.getSoftwarename().trim());
        }

    if(pageNum<=0){
        throw new RuntimeException("当前页不能小于等于0");
    }

     return new PageInfo(list);
    }

    public void saveOrUpdate(AppInfo appInfo) {
        if(appInfo.getId()==null){
            appInfo.setCreationdate(new Date());
            appInfo.setDownloads(0L);
            appInfo.setStatus(1L);//待审核状态

            //把当前登录者的id保存到这个字段
            //appInfo.setCreatedby();
            appInfoMapper.insert(appInfo);
        }else{
            //修改
            appInfo.setModifydate(new Date());
            appInfoMapper.updateByPrimaryKeySelective(appInfo);

        }
    }

    public Boolean validateApkName(String apkname, Long id) {
        //特殊情况 修改的时候用户没修改apk名称
        if(id!=null){
            AppInfo appInfo1=appInfoMapper.selectByPrimaryKey(id);
            if(appInfo1.getApkname().equals(apkname)){
                return true;
            }
        }

        //普通情况
        AppInfo appInfo =new AppInfo();
        appInfo.setApkname(apkname);

        List<AppInfo> list = appInfoMapper.selectBy(appInfo);
        if(list==null||list.size()==0){
            return true;
        }else {
            return false;
        }

    }

    public AppInfo getById(Long id) {

        return appInfoMapper.selectByPrimaryKey(id);

    }

    public AppInfo getAppWithVersion(Long appid) {
        AppInfo appInfo=appInfoMapper.selectByPrimaryKey(appid);

        appInfo.setVersions(appVersionMapper.selectByAppId(appid));
        return appInfo;
    }
@Transactional(rollbackFor = Exception.class)
    public void del(Long id, String uploadApkPath) {
        //删除该app下的版本信息里的apk文件
        List<AppVersion> appVersions = appVersionMapper.selectByAppId(id);
        for (AppVersion version : appVersions){
            if(version.getDownloadlink()!=null){
                File file = new File(uploadApkPath+version.getDownloadlink());
                if(file.exists()){
                    file.delete();
                }
                appVersionMapper.deleteByPrimaryKey(version.getId());
            }
        }
        AppInfo appInfo=appInfoMapper.selectByPrimaryKey(id);
        if(appInfo.getLogopicpath() != null){
            File logo=new File(uploadApkPath+appInfo.getLogopicpath());
            logo.delete();
        }
        appInfoMapper.deleteByPrimaryKey(id);
    }
}
