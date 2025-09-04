<template> 


    <div>
        <div class="row card-container">
            <div class="col memory-card" v-for="memory in memorys" :key="memory.memoryId">
                <div class="memory-info">
                
                         <div class="memory-image">
                            <img :src="require('@/assets/a01.png')" alt="Memory image" class="memory-img" />
                        </div>

        		<div class="memory-name"><a :href="'#memory/' +  memory.memoryId"  target="_blank" class="memory-link">{{ memory.type }}</a></div>
		  	        		<div class="memory-detail">{{ memory.size }}</div>
	        		<div class="memory-detail">{{ memory.phoneId }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        memorys: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.memory-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.memory-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.memory-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.memory-info {
    margin-top: 0px;
}

.memory-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.memory-details p {
    margin-top: 0px;
    text-align: left;
}

.memory-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.memory-image {
	height: 200px;

}

.memory-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
