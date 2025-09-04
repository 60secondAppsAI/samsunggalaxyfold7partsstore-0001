<template> 


    <div>
        <div class="row card-container">
            <div class="col customer-card" v-for="customer in customers" :key="customer.customerId">
                <div class="customer-info">
                
                         <div class="customer-image">
                            <img :src="require('@/assets/a01.png')" alt="Customer image" class="customer-img" />
                        </div>

        		<div class="customer-name"><a :href="'#customer/' +  customer.customerId"  target="_blank" class="customer-link">{{ customer.fullName }}</a></div>
		  	        		<div class="customer-detail">{{ customer.contactEmail }}</div>
	  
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
        customers: Array,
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

.customer-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.customer-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.customer-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.customer-info {
    margin-top: 0px;
}

.customer-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.customer-details p {
    margin-top: 0px;
    text-align: left;
}

.customer-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.customer-image {
	height: 200px;

}

.customer-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
