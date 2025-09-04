<template> 


    <div>
        <div class="row card-container">
            <div class="col warranty-card" v-for="warranty in warrantys" :key="warranty.warrantyId">
                <div class="warranty-info">
                
                         <div class="warranty-image">
                            <img :src="require('@/assets/a01.png')" alt="Warranty image" class="warranty-img" />
                        </div>

        		<div class="warranty-name"><a :href="'#warranty/' +  warranty.warrantyId"  target="_blank" class="warranty-link">{{ warranty.duration }}</a></div>
		  	        		<div class="warranty-detail">{{ warranty.phoneId }}</div>
	  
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
        warrantys: Array,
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

.warranty-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.warranty-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.warranty-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.warranty-info {
    margin-top: 0px;
}

.warranty-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.warranty-details p {
    margin-top: 0px;
    text-align: left;
}

.warranty-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.warranty-image {
	height: 200px;

}

.warranty-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
