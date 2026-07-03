<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData";

defineProps<{
  profile: ResumeData;
}>();
</script>

<template>
  <div class="section-card">

    <h2 class="section-title">
      Professional Information
    </h2>

    <div class="form-grid">

      <!-- Designation -->
      <div class="form-group">
        <label>Designation</label>
        <input
          type="text"
          v-model="profile.designation"
          placeholder="Software Engineer"
        />
      </div>

      <!-- Experience -->
      <div class="form-group">
        <label>Experience</label>
        <input
          type="text"
          v-model="profile.experience"
          placeholder="2 Years"
        />
      </div>

      <!-- Company -->
      <div class="form-group">
        <label>Current Company</label>
        <input
          type="text"
          v-model="profile.company"
          placeholder="ABC Technologies"
        />
      </div>

      <!-- Current Salary -->
      <div class="form-group">
        <label>Current Salary</label>
        <input
          type="text"
          placeholder="₹8,00,000"
        />
      </div>

      <!-- Expected Salary -->
      <div class="form-group">
        <label>Expected Salary</label>
        <input
          type="text"
          placeholder="₹12,00,000"
        />
      </div>

      <!-- Notice Period -->
      <div class="form-group">
        <label>Notice Period</label>
        <input
          type="text"
          placeholder="30 Days"
        />
      </div>

    </div>

    <div class="summary">

      <label>Professional Summary</label>

      <textarea
        rows="6"
        v-model="profile.summary"
        placeholder="Write a short professional summary..."
      ></textarea>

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

.form-group input{

    padding:14px 16px;

    border:1px solid #cbd5e1;

    border-radius:10px;

    background:#fafafa;

    font-size:15px;

    transition:.3s;

}

.form-group input:focus{

    outline:none;

    border-color:#2563eb;

    background:white;

    box-shadow:0 0 0 4px rgba(37,99,235,.15);

}

.summary{

    margin-top:35px;

    display:flex;

    flex-direction:column;

}

.summary label{

    margin-bottom:10px;

    font-weight:600;

}

.summary textarea{

    border:1px solid #cbd5e1;

    border-radius:10px;

    padding:15px;

    resize:vertical;

    min-height:150px;

    font-size:15px;

    transition:.3s;

    background:#fafafa;

}

.summary textarea:focus{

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