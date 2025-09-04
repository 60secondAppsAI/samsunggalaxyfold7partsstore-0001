<template> 


    <div>
        <div class="row card-container">
            <div class="col operatingSystem-card" v-for="operatingSystem in operatingSystems" :key="operatingSystem.operatingSystemId">
                <div class="operatingSystem-info">
                
                         <div class="operatingSystem-image">
                            <img :src="require('@/assets/a01.png')" alt="OperatingSystem image" class="operatingSystem-img" />
                        </div>

        		<div class="operatingSystem-name"><a :href="'#operatingSystem/' +  operatingSystem.operatingSystemId"  target="_blank" class="operatingSystem-link">{{ operatingSystem.name }}</a></div>
		  	        		<div class="operatingSystem-detail">{{ operatingSystem.version }}</div>
	        		<div class="operatingSystem-detail">{{ operatingSystem.phoneId }}</div>
	  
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
        operatingSystems: Array,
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

.operatingSystem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.operatingSystem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.operatingSystem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.operatingSystem-info {
    margin-top: 0px;
}

.operatingSystem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.operatingSystem-details p {
    margin-top: 0px;
    text-align: left;
}

.operatingSystem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.operatingSystem-image {
	height: 200px;

}

.operatingSystem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
