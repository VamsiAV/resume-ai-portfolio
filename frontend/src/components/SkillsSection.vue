<script setup lang="ts">
import { ref } from "vue"
import type { ResumeData } from "../types/ResumeData"

const props = defineProps<{
  profile: ResumeData
}>()

const newSkill = ref("")

const addSkill = () => {
  const skill = newSkill.value.trim()

  if (
    skill &&
    !props.profile.skills.includes(skill)
  ) {
    props.profile.skills.push(skill)
    newSkill.value = ""
  }
}

const removeSkill = (index: number) => {
  props.profile.skills.splice(index, 1)
}
</script>

<template>

<div class="section-card">

    <h2 class="section-title">
        Skills
    </h2>

    <div class="skill-input">

        <input
            v-model="newSkill"
            placeholder="Java, Spring Boot, Vue..."
            @keyup.enter="addSkill"
        />

        <button @click="addSkill">
            Add Skill
        </button>

    </div>

    <div class="skills-container">

        <div
            class="skill-chip"
            v-for="(skill,index) in profile.skills"
            :key="index"
        >

            <span>{{ skill }}</span>

            <button
                @click="removeSkill(index)"
            >
                ×
            </button>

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

    margin-bottom:25px;

    border-left:6px solid #2563eb;

    padding-left:15px;

}

.skill-input{

    display:flex;

    gap:15px;

}

.skill-input input{

    flex:1;

    padding:14px;

    border-radius:10px;

    border:1px solid #cbd5e1;

    font-size:15px;

}

.skill-input input:focus{

    outline:none;

    border-color:#2563eb;

    box-shadow:0 0 0 4px rgba(37,99,235,.15);

}

.skill-input button{

    background:#2563eb;

    color:white;

    border:none;

    padding:14px 25px;

    border-radius:10px;

    cursor:pointer;

    transition:.3s;

}

.skill-input button:hover{

    background:#1d4ed8;

}

.skills-container{

    display:flex;

    flex-wrap:wrap;

    gap:12px;

    margin-top:25px;

}

.skill-chip{

    display:flex;

    align-items:center;

    background:#2563eb;

    color:white;

    border-radius:30px;

    padding:10px 18px;

    font-size:15px;

    font-weight:500;

}

.skill-chip button{

    margin-left:12px;

    border:none;

    background:none;

    color:white;

    cursor:pointer;

    font-size:18px;

}

.skill-chip button:hover{

    color:#fecaca;

}

@media(max-width:768px){

.skill-input{

flex-direction:column;

}

.skill-input button{

width:100%;

}

}

</style>