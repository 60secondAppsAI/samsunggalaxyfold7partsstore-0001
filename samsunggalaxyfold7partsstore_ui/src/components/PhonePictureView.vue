<template> 


    <div>
        <div class="row card-container">
            <div class="col phone-card" v-for="phone in phones" :key="phone.phoneId">
                <div class="phone-info">
                
                         <div class="phone-image">
                            <img :src="require('@/assets/a01.png')" alt="Phone image" class="phone-img" />
                        </div>

        		<div class="phone-name"><a :href="'#phone/' +  phone.phoneId"  target="_blank" class="phone-link">{{ phone.modelNumber }}</a></div>
		  	        		<div class="phone-detail">{{ phone.releaseDate }}</div>
	        		<div class="phone-detail">{{ phone.price }}</div>
	  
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
        phones: Array,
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

.phone-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.phone-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.phone-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.phone-info {
    margin-top: 0px;
}

.phone-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.phone-details p {
    margin-top: 0px;
    text-align: left;
}

.phone-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.phone-image {
	height: 200px;

}

.phone-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
