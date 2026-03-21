<script setup lang="ts">
import { ref } from "vue"
import { uploadResume } from "../services/resumeApi"
import type { ResumeData } from "../types/resumeData"

const showModal = ref(false)
const file = ref<File | null>(null)
const profile = ref<ResumeData | null>(null)

const handleFileChange = (event: Event) => {
  const target = event.target as HTMLInputElement
  if (target.files) {
    file.value = target.files[0]
  }
}

const upload = async () => {
  if (!file.value) return
  profile.value = await uploadResume(file.value)
  showModal.value = false // close modal after upload
}
</script>

<template>
  <div class="page">

    <!-- Upload button triggers modal -->
    <button class="open-modal" @click="showModal = true">Upload Resume</button>

    <!-- Modal -->
    <div v-if="showModal" class="modal-overlay">
      <div class="modal-content">
        <h3>Select Your Resume</h3>
        <input type="file" @change="handleFileChange" />
        <div class="modal-actions">
          <button class="upload-btn" @click="upload">Upload</button>
          <button class="cancel-btn" @click="showModal = false">Cancel</button>
        </div>
      </div>
    </div>

    <!-- Profile display -->
    <div v-if="profile" class="profile">
      <h3>Profile</h3>
      <p>Email: {{ profile.email }}</p>
      <p>Phone: {{ profile.phone }}</p>
      <h4>Skills</h4>
      <ul>
        <li v-for="skill in profile.skills" :key="skill">{{ skill }}</li>
      </ul>
    </div>
  </div>
</template>
<style>
.page {
  font-family: 'Segoe UI', sans-serif;
  background: linear-gradient(135deg, #ffecd2, #fcb69f);
  min-height: 100vh;
  padding: 2rem;
  color: #333;
}

/* Upload button */
.open-modal {
  padding: 0.7rem 1.5rem;
  background: linear-gradient(135deg, #43a047, #66bb6a);
  color: white;
  border: none;
  border-radius: 25px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  box-shadow: 0 4px 8px rgba(0,0,0,0.2);
  transition: transform 0.2s ease, background 0.3s ease;
}
.open-modal:hover {
  transform: translateY(-2px);
  background: linear-gradient(135deg, #2e7d32, #388e3c);
}

/* Modal overlay */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0,0,0,0.6);
  display: flex;
  align-items: center;
  justify-content: center;
}

/* Modal box */
.modal-content {
  background: #fff;
  padding: 2rem;
  border-radius: 12px;
  width: 90%;
  max-width: 400px;
  box-shadow: 0 6px 20px rgba(0,0,0,0.3);
  animation: fadeIn 0.3s ease;
}

/* Modal actions */
.modal-actions {
  margin-top: 1rem;
  display: flex;
  justify-content: space-between;
}

.upload-btn {
  background: #1e88e5;
  color: white;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 6px;
  cursor: pointer;
}
.upload-btn:hover {
  background: #1565c0;
}

.cancel-btn {
  background: #e0e0e0;
  color: #333;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 6px;
  cursor: pointer;
}
.cancel-btn:hover {
  background: #bdbdbd;
}
/* Profile container */
.profile {
  margin-top: 2rem;
  background: #ffffffcc; /* semi-transparent white over gradient */
  border-radius: 12px;
  padding: 2rem;
  max-width: 700px;
  margin-left: auto;
  margin-right: auto;
  box-shadow: 0 6px 20px rgba(0,0,0,0.15);
  display: grid;
  grid-template-columns: 1fr 1fr;
  grid-gap: 1.5rem;
  animation: fadeIn 0.5s ease;
}

/* Profile headings */
.profile h3 {
  grid-column: span 2;
  font-size: 1.8rem;
  color: #1e88e5;
  margin-bottom: 1rem;
  text-align: center;
}

.profile h4 {
  grid-column: span 2;
  font-size: 1.4rem;
  color: #43a047;
  margin-top: 1rem;
  margin-bottom: 0.5rem;
}

/* Profile details */
.profile p {
  font-size: 1rem;
  color: #333;
  margin: 0.3rem 0;
  background: #f1f8e9;
  padding: 0.6rem 1rem;
  border-radius: 8px;
  box-shadow: inset 0 1px 3px rgba(0,0,0,0.1);
}

/* Skills list */
.profile ul {
  list-style: none;
  padding: 0;
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
}

.profile li {
  background: #e3f2fd;
  color: #1565c0;
  padding: 0.4rem 0.8rem;
  border-radius: 20px;
  font-size: 0.9rem;
  font-weight: 500;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

/* Animation */
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(15px); }
  to { opacity: 1; transform: translateY(0); }
}

/* Animation */
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(-20px); }
  to { opacity: 1; transform: translateY(0); }
}

</style>