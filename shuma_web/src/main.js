import { createApp } from "vue";
import { createPinia } from "pinia";

// 从一个单文件组件中导入根组件
import App from "./App.vue";
import router from "./router";

import "./style/main.css";

const app = createApp(App);

// 导入rem
import "@/rem.js";

app.use(createPinia());
app.use(router);

// 挂载应用
app.mount("#app");
