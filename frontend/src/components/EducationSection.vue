<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData";

defineProps<{
  profile: ResumeData;
}>();
</script>

<template>
  <div class="section-card">

    <h2 class="section-title">
      Education
    </h2>

    <div class="form-grid">

      <!-- Degree -->
      <div class="form-group">
        <label>Degree</label>
        <input
          type="text"
          v-model="profile.degree"
          placeholder="Master of Computer Applications"
        />
      </div>

      <!-- Graduation Year -->
      <div class="form-group">
        <label>Graduation Year</label>
        <input
          type="text"
          v-model="profile.graduationYear"
          placeholder="2022"
        />
      </div>

      <!-- College -->
      <div class="form-group">
        <label>College</label>
        <input
          type="text"
          v-model="profile.college"
          placeholder="College Name"
        />
      </div>

      <!-- University -->
      <div class="form-group">
        <label>University</label>
        <input
          type="text"
          v-model="profile.university"
          placeholder="University Name"
        />
      </div>

      <!-- Percentage -->
      <div class="form-group">
        <label>CGPA / Percentage</label>
        <input
    v-model="profile.cgpa"
/>
      </div>

      <!-- Education Type -->
      <div class="form-group">
        <label>Education Type</label>

        <select v-model="profile.educationType">
         <option>Full Time</option>

          <option>Part Time</option>

          <option>Distance</option>

        </select>

      </div>

    </div>

  </div>
</template>

<style scoped>

.section-card{

    background:white;

    padding:35px;

    margin-top:35px;

    border-radius:18px;

    border:1px solid #e5e7eb;

    box-shadow:0 8px 20px rgba(0,0,0,.05);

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

}

.form-group input,
.form-group select{

    padding:14px 16px;

    border:1px solid #cbd5e1;

    border-radius:10px;

    background:#fafafa;

    font-size:15px;

    transition:.3s;

}

.form-group input:focus,
.form-group select:focus{

    outline:none;

    border-color:#2563eb;

    background:white;

    box-shadow:0 0 0 4px rgba(37,99,235,.15);

}

@media(max-width:768px){

.form-grid{

grid-template-columns:1fr;

}

}

</style>