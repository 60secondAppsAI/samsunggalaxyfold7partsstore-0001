<template> 


    <div>
        <div class="row card-container">
            <div class="col payment-card" v-for="payment in payments" :key="payment.paymentId">
                <div class="payment-info">
                
                         <div class="payment-image">
                            <img :src="require('@/assets/a01.png')" alt="Payment image" class="payment-img" />
                        </div>

        		<div class="payment-name"><a :href="'#payment/' +  payment.paymentId"  target="_blank" class="payment-link">{{ payment.orderId }}</a></div>
		  	        		<div class="payment-detail">{{ payment.amount }}</div>
	  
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
        payments: Array,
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

.payment-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.payment-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.payment-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.payment-info {
    margin-top: 0px;
}

.payment-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.payment-details p {
    margin-top: 0px;
    text-align: left;
}

.payment-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.payment-image {
	height: 200px;

}

.payment-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
