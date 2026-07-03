<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData"

import ProfilePhoto from "./ProfilePhoto.vue"
import PersonalInfo from "./PersonalInfo.vue"
import ExperienceSection from "./ExperienceSection.vue"
import EducationSection from "./EducationSection.vue"
import SkillsSection from "./SkillsSection.vue"
import SocialLinks from "./SocialLinks.vue"

const props = defineProps<{
  profile: ResumeData
}>()

const emit = defineEmits<{
  (e: "save"): void
  (e: "cancel"): void
  (e: "preview"): void
}>()

const save = () => {
  emit("save")
}

const cancel = () => {
  emit("cancel")
}

const preview = () => {
  emit("preview")
}
</script>

<template>

<div class="resume-container">

    <h1>Edit Resume Profile</h1>

    <!-- Profile Photo -->
    <ProfilePhoto
        :profile="profile"
    />

    <!-- Personal Information -->
    <PersonalInfo
        :profile="profile"
    />

    <!-- Experience -->
    <ExperienceSection
        :profile="profile"
    />

    <!-- Education -->
    <EducationSection
        :profile="profile"
    />

    <!-- Skills -->
    <SkillsSection
        :profile="profile"
    />

    <!-- Social Links -->
    <SocialLinks
        :profile="profile"
    />

    <div class="button-section">

        <button
            class="cancel-btn"
            @click="cancel">

            Cancel

        </button>

        <button
            class="save-btn"
            @click="save">

            Save

        </button>

        <button
            class="preview-btn"
            @click="preview">

            Preview

        </button>

    </div>

</div>

</template>

<style scoped>

.resume-container{

    width:95%;

    max-width:1200px;

    margin:40px auto;

    background:white;

    padding:40px;

    border-radius:20px;

    box-shadow:0 15px 35px rgba(0,0,0,.08);

}

.resume-container h1{

    text-align:center;

    color:#2563eb;

    margin-bottom:40px;

    font-size:34px;

}

.button-section{

    display:flex;

    justify-content:center;

    gap:20px;

    margin-top:50px;

}

.button-section button{

    min-width:170px;

    padding:15px;

    border:none;

    border-radius:10px;

    color:white;

    font-size:16px;

    cursor:pointer;

    transition:.3s;

}

.cancel-btn{

    background:#ef4444;

}

.cancel-btn:hover{

    background:#dc2626;

}

.save-btn{

    background:#22c55e;

}

.save-btn:hover{

    background:#16a34a;

}

.preview-btn{

    background:#2563eb;

}

.preview-btn:hover{

    background:#1d4ed8;

}

.button-section button:hover{

    transform:translateY(-2px);

}

@media(max-width:900px){

.button-section{

flex-direction:column;

}

.button-section button{

width:100%;

}

.resume-container{

padding:25px;

}

}

</style>