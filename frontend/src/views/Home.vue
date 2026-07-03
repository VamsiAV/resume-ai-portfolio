<script setup lang="ts">

import { ref } from "vue"

import UploadResume from "../components/UploadResume.vue"
import ResumeForm from "../components/ResumeForm.vue"
import ResumePreview from "../components/ResumePreview.vue"

import type { ResumeData } from "../types/ResumeData"

const profile = ref<ResumeData | null>(null)

const preview = ref(false)

const saveProfile=()=>{

console.log(profile.value)

}

</script>

<template>

<UploadResume
@resumeUploaded="profile=$event"
/>

<ResumeForm

v-if="profile && !preview"

:profile="profile"

@preview="preview=true"

@save="saveProfile"

@cancel="profile=null"

/>

<ResumePreview

v-if="profile && preview"

:profile="profile"

/>

</template>