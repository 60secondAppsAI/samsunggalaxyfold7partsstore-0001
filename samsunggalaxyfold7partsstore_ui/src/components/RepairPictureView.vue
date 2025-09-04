<template> 


    <div>
        <div class="row card-container">
            <div class="col repair-card" v-for="repair in repairs" :key="repair.repairId">
                <div class="repair-info">
                
                         <div class="repair-image">
                            <img :src="require('@/assets/a01.png')" alt="Repair image" class="repair-img" />
                        </div>

        		<div class="repair-name"><a :href="'#repair/' +  repair.repairId"  target="_blank" class="repair-link">{{ repair.phoneId }}</a></div>
		  	        		<div class="repair-detail">{{ repair.date }}</div>
	        		<div class="repair-detail">{{ repair.employeeId }}</div>
	  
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
        repairs: Array,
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

.repair-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.repair-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.repair-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.repair-info {
    margin-top: 0px;
}

.repair-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.repair-details p {
    margin-top: 0px;
    text-align: left;
}

.repair-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.repair-image {
	height: 200px;

}

.repair-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
