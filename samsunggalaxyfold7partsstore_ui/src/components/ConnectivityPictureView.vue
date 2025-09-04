<template> 


    <div>
        <div class="row card-container">
            <div class="col connectivity-card" v-for="connectivity in connectivitys" :key="connectivity.connectivityId">
                <div class="connectivity-info">
                
                         <div class="connectivity-image">
                            <img :src="require('@/assets/a01.png')" alt="Connectivity image" class="connectivity-img" />
                        </div>

        		<div class="connectivity-name"><a :href="'#connectivity/' +  connectivity.connectivityId"  target="_blank" class="connectivity-link">{{ connectivity.type }}</a></div>
		  	        		<div class="connectivity-detail">{{ connectivity.phoneId }}</div>
	  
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
        connectivitys: Array,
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

.connectivity-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.connectivity-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.connectivity-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.connectivity-info {
    margin-top: 0px;
}

.connectivity-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.connectivity-details p {
    margin-top: 0px;
    text-align: left;
}

.connectivity-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.connectivity-image {
	height: 200px;

}

.connectivity-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
