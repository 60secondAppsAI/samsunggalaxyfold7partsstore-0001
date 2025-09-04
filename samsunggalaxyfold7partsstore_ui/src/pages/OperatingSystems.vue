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
            <operatingSystem-table
            v-if="operatingSystems && operatingSystems.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:operatingSystems="operatingSystems"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-operating-systems="getAllOperatingSystems"
             >

            </operatingSystem-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import OperatingSystemTable from "@/components/OperatingSystemTable";
import OperatingSystemService from "../services/OperatingSystemService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    OperatingSystemTable,
  },
  data() {
    return {
      operatingSystems: [],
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
    async getAllOperatingSystems(sortBy='operatingSystemId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await OperatingSystemService.getAllOperatingSystems(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.operatingSystems.length) {
					this.operatingSystems = response.data.operatingSystems;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching operatingSystems:", error);
        }
        
      } catch (error) {
        console.error("Error fetching operatingSystem details:", error);
      }
    },
  },
  mounted() {
    this.getAllOperatingSystems();
  },
  created() {
    this.$root.$on('searchQueryForOperatingSystemsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllOperatingSystems();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllOperatingSystems('operatingSystemId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
