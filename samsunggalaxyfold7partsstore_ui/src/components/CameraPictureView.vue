<template> 


    <div>
        <div class="row card-container">
            <div class="col camera-card" v-for="camera in cameras" :key="camera.cameraId">
                <div class="camera-info">
                
                         <div class="camera-image">
                            <img :src="require('@/assets/a01.png')" alt="Camera image" class="camera-img" />
                        </div>

        		<div class="camera-name"><a :href="'#camera/' +  camera.cameraId"  target="_blank" class="camera-link">{{ camera.megapixels }}</a></div>
		  	        		<div class="camera-detail">{{ camera.type }}</div>
	        		<div class="camera-detail">{{ camera.phoneId }}</div>
	  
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
        cameras: Array,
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

.camera-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.camera-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.camera-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.camera-info {
    margin-top: 0px;
}

.camera-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.camera-details p {
    margin-top: 0px;
    text-align: left;
}

.camera-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.camera-image {
	height: 200px;

}

.camera-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
