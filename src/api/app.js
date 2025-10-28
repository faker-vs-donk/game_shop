import { request } from "@/plugins/axios";

export function getAppInfoPage(data,pageNum) {
    return request({
        url: '/appInfo/page?pageNum='+pageNum,
        method: 'post',
        data: data
        
    })

}
export function getCategoryTree(){
    return request({
        url: '/appCategory/tree',
        method: 'get',     
    })
}

export function validateApkName(apkname,id){
    return request({
        url: '/appInfo/validateApkName',
        method: 'get', 
        params: {
            apkname: apkname || '',  // 确保apkname不为空
            id: id || null  // 将undefined转换为null
        } 
    })
}
//新增或者修改
export function saveOrUpdateApp(data){
    return request({
        url: '/appInfo/add',
        method: 'post',
        data:data     
    })
}


export function getAppWithVersion(appid){
    return request({
        url: '/appInfo/appWithVersion/'+appid,
        method: 'get',    
    })
}

export function addVersion(formData){
    return request({
        url: '/version',
        method: 'post',
        data:formData    
    })
}

export function delApp(id){
    return request({
        url: '/appInfo/'+id,
        method: 'delete',
           
    })
}

export function loginApi(data){
    return request({
        url: '/login',
        method: 'post',
        data:data
           
    })
}
