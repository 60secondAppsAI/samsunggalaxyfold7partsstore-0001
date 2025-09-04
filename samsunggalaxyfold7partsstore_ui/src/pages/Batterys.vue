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
            <battery-table
            v-if="batterys && batterys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:batterys="batterys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-batterys="getAllBatterys"
             >

            </battery-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BatteryTable from "@/components/BatteryTable";
import BatteryService from "../services/BatteryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BatteryTable,
  },
  data() {
    return {
      batterys: [],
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
    async getAllBatterys(sortBy='batteryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BatteryService.getAllBatterys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.batterys.length) {
					this.batterys = response.data.batterys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching batterys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching battery details:", error);
      }
    },
  },
  mounted() {
    this.getAllBatterys();
  },
  created() {
    this.$root.$on('searchQueryForBatterysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBatterys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBatterys('batteryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
