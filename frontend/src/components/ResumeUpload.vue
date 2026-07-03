<script setup lang="ts">
import { ref } from "vue";
import { uploadResume } from "../services/resumeApi";
import type { ResumeData } from "../types/resumeData";

const showModal = ref(false);
const showProfileForm = ref(false);

const file = ref<File | null>(null);

const profile = ref<ResumeData>({
  name: "",
  email: "",
  phone: "",
  skills: []
});

const photoPreview = ref(
  "https://cdn-icons-png.flaticon.com/512/149/149071.png"
);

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

  try {
    const response = await uploadResume(file.value);

    profile.value = {
      name: response.name || "",
      email: response.email || "",
      phone: response.phone || "",
      skills: response.skills || []
    };

    showModal.value = false;
    showProfileForm.value = true;
  } catch (e) {
    console.error(e);
    alert("Resume upload failed.");
  }
};

const uploadPhoto = (event: Event) => {
  const target = event.target as HTMLInputElement;

  if (target.files && target.files[0]) {
    photoPreview.value = URL.createObjectURL(target.files[0]);
  }
};

const addSkill = () => {
  profile.value.skills?.push("");
};

const removeSkill = (index: number) => {
  profile.value.skills?.splice(index, 1);
};

const saveProfile = () => {
  console.log(profile.value);
};

const previewProfile = () => {
  console.log(profile.value);
};
</script>

<template>
<div class="page">

    <h1 class="title">
        AI Resume Portfolio
    </h1>

    <p class="subtitle">
        Upload your resume to generate your portfolio automatically
    </p>

    <button
        class="open-modal"
        @click="showModal=true">

        Upload Resume

    </button>

    <!-- Upload Modal -->

    <div
        v-if="showModal"
        class="modal-overlay">

        <div class="modal-content">

            <h2>Select Resume</h2>

            <input
                type="file"
                @change="handleFileChange">

            <div class="modal-actions">

                <button
                    class="upload-btn"
                    @click="upload">

                    Upload

                </button>

                <button
                    class="cancel-btn"
                    @click="showModal=false">

                    Cancel

                </button>

            </div>

        </div>

    </div>

    <!-- Profile Form -->

    <div
        v-if="showProfileForm"
        class="profile-form">

        <h2>
            Edit Resume Profile
        </h2>

        <!-- Photo -->

        <div class="photo-section">

            <img
                :src="photoPreview"
                class="profile-photo">

            <label class="photo-upload">

                Upload Photo

                <input
                    type="file"
                    accept="image/*"
                    @change="uploadPhoto"
                    hidden>

            </label>

        </div>

        <!-- Grid -->

        <div class="form-grid">

            <div class="form-group">

                <label>Name</label>

                <input
                    v-model="profile.name"
                    placeholder="Enter your name">

            </div>

            <div class="form-group">

                <label>Email</label>

                <input
                    v-model="profile.email"
                    placeholder="Enter email">

            </div>

            <div class="form-group">

                <label>Phone</label>

                <input
                    v-model="profile.phone"
                    placeholder="Enter phone number">

            </div>

            <div class="form-group">

                <label>Date of Birth</label>

                <input
                    type="date">

            </div>

            <div class="form-group">

                <label>Experience</label>

                <input
                    placeholder="0 Years">

            </div>

            <div class="form-group">

                <label>Current Company</label>

                <input
                    placeholder="ABC Technologies">

            </div>

            <div class="form-group">

                <label>Designation</label>

                <input
                    placeholder="Software Engineer">

            </div>

            <div class="form-group">

                <label>Location</label>

                <input
                    placeholder="Hyderabad">

            </div>

            <div class="form-group">

                <label>LinkedIn</label>

                <input
                    placeholder="LinkedIn URL">

            </div>

            <div class="form-group">

                <label>GitHub</label>

                <input
                    placeholder="GitHub URL">

            </div>

        </div>

        <!-- Skills -->

        <div class="skill-section">

            <div class="skill-header">

                <h3>Skills</h3>

                <button
                    class="add-skill"
                    @click="addSkill">

                    + Add Skill

                </button>

            </div>

            <div class="skill-list">

                <div
                    class="skill-chip"
                    v-for="(skill,index) in profile.skills"
                    :key="index">

                    <input
                        v-model="profile.skills![index]">

                    <button
                        @click="removeSkill(index)">

                        ×

                    </button>

                </div>

            </div>

        </div>

        <!-- Education -->

        <div class="education">

            <h3>Education</h3>

            <div class="form-grid">

                <div class="form-group">

                    <label>Degree</label>

                    <input
                        placeholder="Bachelor / Master">

                </div>

                <div class="form-group">

                    <label>College</label>

                    <input
                        placeholder="College Name">

                </div>

            </div>

        </div>

        <!-- Buttons -->

        <div class="buttons">

            <button
                class="cancel-btn"
                @click="showProfileForm=false">

                Cancel

            </button>

            <button
                class="save-btn"
                @click="saveProfile">

                Save

            </button>

            <button
                class="preview-btn"
                @click="previewProfile">

                Preview

            </button>

        </div>

    </div>

</div>
</template>
<style scoped>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    background:#f3f6fb;
}

.page{

    min-height:100vh;

    background:linear-gradient(135deg,#eef5ff,#d9ecff);

    padding:40px;

}

/* Header */

.title{

    text-align:center;

    color:#1d4ed8;

    font-size:42px;

    margin-bottom:10px;

    font-weight:700;

}

.subtitle{

    text-align:center;

    color:#64748b;

    font-size:18px;

    margin-bottom:40px;

}

/* Upload Button */

.open-modal{

    display:block;

    margin:auto;

    background:#2563eb;

    color:white;

    border:none;

    padding:16px 35px;

    border-radius:12px;

    font-size:18px;

    cursor:pointer;

    transition:.3s;

    box-shadow:0 8px 18px rgba(37,99,235,.25);

}

.open-modal:hover{

    transform:translateY(-3px);

    background:#1d4ed8;

}

/* Modal */

.modal-overlay{

    position:fixed;

    inset:0;

    background:rgba(0,0,0,.55);

    display:flex;

    justify-content:center;

    align-items:center;

    z-index:1000;

}

.modal-content{

    background:white;

    width:420px;

    border-radius:18px;

    padding:35px;

    text-align:center;

    animation:popup .3s;

}

.modal-content h2{

    margin-bottom:20px;

}

.modal-content input[type=file]{

    width:100%;

    margin:20px 0;

}

.modal-actions{

    display:flex;

    justify-content:space-between;

    margin-top:20px;

}

/* Profile Card */

.profile-form{

    margin:50px auto;

    max-width:1200px;

    background:white;

    border-radius:22px;

    padding:50px;

    box-shadow:0 15px 35px rgba(0,0,0,.08);

}

.profile-form h2{

    text-align:center;

    color:#1d4ed8;

    margin-bottom:35px;

}

/* Photo */

.photo-section{

    display:flex;

    flex-direction:column;

    align-items:center;

    margin-bottom:40px;

}

.profile-photo{

    width:170px;

    height:170px;

    border-radius:50%;

    object-fit:cover;

    border:6px solid #2563eb;

    box-shadow:0 10px 30px rgba(37,99,235,.25);

}

.photo-upload{

    margin-top:18px;

    background:#2563eb;

    color:white;

    padding:12px 25px;

    border-radius:10px;

    cursor:pointer;

    transition:.3s;

}

.photo-upload:hover{

    background:#1d4ed8;

}

/* Grid */

.form-grid{

    display:grid;

    grid-template-columns:repeat(2,1fr);

    gap:30px;

    margin-top:20px;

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

    padding:14px 18px;

    border:1px solid #d7dce5;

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

/* Skills */

.skill-section{

    margin-top:45px;

}

.skill-header{

    display:flex;

    justify-content:space-between;

    align-items:center;

    margin-bottom:20px;

}

.skill-header h3{

    color:#1e293b;

}

.add-skill{

    background:#22c55e;

    color:white;

    border:none;

    padding:10px 18px;

    border-radius:8px;

    cursor:pointer;

}

.add-skill:hover{

    background:#16a34a;

}

.skill-list{

    display:flex;

    flex-wrap:wrap;

    gap:15px;

}

.skill-chip{

    display:flex;

    align-items:center;

    background:#eef4ff;

    border:1px solid #c7d8ff;

    border-radius:30px;

    padding:8px 12px;

}

.skill-chip input{

    border:none;

    outline:none;

    background:transparent;

    width:120px;

}

.skill-chip button{

    background:#ef4444;

    color:white;

    border:none;

    width:26px;

    height:26px;

    border-radius:50%;

    cursor:pointer;

    margin-left:10px;

}

/* Education */

.education{

    margin-top:45px;

}

.education h3{

    margin-bottom:20px;

    color:#1e293b;

}

/* Buttons */

.buttons{

    display:flex;

    justify-content:center;

    gap:20px;

    margin-top:50px;

}

.buttons button{

    min-width:160px;

    padding:14px;

    border:none;

    border-radius:12px;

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

/* Animation */

@keyframes popup{

    from{

        opacity:0;

        transform:scale(.85);

    }

    to{

        opacity:1;

        transform:scale(1);

    }

}

/* Responsive */

@media(max-width:900px){

.form-grid{

grid-template-columns:1fr;

}

.buttons{

flex-direction:column;

}

.buttons button{

width:100%;

}

.profile-form{

padding:30px;

}

}

</style>