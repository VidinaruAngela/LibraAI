<script setup>
import Header from "./components/Header.vue";
import BookGrid from "./components/BookGrid.vue";
import { ref } from "vue";

const grid = ref();

const search = (q) => {
  grid.value.searchBooks(q);
};
</script>

<template>
  <Header @search="search" />
  <BookGrid ref="grid" />
</template>
