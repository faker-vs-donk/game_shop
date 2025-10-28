<template>
    <el-container style="height: 100vh; border: 1px solid #eee">
        <el-aside width="200px" style="background-color: rgb(238, 241, 246)">
            <el-menu router default-active="/appInfo" :default-openeds="['1']">
                <el-submenu index="1">
                    <template slot="title"><i class="el-icon-s-flag"></i>手游后台</template>

                    <el-menu-item index="/appInfo"><i class="el-icon-s-check"></i>手游列表</el-menu-item>
                    <el-menu-item index="/about"><i class="el-icon-s-check"></i>demo</el-menu-item>

                </el-submenu>
            </el-menu>
        </el-aside>

        <el-container>
            <el-header style="text-align: right; font-size: 12px">
                <el-dropdown>
                    <i class="el-icon-setting" style="margin-right: 15px"></i>
                    <el-dropdown-menu slot="dropdown">
                        <el-dropdown-item @click.native="logout">注销</el-dropdown-item>
                    </el-dropdown-menu>
                </el-dropdown>
                <span>{{username}}</span>
            </el-header>

            <el-main>


                <router-view/>
            </el-main>
        </el-container>
    </el-container>

</template>

<style>
    .el-header {
        background-color: #B3C0D1;
        color: #333;
        line-height: 60px;
    }

    .el-aside {
        color: #333;
    }
</style>

<script>
    export default {
        data() {
            return {
                username:''
            }
        },
        methods: {
            logout() {
                //要清除sessionStorage中的数据
                sessionStorage.clear();
                this.$router.push("/");
            }
        },
        created() {
            this.username = sessionStorage.getItem("username");
        }

    };
</script>