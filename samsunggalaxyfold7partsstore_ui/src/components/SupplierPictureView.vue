<template> 


    <div>
        <div class="row card-container">
            <div class="col supplier-card" v-for="supplier in suppliers" :key="supplier.supplierId">
                <div class="supplier-info">
                
                         <div class="supplier-image">
                            <img :src="require('@/assets/a01.png')" alt="Supplier image" class="supplier-img" />
                        </div>

        		<div class="supplier-name"><a :href="'#supplier/' +  supplier.supplierId"  target="_blank" class="supplier-link">{{ supplier.name }}</a></div>
		  	        		<div class="supplier-detail">{{ supplier.contactEmail }}</div>
	  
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
        suppliers: Array,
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

.supplier-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.supplier-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.supplier-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.supplier-info {
    margin-top: 0px;
}

.supplier-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.supplier-details p {
    margin-top: 0px;
    text-align: left;
}

.supplier-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.supplier-image {
	height: 200px;

}

.supplier-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
