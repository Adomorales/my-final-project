<template>
  <div v-if="show" :class="['toast', type]" role="alert">{{ message }}</div>
</template>

<script>
export default {
    props: {
        show: {
            type: Boolean,
            default: false
        },
        message: {
            type: String,
            default: ''
        },
        type: {
            type: String,
            default: 'info'
        },
        duration: {
            type: Number,
            default: 3000
        },
    },
    emits: ['update:show', 'close'],
    data() {
        return {
            _timer: null
        }
    },
    watch: {
        show(val) {
            if (val) {
                clearTimeout(this._timer);
                this._timer = setTimeout(() => {
                    this.$emit('update:show', false);
                    this.$emit('close');
                }, this.duration);
            }
        }
    },
    beforeUnmount() {
        clearTimeout(this._timer);
    },
}
</script>
    
<style scoped>

    .toast {
        position: fixed;
        bottom: 20px;
        right: 20px;
        padding: 12px 20px;
        color: white;
        border-radius: 8px;
        z-index: 9999;
    }
    .toast.success {
        background-color: #4caf50;
    }
    .toast.error {
        background-color: #f44336;
    }
    .toast.info {
        background-color: #2196f3;
    }
    .toast.warning {
        background-color: #ff9800;
    }
</style>