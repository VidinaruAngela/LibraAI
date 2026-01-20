<script setup>
import { ref, onMounted } from "vue";
import api from "../services/api";

const books = ref([]);

const loadRandom = async () => {
  const res = await api.get("/books/random");
  books.value = res.data;
};

const searchBooks = async (q) => {
  const res = await api.get(`/books/search?q=${q}`);
  books.value = res.data;
};

onMounted(loadRandom);

defineExpose({ searchBooks });
</script>

<template>
  <div class="grid">
    <div v-for="b in books" :key="b.id" class="card">
      <img :src="b.coverUrl" />
      <p>{{ b.title }}</p>
      <button>❤️</button>
    </div>
  </div>
</template>
