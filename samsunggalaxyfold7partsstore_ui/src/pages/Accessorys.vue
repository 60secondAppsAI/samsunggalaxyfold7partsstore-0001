<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <accessory-table
            v-if="accessorys && accessorys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:accessorys="accessorys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-accessorys="getAllAccessorys"
             >

            </accessory-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AccessoryTable from "@/components/AccessoryTable";
import AccessoryService from "../services/AccessoryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AccessoryTable,
  },
  data() {
    return {
      accessorys: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllAccessorys(sortBy='accessoryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AccessoryService.getAllAccessorys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.accessorys.length) {
					this.accessorys = response.data.accessorys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching accessorys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching accessory details:", error);
      }
    },
  },
  mounted() {
    this.getAllAccessorys();
  },
  created() {
    this.$root.$on('searchQueryForAccessorysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAccessorys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAccessorys('accessoryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
