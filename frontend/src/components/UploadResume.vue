<script setup lang="ts">
import { ref } from "vue";
import { uploadResume } from "../services/resumeApi";
import type { ResumeData } from "../types/ResumeData";

const emit = defineEmits<{
  (e: "resumeUploaded", profile: ResumeData): void;
}>();

const showModal = ref(false);
const file = ref<File | null>(null);
const loading = ref(false);

const handleFileChange = (event: Event) => {
  const target = event.target as HTMLInputElement;

  if (target.files && target.files.length > 0) {
    file.value = target.files[0];
  }
};

const upload = async () => {

  if (!file.value) {
    alert("Please select a resume.");
    return;
  }

  loading.value = true;

  try {

    const response = await uploadResume(file.value);

    emit("resumeUploaded", response);

    showModal.value = false;

    file.value = null;

  } catch (error) {

    console.error(error);

    alert("Resume upload failed.");

  } finally {

    loading.value = false;

  }

};
</script>

<template>

<div class="upload-container">

    <button
        class="upload-button"
        @click="showModal=true">

        📄 Upload Resume

    </button>

    <div
        v-if="showModal"
        class="overlay">

        <div class="modal">

            <h2>Upload Resume</h2>

            <p>
                Upload your resume to automatically generate your profile.
            </p>

            <input
                type="file"
                accept=".pdf,.doc,.docx"
                @change="handleFileChange">

            <div class="buttons">

                <button
                    class="cancel"
                    @click="showModal=false">

                    Cancel

                </button>

                <button
                    class="upload"
                    @click="upload"
                    :disabled="loading">

                    {{ loading ? "Uploading..." : "Upload" }}

                </button>

            </div>

        </div>

    </div>

</div>

</template>

<style scoped>

.upload-container{

    display:flex;

    justify-content:center;

    margin-top:60px;

}

.upload-button{

    background:#2563eb;

    color:white;

    border:none;

    padding:15px 35px;

    border-radius:12px;

    font-size:18px;

    cursor:pointer;

    transition:.3s;

}

.upload-button:hover{

    background:#1d4ed8;

    transform:translateY(-2px);

}

.overlay{

    position:fixed;

    inset:0;

    background:rgba(0,0,0,.5);

    display:flex;

    justify-content:center;

    align-items:center;

    z-index:1000;

}

.modal{

    width:420px;

    background:white;

    border-radius:18px;

    padding:35px;

    text-align:center;

    animation:popup .3s ease;

}

.modal h2{

    margin-bottom:10px;

    color:#1d4ed8;

}

.modal p{

    color:#64748b;

    margin-bottom:20px;

}

.modal input{

    width:100%;

    margin-bottom:25px;

}

.buttons{

    display:flex;

    justify-content:space-between;

}

.cancel{

    background:#ef4444;

    color:white;

    border:none;

    padding:12px 25px;

    border-radius:10px;

    cursor:pointer;

}

.upload{

    background:#22c55e;

    color:white;

    border:none;

    padding:12px 25px;

    border-radius:10px;

    cursor:pointer;

}

.upload:disabled{

    background:#94a3b8;

    cursor:not-allowed;

}

@keyframes popup{

from{

opacity:0;

transform:scale(.8);

}

to{

opacity:1;

transform:scale(1);

}

}

</style>