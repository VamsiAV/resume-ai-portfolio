<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData"

defineProps<{
  profile: ResumeData
}>()
</script>

<template>

<div class="section-card">

    <h2 class="section-title">
        Social Links
    </h2>

    <div class="form-grid">

        <!-- LinkedIn -->
        <div class="form-group">
            <label>LinkedIn</label>

            <input
                type="url"
                v-model="profile.linkedin"
                placeholder="https://linkedin.com/in/username"
            />

        </div>

        <!-- GitHub -->
        <div class="form-group">
            <label>GitHub</label>

            <input
                type="url"
                v-model="profile.github"
                placeholder="https://github.com/username"
            />

        </div>

        <!-- Portfolio -->
        <div class="form-group">
            <label>Portfolio</label>

            <input
                type="url"
                v-model="profile.portfolio"
                placeholder="https://yourportfolio.com"
            />

        </div>

        <!-- Twitter -->
        <div class="form-group">
            <label>Twitter / X</label>

            <input
                type="url"
                v-model="profile.twitter"
                placeholder="https://x.com/username"
            />

        </div>

    </div>

</div>

</template>

<style scoped>

.section-card{

    background:white;

    margin-top:35px;

    padding:35px;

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

@media(max-width:768px){

.form-grid{

grid-template-columns:1fr;

}

}

</style>