<template> 


    <div>
        <div class="row card-container">
            <div class="col sale-card" v-for="sale in sales" :key="sale.saleId">
                <div class="sale-info">
                
                         <div class="sale-image">
                            <img :src="require('@/assets/a01.png')" alt="Sale image" class="sale-img" />
                        </div>

        		<div class="sale-name"><a :href="'#sale/' +  sale.saleId"  target="_blank" class="sale-link">{{ sale.date }}</a></div>
		  	        		<div class="sale-detail">{{ sale.customerId }}</div>
	  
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
        sales: Array,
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

.sale-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.sale-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.sale-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.sale-info {
    margin-top: 0px;
}

.sale-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.sale-details p {
    margin-top: 0px;
    text-align: left;
}

.sale-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.sale-image {
	height: 200px;

}

.sale-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
