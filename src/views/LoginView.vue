<template>
  
    <div>
      <el-dialog
    title="欢迎登陆系统"
    :visible.sync="dialogVisible"
    :show-close="false"
    :close-on-press-escape="false"
    :close-on-click-modal="false"
    width="60%"
    >
   
    <el-form ref="form" :model="form" label-width="80px">
    <el-form-item label="账号">
      <el-input v-model="form.username"></el-input>
    </el-form-item>
    <el-form-item label="密码">
      <el-input type="password" v-model="form.password"></el-input>
    </el-form-item>
    <el-form-item label="账户类型">
      <el-radio-group v-model="form.userType">
        <el-radio label="admin">管理员</el-radio>
        <el-radio label="dev">开发者</el-radio>
      </el-radio-group>
    </el-form-item>
     <el-form-item>
      <el-button type="primary" @click="onSubmit">登录</el-button>
      <el-button>取消</el-button>
    </el-form-item>
    </el-form>
  </el-dialog>
  
  
  
  
   
  
    </div>
  
  </template>
  
  <script>
  import { loginApi } from '@/api/app.js'
  
  export default {
    name: 'LoginView',
  data(){
    return{
      dialogVisible: true,
      form:{
        username:'test001',
        password:'123456',
        userType:'dev'
      }
    }
  },
  methods:{
    onSubmit(){
      // this.$router.push("/appInfo")
      loginApi(this.form).then(res=>{
        console.log(res);
        
          this.$message.success(res.mess)

          //把后端的token保存起来
          sessionStorage.setItem("token",res.data)
          sessionStorage.setItem("username",this.form.username)
          this.$router.push("/appInfo")
        
      })
    }
  }
  
  }
  </script>
  