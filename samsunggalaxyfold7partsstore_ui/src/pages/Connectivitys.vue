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
            <connectivity-table
            v-if="connectivitys && connectivitys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:connectivitys="connectivitys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-connectivitys="getAllConnectivitys"
             >

            </connectivity-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ConnectivityTable from "@/components/ConnectivityTable";
import ConnectivityService from "../services/ConnectivityService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ConnectivityTable,
  },
  data() {
    return {
      connectivitys: [],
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
    async getAllConnectivitys(sortBy='connectivityId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ConnectivityService.getAllConnectivitys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.connectivitys.length) {
					this.connectivitys = response.data.connectivitys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching connectivitys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching connectivity details:", error);
      }
    },
  },
  mounted() {
    this.getAllConnectivitys();
  },
  created() {
    this.$root.$on('searchQueryForConnectivitysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllConnectivitys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllConnectivitys('connectivityId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
