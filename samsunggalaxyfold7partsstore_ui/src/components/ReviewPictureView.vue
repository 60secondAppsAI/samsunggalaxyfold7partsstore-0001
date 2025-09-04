<template> 


    <div>
        <div class="row card-container">
            <div class="col review-card" v-for="review in reviews" :key="review.reviewId">
                <div class="review-info">
                
                         <div class="review-image">
                            <img :src="require('@/assets/a01.png')" alt="Review image" class="review-img" />
                        </div>

        		<div class="review-name"><a :href="'#review/' +  review.reviewId"  target="_blank" class="review-link">{{ review.content }}</a></div>
		  	        		<div class="review-detail">{{ review.customerId }}</div>
	  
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
        reviews: Array,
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

.review-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.review-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.review-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.review-info {
    margin-top: 0px;
}

.review-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.review-details p {
    margin-top: 0px;
    text-align: left;
}

.review-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.review-image {
	height: 200px;

}

.review-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
