<template>
  <div class="about">
    <h1 @click="increment">reactive: {{ state.count }}</h1>

    <h1>count > 5 ? {{ compare }}</h1>

    <ComponentA title="哈哈哈哈" @doSomething="increment" />
  </div>
</template>

<script setup>
import { computed, reactive, watch, onMounted } from "vue";
import ComponentA from "./ComponentA.vue";

const state = reactive({ count: 0 });

onMounted(() => {
  console.log("page is mounted");
});

const compare = computed(() => {
  return state.count > 5;
});

watch(state, (newValue, oldValue) => {
  console.log("newValue", newValue);
  console.log("oldValue", oldValue);
});

function increment() {
  state.count++;
}
</script>
