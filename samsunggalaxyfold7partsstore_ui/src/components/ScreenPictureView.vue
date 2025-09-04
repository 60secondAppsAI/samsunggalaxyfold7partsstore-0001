<template> 


    <div>
        <div class="row card-container">
            <div class="col screen-card" v-for="screen in screens" :key="screen.screenId">
                <div class="screen-info">
                
                         <div class="screen-image">
                            <img :src="require('@/assets/a01.png')" alt="Screen image" class="screen-img" />
                        </div>

        		<div class="screen-name"><a :href="'#screen/' +  screen.screenId"  target="_blank" class="screen-link">{{ screen.size }}</a></div>
		  	        		<div class="screen-detail">{{ screen.resolution }}</div>
	        		<div class="screen-detail">{{ screen.phoneId }}</div>
	  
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
        screens: Array,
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

.screen-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.screen-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.screen-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.screen-info {
    margin-top: 0px;
}

.screen-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.screen-details p {
    margin-top: 0px;
    text-align: left;
}

.screen-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.screen-image {
	height: 200px;

}

.screen-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
