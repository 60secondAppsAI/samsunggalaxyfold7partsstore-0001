<template> 


    <div>
        <div class="row card-container">
            <div class="col employee-card" v-for="employee in employees" :key="employee.employeeId">
                <div class="employee-info">
                
                         <div class="employee-image">
                            <img :src="require('@/assets/a01.png')" alt="Employee image" class="employee-img" />
                        </div>

        		<div class="employee-name"><a :href="'#employee/' +  employee.employeeId"  target="_blank" class="employee-link">{{ employee.name }}</a></div>
		  	        		<div class="employee-detail">{{ employee.position }}</div>
	  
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
        employees: Array,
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

.employee-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.employee-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.employee-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.employee-info {
    margin-top: 0px;
}

.employee-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.employee-details p {
    margin-top: 0px;
    text-align: left;
}

.employee-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.employee-image {
	height: 200px;

}

.employee-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
