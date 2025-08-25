<template>
  <div class="navigation-buttons">

    <button v-if="previousPath" 
    class="back-button" 
    v-on:click="goBack">Back</button>

    <button v-if="nextPath" 
    :disabled="!canProceed" 
    class="next-button" 
    v-on:click="goNext">Next</button>
    
  </div>
</template>

<script>
import { computed } from 'vue';
import { useRouter } from 'vue-router';
import { useStore } from 'vuex';

export default {
    props: {
        previousPath: String,
        nextPath: String,
        requiredKey: String
    },
    setup(props) {
        const router = useRouter()
        const store = useStore()

        const goBack = () => {
            if (props.previousPath)
            router.push(props.previousPath)
        }

        const goNext = () => {
            if (props.nextPath) {
                router.push(props.nextPath)
            }
        }

        const canProceed = computed(() => {
            return !!store.state[props.requiredKey]
        })

        return {
            goBack,
            goNext,
            canProceed
        }
    }
}
</script>

<style scoped>
    .navigation-buttons {
        display: flex;
        justify-content: space-between;
        margin-top: 1.5rem;
    }
    .back-button,
    .next-button {
        padding: 0.5rem 1rem;
        border-radius: 0.375rem;
        font-weight: 500;
        cursor: pointer;
        transition: background-color 0.3s ease;
    }
    .back-button,
    .next-button {
        background-color: #d1d5db;
        color: #4e7e94;
    }
    .back-button:hover,
    .next-button:hover {
        background-color: #9ca3af;
    }
    .next-button:disabled {
        opacity: 0.5;
        cursor: not-allowed;
    }

</style>