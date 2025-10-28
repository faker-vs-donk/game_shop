<template>
    <transition name="fade">
    <div class="about">
        <el-form :inline="true" :model="formInline" class="demo-form-inline">
            <el-form-item label="软件名称">
                <el-input v-model="formInline.softwarename" placeholder="软件名称"></el-input>
            </el-form-item>
            <el-form-item label="apk名称">
                <el-input v-model="formInline.apkname" placeholder="apk名称"></el-input>
            </el-form-item>

            <el-form-item label="一级分类">
    <el-select @change="getLevel2()" v-model="formInline.categorylevel1" placeholder="请选择一级分类">
      <el-option label="请选择一级分类" value=""></el-option>
      <el-option v-for="c1 in level1" :key="c1.id" :label="c1.categoryname" :value="c1.id"></el-option>
    </el-select>
  </el-form-item>

  <el-form-item label="二级分类">
    <el-select @change="getLevel3()" v-model="formInline.categorylevel2" placeholder="请选择二级分类">
      <el-option label="请选择二级分类" value=""></el-option>
      <el-option v-for="c2 in level2" :key="c2.id" :label="c2.categoryname" :value="c2.id"></el-option>
    </el-select>
  </el-form-item>

  <el-form-item label="三级分类">
    <el-select v-model="formInline.categorylevel3" placeholder="请选择三级分类">
      <el-option label="请选择三级分类" value=""></el-option>
      <el-option v-for="c3 in level3" :key="c3.id" :label="c3.categoryname" :value="c3.id"></el-option>
    </el-select>
  </el-form-item>

            <el-form-item>
                <el-button type="primary" @click="onSubmit">查询</el-button>
                <el-button type="primary" @click="onadd">新增</el-button>
            </el-form-item>
        </el-form>

        <el-table
                :data="tableData"
                style="width: 100%">
            <el-table-column
                    prop="softwarename"
                    label="软件名称">
            </el-table-column>

            <el-table-column
                    prop="apkname"
                    label="apk名称">
            </el-table-column>

            <el-table-column
                    label="logo图片">

                <template slot-scope="scope">
                    <img :src="baseURL+'/'+scope.row.logopicpath" alt="" style="width: 50px;height: 50px;">
                </template>
            </el-table-column>

            <el-table-column
                    label="分类">
                <template slot-scope="scope">
                    {{ scope.row.level1Name }}->{{ scope.row.level2Name }}->{{ scope.row.level3Name }}
                </template>
            </el-table-column>

            <el-table-column
                    label="状态">
                <template slot-scope="scope">
                    {{ scope.row.status==1? '待审核': scope.row.status==2? '审核通过':scope.row.status==3? '审核不通过': scope.row.status==4? '已上架':scope.row.status==5? '已下架':''}}
                </template>
            </el-table-column>

            <el-table-column
                    label="操作">
                <template slot-scope="scope">

                    <el-dropdown>
                    <el-button type="primary">
                        更多操作<i class="el-icon-arrow-down el-icon--right"></i>
                    </el-button>
                    <el-dropdown-menu slot="dropdown">
                        <el-dropdown-item @click.native="toUpdate(scope.row)">修改</el-dropdown-item>
                        <el-dropdown-item @click.native="toAddVersion(scope.row.id)">添加版本</el-dropdown-item>
                        <el-dropdown-item @click.native="toDel(scope.row.id)">删除</el-dropdown-item>
                    </el-dropdown-menu>
                    </el-dropdown>

                    <el-button size="mini" type="primary">修改</el-button>
                    <el-upload
  class="upload-demo"
  name="logo"
  :headers="headerObj"
  :before-upload="beforeUpload"
  accept="image/*"
  :show-file-list="false"
  :file-list="fileList"
  :on-success="uploadSuccess"
  :action="baseURL+'/appInfo/uplogo/'+scope.row.id"
  :limit="1">
  <el-button size="small" type="warning">点击上传</el-button>
  
</el-upload>
                   
                </template>
            </el-table-column>

        </el-table>


        <el-pagination
                background

                :current-page="pageNum"
                :page-size="5"
                @current-change="changePageNum"
                :page-count="pages"
                layout="prev, pager, next"
                :total="total">
        </el-pagination>

        <el-dialog
                title="新增/修改"
                    :visible.sync="dialogVisible"
                    :destroy-on-close="true"
                        width="60%">
                            <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="demo-ruleForm">

                                <el-row>
                                <el-col :span="8">
                                    <el-form-item label="软件名称" prop="softwarename">
                            <el-input v-model="ruleForm.softwarename"></el-input>
                            </el-form-item>
                                </el-col>
                                <el-col :span="8">
                                    <el-form-item label="apk名称" prop="apkname">
                            <el-input v-model="ruleForm.apkname"></el-input>
                            </el-form-item>
                                </el-col>
                                <el-col :span="8">
                                    <el-form-item label="" prop="flatformid">
                            <el-select v-model="ruleForm.flatformid" placeholder="请选择所属平台">
                                <el-option label="手机" :value="1"></el-option>
                                <el-option label="平板" :value="2"></el-option>
                                <el-option label="通用" :value="3"></el-option>
                            </el-select>
                            </el-form-item>
                                </el-col>
                                </el-row>
                                <el-row>
                                <el-col :span="8">
                                    <el-form-item label="一级分类">
    <el-select @change="getLevel22()" v-model="ruleForm.categorylevel1" placeholder="请选择一级分类">
      <el-option label="请选择一级分类" value=""></el-option>
      <el-option v-for="c1 in addlevel1" :key="c1.id" :label="c1.categoryname" :value="c1.id"></el-option>
    </el-select>
  </el-form-item>
                                </el-col>
                                <el-col :span="8">
                                    <el-form-item label="二级分类">
    <el-select @change="getLevel33()" v-model="ruleForm.categorylevel2" placeholder="请选择二级分类">
      <el-option label="请选择二级分类" value=""></el-option>
      <el-option v-for="c2 in addlevel2" :key="c2.id" :label="c2.categoryname" :value="c2.id"></el-option>
    </el-select>
  </el-form-item>
                                </el-col>
                                <el-col :span="8">
                                    <el-form-item label="三级分类">
    <el-select v-model="ruleForm.categorylevel3" placeholder="请选择三级分类">
      <el-option label="请选择三级分类" value=""></el-option>
      <el-option v-for="c3 in addlevel3" :key="c3.id" :label="c3.categoryname" :value="c3.id"></el-option>
    </el-select>
  </el-form-item>
                                </el-col>
                                </el-row>
                                <el-row>
                                <el-col :span="16">
                                    <el-form-item label="简介" prop="appinfo">
    <el-input type="textarea" v-model="ruleForm.appinfo"></el-input>
  </el-form-item>
                                </el-col>
                                <el-col :span="8">
                                    <el-form-item label="软件大小" prop="softwaresize">
    <el-input v-model="ruleForm.softwaresize"></el-input>
  </el-form-item>
                                </el-col>
                               
                                </el-row>
                            
                            <el-form-item>
                        <el-button type="primary" @click="submitForm('ruleForm')">确定</el-button>
                        <el-button @click="resetForm('ruleForm')">重置</el-button>
                        </el-form-item>
                            </el-form>
                </el-dialog>
        
    </div>
</transition>
</template>

<style>
/* 1. 表格样式优化 */
.el-table {
  margin-top: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  
  th {
    background-color: #f5f7fa !important;
    color: #606266;
    font-weight: 600;
  }
  
  .el-button {
    padding: 8px 15px;
    border-radius: 4px;
  }
}
/* 2. 表单布局美化 */
.demo-form-inline {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  margin-bottom: 20px;
  
  .el-form-item {
    margin-bottom: 0;
  }
}

/* 3. 按钮和交互效果 */
.el-button--primary {
  background: linear-gradient(90deg, #409EFF 0%, #66b1ff 100%);
  border: none;
  
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(64,158,255,0.4);
  }
}

.el-upload {
  .el-button--warning {
    background: linear-gradient(90deg, #E6A23C 0%, #ebb563 100%);
    border: none;
    
    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 5px 15px rgba(230,162,60,0.4);
    }
  }
}
/* 4. 整体布局调整 */
.about {
  padding: 20px;
  background: #f0f2f5;
  min-height: calc(100vh - 60px);
}

.el-pagination {
  margin-top: 20px;
  text-align: right;
}
/* 5. 对话框美化 */
.el-dialog {
  border-radius: 8px;
  
  .el-dialog__header {
    background: #f5f7fa;
    padding: 20px;
    margin: 0;
    
    .el-dialog__title {
      font-size: 16px;
      font-weight: 600;
    }
  }
  
  .el-dialog__body {
    padding: 30px 20px;
  }
}
/* 6. 添加过渡动画 */
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.3s;
}

.fade-enter, .fade-leave-to {
  opacity: 0;
}


</style>

<script>
    import { getAppInfoPage } from "@/api/app";
    import { getCategoryTree } from "@/api/app";
    import { saveOrUpdateApp } from "@/api/app";
    import { validateApkName } from "@/api/app";
    import { delApp } from "@/api/app";


    export default {
        name: 'AppView',
        data(){
            var validateApknameExist = (rule, value, callback) => {
        if (value === '') {
          callback(new Error('请输入apk名称'));
        } 
        else {
            //axios请求校验唯一性
            validateApkName(value,this.ruleForm.id).then(res=>{
             console.log(res);
             if(res.data){
                //true
                 callback(); 
             }else{
                //false
                callback(new Error('apk名称已占用'));
             }
            }
             )
            
        }
      };

            return{

                headerObj:{
                    token:sessionStorage.getItem('token')
                },
                fileList:[],
                baseURL:process.env.VUE_APP_BASE_API,
                dialogVisible:false,
                ruleForm:{
                id:'',    
                softwarename:'',
                apkname:'',
                flatformid:'',//所属平台
                categorylevel1:'',
                categorylevel2:'',
                categorylevel3:'',
                softwaresize:'',
                appinfo:'',
                },

                rules:{
                    softwarename: [
            { required: true, message: '请输入软件名称', trigger: 'blur' },
            
          ],
                    apkname: [
            { required: true, message: '请输入APK名称', trigger: 'blur' },
            { validator: validateApknameExist, trigger: 'blur' }
        ],
            softwaresize: [
            { required: true, message: '请输入APK大小', trigger: 'blur' },
            
            { pattern:/^(?!0+(\.0*)?$)(\+)?([1-9]\d*(\.\d+)?)$/, message:'必须是大于0的正数',trigger: 'blur' }      
        ]
        },

                level1:[],
                level2:[],
                level3:[],

                addlevel1:[],
                addlevel2:[],
                addlevel3:[],

                tableData:[],
                pages:0,
                total:0,
                pageNum:1,
                

                formInline:{
                    softwarename:'',
                    apkname:'',
                    categorylevel1:'',
                    categorylevel2:'',
                    categorylevel3:'',
                }
            }
        },
        methods:{

            toAddVersion(id){
                console.log(id)
                this.$router.push({path:'/version',query:{appid:id}})
            },

            beforeUpload(file){
                const isImage = file.type.startsWith('image/');  // 修正拼写
    if(!isImage) {
        this.$message.error('上传文件类型必须是图片!');
    }
    return isImage;  
            },

            uploadSuccess(response, file, fileList){
                console.log(response);
                console.log(file);
                console.log(fileList);

                //清空fileList
                this.fileList=[];

                this.getPage()
            },

            submitForm(formName) {
        this.$refs[formName].validate((valid) => {
          if (valid) {

            //说明用户是按规矩填写的
            saveOrUpdateApp(this.ruleForm).then(res=>{
             console.log(res);

             this.dialogVisible=false;
              this.getPage()  
            }
            )
          } else {
            console.log('error submit!!');
            return false;
          }
        });
      },
      resetForm(formName) {
        this.$refs[formName].resetFields();
      },

            onadd(){
                this.ruleForm={
                softwarename:'',
                apkname:'',
                flatformid:'',//所属平台
                categorylevel1:'',
                categorylevel2:'',
                categorylevel3:'',
                softwaresize:'',
                appinfo:'',
                }

             this.dialogVisible=true   
            },

            getLevel2(){
                // 先清空二级和三级
                this.level2=[]
                this.level3=[]
                this.formInline.categorylevel2=''
                this.formInline.categorylevel3=''
                //根据选择的一级，加载二级分类列表
                var one=this.formInline.categorylevel1
                var data=this.level1
                for(let i=0;i<data.length;i++){
                    if(one==data[i].id){
                        this.level2=data[i].children
                    }
                }
            },
            getLevel3(){
                // 先清空三级
                
                this.level3=[]
                
                this.formInline.categorylevel3=''
                //根据选择的二级，加载三级分类列表
                var two=this.formInline.categorylevel2
                var data=this.level2
                for(let i=0;i<data.length;i++){
                    if(two==data[i].id){
                        this.level3=data[i].children
                    }
                }
            },

            getLevel22(){
                // 先清空二级和三级
                this.addlevel2=[]
                this.addlevel3=[]
                this.ruleForm.categorylevel2=''
                this.ruleForm.categorylevel3=''
                //根据选择的一级，加载二级分类列表
                var one=this.ruleForm.categorylevel1
                var data=this.addlevel1
                for(let i=0;i<data.length;i++){
                    if(one==data[i].id){
                        this.addlevel2=data[i].children
                    }
                }
            },
            getLevel33(){
                // 先清空三级
                
                this.addlevel3=[]
                
                this.ruleForm.categorylevel3=''
                //根据选择的二级，加载三级分类列表
                var two=this.ruleForm.categorylevel2
                var data=this.addlevel2
                for(let i=0;i<data.length;i++){
                    if(two==data[i].id){
                        this.addlevel3=data[i].children
                    }
                }
            },

            changePageNum(value){
                this.pageNum = value
                this.getPage()
            },

            getPage(){
                getAppInfoPage(this.formInline,this.pageNum).then(res=>{
                    console.log(res)

                if(res.code == 200){
                    this.tableData = res.data.list
                    this.pages = res.data.pages
                    this.total = res.data.total
                    this.pageNum = res.data.pageNum
                }
                })
            },

            toUpdate(row){
//更新功能          

                this.ruleForm.id=row.id
                this.ruleForm.appinfo=row.appinfo
                this.ruleForm.softwarename=row.softwarename
                this.ruleForm.apkname=row.apkname
                this.ruleForm.softwaresize=row.softwaresize
                this.ruleForm.categorylevel1=row.categorylevel1
                this.getLevel22()
                this.ruleForm.categorylevel2=row.categorylevel2
                this.getLevel33()
                this.ruleForm.categorylevel3=row.categorylevel3
                this.ruleForm.flatformid=row.flatformid
                this.dialogVisible=true

            },

            toDel(id){
                //防止误点
                
                    this.$confirm('此操作将永久删除该app, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                    }).then(() => {

                    delApp(id).then(res=>{
                      console.log(res);
                      this.$message({
                        type: 'success',
                        message: '删除成功!'
                        });  
                        this.getPage()
                    })
                    
                    }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });          
                    });
                
            },
            getTree(){
                getCategoryTree().then(res=>{
                    console.log(res)
                   //把一级分类的下拉先赋值
                   this.level1=res.data.children

                   this.addlevel1=res.data.children
                })
            },
            onSubmit(){
                this.pageNum = 1
                this.getPage()
            }
        },
        created(){
            this.getPage()

            this.getTree()

            this.$route.query.username
        }

    }
</script>