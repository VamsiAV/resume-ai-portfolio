<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData";

defineProps<{
  profile: ResumeData;
}>();
</script>

<template>
  <div class="section-card">

    <h2 class="section-title">
      Personal Information
    </h2>

    <div class="form-grid">

      <!-- Name -->
      <div class="form-group">
        <label>Name</label>
        <input
          type="text"
          v-model="profile.name"
          placeholder="Enter your name"
        />
      </div>

      <!-- Email -->
      <div class="form-group">
        <label>Email</label>
        <input
          type="email"
          v-model="profile.email"
          placeholder="Enter your email"
        />
      </div>

      <!-- Phone -->
      <div class="form-group">
        <label>Phone</label>
        <input
          type="text"
          v-model="profile.phone"
          placeholder="Enter your phone number"
        />
      </div>

      <!-- DOB -->
      <div class="form-group">
        <label>Date of Birth</label>
        <input
          type="date"
          v-model="profile.dob"
        />
      </div>

      <!-- Location -->
      <div class="form-group">
        <label>Location</label>
        <input
          type="text"
          v-model="profile.location"
          placeholder="Hyderabad"
        />
      </div>

      <!-- Portfolio -->
      <div class="form-group">
        <label>Portfolio</label>
        <input
          type="text"
          v-model="profile.portfolio"
          placeholder="https://yourportfolio.com"
        />
      </div>

    </div>

  </div>
</template>

<style scoped>

.section-card{

    background:#ffffff;

    border-radius:18px;

    padding:35px;

    margin-bottom:35px;

    border:1px solid #e5e7eb;

    box-shadow:0 6px 18px rgba(0,0,0,.05);

}

.section-title{

    color:#2563eb;

    font-size:26px;

    margin-bottom:30px;

    border-left:6px solid #2563eb;

    padding-left:15px;

}

.form-grid{

    display:grid;

    grid-template-columns:repeat(2,1fr);

    gap:25px;

}

.form-group{

    display:flex;

    flex-direction:column;

}

.form-group label{

    margin-bottom:8px;

    font-weight:600;

    color:#334155;

    font-size:15px;

}

.form-group input{

    padding:14px 16px;

    border:1px solid #cbd5e1;

    border-radius:10px;

    font-size:15px;

    transition:.3s;

    background:#fafafa;

}

.form-group input:focus{

    outline:none;

    border-color:#2563eb;

    background:white;

    box-shadow:0 0 0 4px rgba(37,99,235,.15);

}

.form-group input:hover{

    border-color:#60a5fa;

}

@media(max-width:768px){

.form-grid{

grid-template-columns:1fr;

}

}

</style>