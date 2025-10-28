import Vue from 'vue'
import App from './App.vue'
import 'element-ui/lib/theme-chalk/index.css';
import ElementUI from 'element-ui';
import router from './router'
import store from './store'
import axiosPlugin from './plugins/axios'
// import axios from 'axios'

// Vue.prototype.$http = service


Vue.config.productionTip = false
Vue.use(ElementUI);

Vue.use(axiosPlugin)

// Vue.prototype.$http = axios.create({
//   baseURL: 'http://localhost:8080/api',
//   timeout: 5000
// })

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')

