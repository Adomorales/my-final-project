<template>
  <div id="register">
    <form v-on:submit.prevent="register">
      <h1><span class="highlight">Create Account</span></h1>
      <div id="fields">

        <div class="field">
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

      <div class="field">
        <input
          type="text"
          id="name"
          placeholder=""
          v-model="user.name"
          required
        />
        <label for="name">Name</label>
      </div>

      <div class="field">
        <input
          type="password"
          id="password"
          placeholder=""
          v-model="user.password"
          required
        />
        <label for="password">Password</label>
      </div>

      <div class="field">
        <input
          type="password"
          id="confirmPassword"
          placeholder=""
          v-model="user.confirmPassword"
          required
        />
        <label for="confirmPassword">Confirm password</label>
      </div>

      <div class="field">
        <input
          type="text"
          id="address"
          placeholder=""
          v-model="user.address"
        />
        <label for="address">Address</label>
      </div>

      <div class="field">
        <input 
        type="text" 
        id="city" 
        placeholder="" 
        v-model="user.city" 
        />
        <label for="city">City</label>
      </div>

      <div class="field">
        <input
          type="text"
          id="state"
          placeholder=""
          v-model="user.stateCode"
          maxlength="2"
          required
        />
        <label for="state">State</label>
      </div>

      <div class="field">
        <input
          type="number"
          id="zip"
          placeholder=""
          v-model="user.zip"
          required
          minlength="5"
          maxlength="5"
        />
        <label for="zip">ZIP</label>
      </div>

        <div>
          <button class="submit-btn" type="submit">Create Account</button>
        </div>
      </div>
      <hr />
      Have an account?
      <router-link :to="{ name: 'login' }"><span class="link-btn">Sign in!</span></router-link>
    </form>
  </div>
</template>

<script>
import authService from "../services/AuthService";

export default {
  data() {
    return {
      user: {
        username: "",
        name: "",
        password: "",
        confirmPassword: "",
        address: "",
        city: "",
        stateCode: "",
        zip: "",
        role: "user",
      },
    };
  },
  methods: {
    error(msg) {
      alert(msg);
    },
    success(msg) {
      alert(msg);
    },
    register() {
      if (this.user.password != this.user.confirmPassword) {
        this.error("Password & Confirm Password do not match");
      } else {
        authService
          .register(this.user)
          .then((response) => {
            if (response.status == 201) {
              this.success("Thank you for registering, please sign in.");
              this.$router.push({
                path: "/login",
              });
            }
          })
          .catch((error) => {
            const response = error.response;
            if (!response) {
              this.error(error);
            } else if (response.status === 400) {
              if (response.data.errors) {
                // Show the validation errors
                let msg = "Validation error: ";
                for (let err of response.data.errors) {
                  msg += `'${err.field}':${err.defaultMessage}. `;
                }
                this.error(msg);
              } else {
                this.error(response.data.message);
              }
            } else {
              this.error(response.data.message);
            }
          });
      }
    },
  },
};
</script>

<style scoped>
#register {
  background-image: url("../assets/login-img.jpg");
  background-size: cover;
  background-position: center;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 32px 16px;
}

#fields {
  display: flex;
  flex-wrap: wrap;
  width: 370px;
  background-color: rgba(255, 255, 255, 0.2);
  padding: 1px 3px;
  border-radius: 10px;
  color: white;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.25);
}

.highlight {
  background-color: #2f6689;
  color: white;
  padding: 0.4rem;
  font-weight: bold;
  border-radius: 5px;
  font-size: 2.2rem;
}
.field {
  position: relative;
  margin: 13px;
}
.field label {
  position: absolute;
  color: white;
  font-size: 1.2rem;
  transition: top 0.3s ease, color 0.3s ease, transform 0.3s ease, font-size 0.3s ease;
  background-color: transparent;
  padding: 0 4px;
}


.field input {
  width: 100%;
  padding: 4px;
  border: 2px solid rgba(255, 255, 255, 0.6);
  border-radius: 7px;
  font-size: 16px;
  background: rgba(255, 255, 255, 0.35);
  color: black;
  outline: none;
  --primary: #53d1d1;
  transition: box-shadow 0.3s, border-color 0.3s, background 0.3s;
}

.field input:focus {
  border: 5px solid var(--primary);
  box-shadow: 0 0 10px var(--primary);
  background-color: rgba(255, 255, 255, 0.8);
}

.field input:focus + label {
  color: var(--primary);
  transform: scale(1);
  background-color: rgba(15, 32, 29, 0.377);
  top: -19px;
  left: 4px;
}

.submit-btn {
  background-color: #2f8ee5;
  color: white;
  font-size: 1.1rem;
  padding: 0.6rem 1.2rem;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  margin-top: 1rem;
  transition: background-color 0.9s ease;
}

.submit-btn:hover {
  background-color: white;
  color: #1e3c;
  filter: brightness(0.9);
}

.submit-btn:active {
  transform: translateY(2px);
}

.link-btn {
  background-color: white;
  color: #2f6689;
  padding: 0.2rem 0.2rem;
}
</style>
