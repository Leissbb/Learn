<script setup lang="ts">
import { ref, onMounted } from 'vue'
import axios from 'axios'

// Define the type for a movie object
interface Movie {
  id: number;
  title: string;
  description: string;
  posterUrl: string;
  durationInMinutes: number;
}

// Reactive variables for movies, loading state, and errors
const movies = ref<Movie[]>([])
const loading = ref(true)
const error = ref<string | null>(null)

// Fetch movies when the component is mounted
onMounted(async () => {
  try {
    // Make the API call to the Spring Boot backend
    const response = await axios.get('http://localhost:8080/api/movies')
    movies.value = response.data
  } catch (err) {
    // Handle any errors during the fetch
    error.value = 'Failed to fetch movies. Please make sure the backend is running.'
    console.error(err)
  } finally {
    // Set loading to false once the request is complete
    loading.value = false
  }
})
</script>

<template>
  <main>
    <h1>Now Showing</h1>
    <div v-if="loading">Loading movies...</div>
    <div v-if="error" class="error">{{ error }}</div>
    <div v-if="!loading && !error" class="movie-list">
      <div v-for="movie in movies" :key="movie.id" class="movie-card">
        <img :src="movie.posterUrl" :alt="movie.title" class="movie-poster" />
        <div class="movie-details">
          <h2>{{ movie.title }}</h2>
          <p>{{ movie.description }}</p>
          <span>Duration: {{ movie.durationInMinutes }} minutes</span>
        </div>
      </div>
    </div>
  </main>
</template>

<style scoped>
.movie-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}

.movie-card {
  border: 1px solid #ccc;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.movie-poster {
  width: 100%;
  height: auto;
}

.movie-details {
  padding: 15px;
}

.movie-details h2 {
  margin-top: 0;
}

.error {
  color: red;
  font-weight: bold;
}
</style>
