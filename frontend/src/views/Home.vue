<script setup lang="ts">
import ResumeUpload from "../components/ResumeUpload.vue"
</script>

<template>

  <div class="home">

    <h1><span class="gradient-text">AI Resume Portfolio</span></h1>

    <p>Upload your resume to generate your portfolio automatically</p>

    <ResumeUpload />

  </div>

</template>

<style scoped>

.home {
  text-align: center;
  margin-top: 40px;
  font-family: 'Poppins', 'Segoe UI', sans-serif;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: flex-start;

  /* Match ResumeUpload background */
  background: linear-gradient(135deg, #ffecd2, #fcb69f);
  color: #333;
}

/* Main heading */
.home h1 {
  font-size: 3rem;
  font-weight: 700;
  background: linear-gradient(135deg, #6a1b9a, #1e88e5);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  margin-bottom: 20px;
  letter-spacing: 2px;
}

/* Subheading / description */
.home p {
  font-family: 'Poppins', 'Segoe UI', sans-serif; /* modern clean font */
  font-size: 1.2rem;
  font-weight: 300; /* lighter weight for elegance */
  color: #444; /* softer than pure black */
  line-height: 1.8; /* more breathing space */
  max-width: 600px;
  margin: 0 auto 40px auto; /* center and add spacing below */
  letter-spacing: 0.5px;
}

/* ResumeUpload component wrapper */
.home .resume-upload {
  display: inline-block;
  padding: 20px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 6px 20px rgba(0,0,0,0.15);
  transition: transform 0.3s ease;
}

.home .resume-upload:hover {
  transform: translateY(-5px);
}
.gradient-text {
  background: linear-gradient(135deg, #6a1b9a, #1e88e5);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

</style>