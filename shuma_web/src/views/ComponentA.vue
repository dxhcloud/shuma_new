<template>
  <h1 @click="$emit('doSomething')">component-title: {{ title }}</h1>
</template>

<script setup>
const props = defineProps(["title"]);
defineEmits(["doSomething"]);
</script>
