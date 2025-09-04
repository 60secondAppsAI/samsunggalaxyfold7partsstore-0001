<template> 


    <div>
        <div class="row card-container">
            <div class="col battery-card" v-for="battery in batterys" :key="battery.batteryId">
                <div class="battery-info">
                
                         <div class="battery-image">
                            <img :src="require('@/assets/a01.png')" alt="Battery image" class="battery-img" />
                        </div>

        		<div class="battery-name"><a :href="'#battery/' +  battery.batteryId"  target="_blank" class="battery-link">{{ battery.capacity }}</a></div>
		  	        		<div class="battery-detail">{{ battery.type }}</div>
	        		<div class="battery-detail">{{ battery.phoneId }}</div>
	  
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
        batterys: Array,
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

.battery-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.battery-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.battery-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.battery-info {
    margin-top: 0px;
}

.battery-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.battery-details p {
    margin-top: 0px;
    text-align: left;
}

.battery-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.battery-image {
	height: 200px;

}

.battery-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
