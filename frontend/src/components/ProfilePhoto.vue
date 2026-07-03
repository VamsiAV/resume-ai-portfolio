<script setup lang="ts">
import type { ResumeData } from "../types/ResumeData"

const props = defineProps<{
  profile: ResumeData
}>()

const uploadPhoto = (event: Event) => {
  const target = event.target as HTMLInputElement

  if (target.files && target.files.length > 0) {
    const file = target.files[0]

    props.profile.photo = URL.createObjectURL(file)
  }
}
</script>

<template>

<div class="photo-card">

    <div class="avatar">

        <img
            :src="profile.photo || 'https://cdn-icons-png.flaticon.com/512/149/149071.png'"
            class="profile-photo"
        />

    </div>

    <h2>{{ profile.name || "Your Name" }}</h2>

    <p>{{ profile.designation || "Software Engineer" }}</p>

    <label class="upload-button">

        Change Photo

        <input
            hidden
            type="file"
            accept="image/*"
            @change="uploadPhoto"
        />

    </label>

</div>

</template>

<style scoped>

.photo-card{

    margin-bottom:40px;

    border:1px solid #e5e7eb;

    border-radius:16px;

    padding:30px;

    background:#f8fbff;

}

.photo-card h2{

    text-align:center;

    margin-bottom:25px;

    color:#2563eb;

}

.photo-container{

    display:flex;

    flex-direction:column;

    align-items:center;

}

.profile-photo{

    width:180px;

    height:180px;

    border-radius:50%;

    object-fit:cover;

    border:6px solid #2563eb;

    background:white;

    box-shadow:0 10px 30px rgba(0,0,0,.15);

    transition:.3s;

}

.profile-photo:hover{

    transform:scale(1.03);

}

.upload-button{

    margin-top:20px;

    background:#2563eb;

    color:white;

    padding:12px 25px;

    border-radius:10px;

    cursor:pointer;

    transition:.3s;

    font-weight:600;

}

.upload-button:hover{

    background:#1d4ed8;

    transform:translateY(-2px);

}
.avatar{

    display:flex;

    justify-content:center;

}

.photo-card p{

    text-align:center;

    color:#64748b;

    margin-bottom:20px;

}
</style>