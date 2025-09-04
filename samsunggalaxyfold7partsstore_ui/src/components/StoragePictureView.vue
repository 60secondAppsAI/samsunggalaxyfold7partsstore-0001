<template> 


    <div>
        <div class="row card-container">
            <div class="col storage-card" v-for="storage in storages" :key="storage.storageId">
                <div class="storage-info">
                
                         <div class="storage-image">
                            <img :src="require('@/assets/a01.png')" alt="Storage image" class="storage-img" />
                        </div>

        		<div class="storage-name"><a :href="'#storage/' +  storage.storageId"  target="_blank" class="storage-link">{{ storage.capacity }}</a></div>
		  	        		<div class="storage-detail">{{ storage.type }}</div>
	        		<div class="storage-detail">{{ storage.phoneId }}</div>
	  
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
        storages: Array,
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

.storage-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.storage-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.storage-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.storage-info {
    margin-top: 0px;
}

.storage-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.storage-details p {
    margin-top: 0px;
    text-align: left;
}

.storage-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.storage-image {
	height: 200px;

}

.storage-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
