<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData"

defineProps<{
  profile: ResumeData
}>()
</script>

<template>

<div class="resume-preview">

    <!-- Header -->

    <div class="header">

        <img
            :src="profile.photo || 'https://cdn-icons-png.flaticon.com/512/149/149071.png'"
            class="photo"
        />

        <div>

            <h1>{{ profile.name }}</h1>

            <h3>{{ profile.designation }}</h3>

            <p>{{ profile.location }}</p>

        </div>

    </div>

    <!-- Contact -->

    <div class="section">

        <h2>Contact</h2>

        <div class="contact-grid">

            <p>📧 {{ profile.email }}</p>

            <p>📱 {{ profile.phone }}</p>

            <p>🔗 {{ profile.linkedin }}</p>

            <p>💻 {{ profile.github }}</p>

        </div>

    </div>

    <!-- Summary -->

    <div class="section">

        <h2>Professional Summary</h2>

        <p>{{ profile.summary }}</p>

    </div>

    <!-- Experience -->

    <div class="section">

        <h2>Experience</h2>

        <p><strong>Designation :</strong> {{ profile.designation }}</p>

        <p><strong>Company :</strong> {{ profile.company }}</p>

        <p><strong>Experience :</strong> {{ profile.experience }}</p>

    </div>

    <!-- Education -->

    <div class="section">

        <h2>Education</h2>

        <p><strong>{{ profile.degree }}</strong></p>

        <p>{{ profile.college }}</p>

        <p>{{ profile.university }}</p>

        <p>{{ profile.graduationYear }}</p>

    </div>

    <!-- Skills -->

    <div class="section">

        <h2>Skills</h2>

        <div class="skills">

            <span
                class="chip"
                v-for="skill in profile.skills"
                :key="skill"
            >
                {{ skill }}
            </span>

        </div>

    </div>

    <!-- Social -->

    <div class="section">

        <h2>Social Links</h2>

        <p>LinkedIn : {{ profile.linkedin }}</p>

        <p>GitHub : {{ profile.github }}</p>

        <p>Portfolio : {{ profile.portfolio }}</p>

        <p>Twitter : {{ profile.twitter }}</p>

    </div>

</div>

</template>

<style scoped>

.resume-preview{

    width:900px;

    margin:40px auto;

    background:white;

    border-radius:15px;

    overflow:hidden;

    box-shadow:0 15px 35px rgba(0,0,0,.12);

}

.header{

    background:#2563eb;

    color:white;

    display:flex;

    align-items:center;

    padding:40px;

    gap:30px;

}

.photo{

    width:140px;

    height:140px;

    border-radius:50%;

    object-fit:cover;

    border:5px solid white;

}

.header h1{

    font-size:36px;

}

.header h3{

    margin:8px 0;

    font-weight:400;

}

.section{

    padding:30px 40px;

    border-bottom:1px solid #e5e7eb;

}

.section h2{

    color:#2563eb;

    margin-bottom:20px;

}

.contact-grid{

    display:grid;

    grid-template-columns:1fr 1fr;

    gap:12px;

}

.skills{

    display:flex;

    flex-wrap:wrap;

    gap:12px;

}

.chip{

    background:#2563eb;

    color:white;

    padding:10px 18px;

    border-radius:25px;

}

@media(max-width:900px){

.resume-preview{

width:95%;

}

.header{

flex-direction:column;

text-align:center;

}

.contact-grid{

grid-template-columns:1fr;

}

}

</style>