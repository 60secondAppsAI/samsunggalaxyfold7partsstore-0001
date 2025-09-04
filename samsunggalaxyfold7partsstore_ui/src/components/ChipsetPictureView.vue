<template> 


    <div>
        <div class="row card-container">
            <div class="col chipset-card" v-for="chipset in chipsets" :key="chipset.chipsetId">
                <div class="chipset-info">
                
                         <div class="chipset-image">
                            <img :src="require('@/assets/a01.png')" alt="Chipset image" class="chipset-img" />
                        </div>

        		<div class="chipset-name"><a :href="'#chipset/' +  chipset.chipsetId"  target="_blank" class="chipset-link">{{ chipset.model }}</a></div>
		  	        		<div class="chipset-detail">{{ chipset.manufacturer }}</div>
	        		<div class="chipset-detail">{{ chipset.phoneId }}</div>
	  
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
        chipsets: Array,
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

.chipset-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.chipset-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.chipset-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.chipset-info {
    margin-top: 0px;
}

.chipset-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.chipset-details p {
    margin-top: 0px;
    text-align: left;
}

.chipset-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.chipset-image {
	height: 200px;

}

.chipset-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
