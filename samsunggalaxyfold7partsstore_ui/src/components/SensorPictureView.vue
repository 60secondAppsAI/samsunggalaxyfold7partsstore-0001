<template> 


    <div>
        <div class="row card-container">
            <div class="col sensor-card" v-for="sensor in sensors" :key="sensor.sensorId">
                <div class="sensor-info">
                
                         <div class="sensor-image">
                            <img :src="require('@/assets/a01.png')" alt="Sensor image" class="sensor-img" />
                        </div>

        		<div class="sensor-name"><a :href="'#sensor/' +  sensor.sensorId"  target="_blank" class="sensor-link">{{ sensor.type }}</a></div>
		  	        		<div class="sensor-detail">{{ sensor.phoneId }}</div>
	  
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
        sensors: Array,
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

.sensor-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.sensor-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.sensor-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.sensor-info {
    margin-top: 0px;
}

.sensor-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.sensor-details p {
    margin-top: 0px;
    text-align: left;
}

.sensor-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.sensor-image {
	height: 200px;

}

.sensor-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
