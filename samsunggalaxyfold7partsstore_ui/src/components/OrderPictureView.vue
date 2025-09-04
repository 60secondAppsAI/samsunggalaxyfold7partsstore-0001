<template> 


    <div>
        <div class="row card-container">
            <div class="col order-card" v-for="order in orders" :key="order.orderId">
                <div class="order-info">
                
                         <div class="order-image">
                            <img :src="require('@/assets/a01.png')" alt="Order image" class="order-img" />
                        </div>

        		<div class="order-name"><a :href="'#order/' +  order.orderId"  target="_blank" class="order-link">{{ order.date }}</a></div>
		  	        		<div class="order-detail">{{ order.supplierId }}</div>
	  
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
        orders: Array,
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

.order-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.order-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.order-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.order-info {
    margin-top: 0px;
}

.order-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.order-details p {
    margin-top: 0px;
    text-align: left;
}

.order-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.order-image {
	height: 200px;

}

.order-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
