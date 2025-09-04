<template> 


    <div>
        <div class="row card-container">
            <div class="col accessory-card" v-for="accessory in accessorys" :key="accessory.accessoryId">
                <div class="accessory-info">
                
                         <div class="accessory-image">
                            <img :src="require('@/assets/a01.png')" alt="Accessory image" class="accessory-img" />
                        </div>

        		<div class="accessory-name"><a :href="'#accessory/' +  accessory.accessoryId"  target="_blank" class="accessory-link">{{ accessory.name }}</a></div>
		  	        		<div class="accessory-detail">{{ accessory.compatiblePhone }}</div>
	  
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
        accessorys: Array,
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

.accessory-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.accessory-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.accessory-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.accessory-info {
    margin-top: 0px;
}

.accessory-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.accessory-details p {
    margin-top: 0px;
    text-align: left;
}

.accessory-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.accessory-image {
	height: 200px;

}

.accessory-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
