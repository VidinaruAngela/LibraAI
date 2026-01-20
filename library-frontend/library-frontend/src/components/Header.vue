<script setup>
import { ref } from "vue";

const search = ref("");
const emit = defineEmits(["search"]);

const handleSearch = () => {
  emit("search", search.value);
};
</script>

<template>
  <header class="navbar">
    <div class="brand">
      <div class="logo-stack">
        <span class="emoji-layer">📚</span>
      </div>
      <h1 class="title">Library App</h1>
    </div>

    <div class="search-container">
      <input
        v-model="search"
        type="text"
        placeholder="Search book..."
        @keyup.enter="handleSearch"
      />
      <button @click="handleSearch">Search</button>
    </div>

    <div class="actions">
      <button class="action-btn" title="Profile">👤</button>
      <button class="action-btn" title="Favorites">❤️</button>
      <button class="action-btn" title="Books">📖</button>
    </div>
  </header>
</template>

<style scoped>
.navbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px 30px;
  background-color: #0f172a; /* Culoarea închisă din screenshot */
  color: white;
  font-family: sans-serif;
}

.brand {
  display: flex;
  align-items: center;
  gap: 15px;
}

.title {
  font-size: 1.8rem;
  font-weight: 800;
  margin: 0;
  letter-spacing: -0.5px;
}

.logo-stack {
  font-size: 2rem;
  display: flex;
  align-items: center;
}

.search-container {
  display: flex;
  align-items: center;
  background: #374151; /* Griul din input */
  border: 1px solid #4b5563;
  border-radius: 4px;
  overflow: hidden; /* Taie colțurile butonului să se alinieze cu containerul */
}

.search-container input {
  background: transparent;
  border: none;
  padding: 6px 12px;
  color: white;
  outline: none;
  width: 180px;
}

.search-container input::placeholder {
  color: #9ca3af;
  font-size: 0.85rem;
}

.search-container button {
  background: #000000;
  color: white;
  border: none;
  padding: 6px 15px;
  cursor: pointer;
  font-size: 0.85rem;
  font-weight: 600;
  transition: background 0.2s;
}

.search-container button:hover {
  background: #222;
}

.actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.action-btn {
  background: none;
  border: none;
  font-size: 1.4rem;
  cursor: pointer;
  padding: 5px;
  transition: opacity 0.2s;
  display: flex;
  align-items: center;
}

.action-btn:hover {
  opacity: 0.7;
}

/* Responsivitate de bază */
@media (max-width: 768px) {
  .navbar {
    flex-direction: column;
    gap: 15px;
    padding: 20px;
  }
}
</style>