<template>
  <div id="login">
    <form v-on:submit.prevent="login">
      <h1><span class="highlight">Welcome Back</span></h1>
      <div id="fields">

        <div class="label">
        <input
          type="text"
          id="username"
          placeholder=""
          v-model="user.username"
          required
          autofocus
        />
        <label for="username">Username</label>
        </div>

        <div class="label">
        <input
          type="password"
          id="password"
          placeholder=""
          v-model="user.password"
          required
        />
        <label for="password">Password</label>
        </div>

        <div><button class="submit-btn" type="submit">Sign in</button></div>
      </div>
      <hr/>
      Need an account? <router-link :to="{ name: 'register' }"><span class="link-btn">Create Account!</span></router-link>
    </form>
    <Toast v-if="showToast" :message="toastMsg" :type="toastType" />
  </div>
</template>

<script>
import authService from "../services/AuthService";
import Toast from "../components/Toast.vue";

export default {
  components: { Toast },
  data() {
    return {
      showToast: false,
      toastMsg: "",
      toastType: "",
      user: {
        username: "",
        password: "",
      },
    };
  },
  methods: {
    login() {
      authService
        .login(this.user)
        .then((response) => {
          if (response.status == 200) {
            this.$store.commit("SET_AUTH_TOKEN", response.data.token);
            this.$store.commit("SET_USER", response.data.user);
            this.$router.push("/");
          }
          this.toastMsg = 'Login Successful!';
          this.toastType = 'success';
          this.showToast = true;
        })
        .catch((error) => {
          const response = error.response;
          if (!response) {
            alert(error);
          } else if (response.status === 401) {
            alert("Invalid username and password!");
          } else {
            alert(response.message);
          }
        });
    },
  },
};
</script>

<style scoped>
#login {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  background-image: url('../assets/login.jpg');
  background-size: cover;
  background-position: center;
}

.highlight {
  background-color: #2f6689;
  color: white;
  padding: 0.4rem;
  font-weight: bold;
  border-radius: 5px;
  font-size: 2.2rem;
}

#login h1 {
  justify-content: center;
  text-align: center;
  margin-bottom: 4rem;
}

#fields {
  display: flex;
  flex-direction: column;
  gap: 14px;
  overflow: hidden;
  width: min(420px, 100%);
  background-color: rgba(255, 255, 255, 0.2);
  padding: 2rem;
  border-radius: 10px;
  backdrop-filter: blur(7px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.label {
  position: relative;
}

.label label{
  position: absolute;
  margin-top: -1rem;
  color: #0f4c66;
  font-size: 1.2rem;
  transform: translateY(-50%);
  transition: top 0.3s ease, color 0.3s ease, transform 0.3s ease, font-size 0.3s ease;
  background-color: transparent;
  padding: 0 4px;
}

#username, 
#password {
  position: relative;
  display: flex;
  justify-content: center;
  margin-top: 1rem;
  --primary: #00e5ff;
  width: 300px;
  padding: 0.8rem;
  transition: all 0.3s ease;
  box-shadow: 0 0 0 transparent;
  border: 2px solid transparent;
}

#username:focus, 
#password:focus {
  border: 2px solid var(--primary);
  box-shadow: 0 0 10px var(--primary);
  background-color: rgba(255, 255, 255, 0.8);
}

#username:focus + label,
#password:focus + label {
  color: var(--primary);
  transform: scale(1);
  background-color: rgba(15, 32, 29, 0.377);
  top: -0.1px;
}

.submit-btn { 
  background-color: #2f6689;
  padding: 0.8rem 1.2rem;
  border: none;
  font-weight: 700;
  color: white;
  cursor: pointer;
  transition: background-color 0.6s ease;
}

.submit-btn:hover {
  background-color: white;
  color: #7fc7f5;
}
.link-btn {
  background-color: white;
  color: #2f6689;
  padding: 0.2rem 0.2rem;
}
</style>
