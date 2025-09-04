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
            <memory-table
            v-if="memorys && memorys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:memorys="memorys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-memorys="getAllMemorys"
             >

            </memory-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import MemoryTable from "@/components/MemoryTable";
import MemoryService from "../services/MemoryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    MemoryTable,
  },
  data() {
    return {
      memorys: [],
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
    async getAllMemorys(sortBy='memoryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await MemoryService.getAllMemorys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.memorys.length) {
					this.memorys = response.data.memorys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching memorys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching memory details:", error);
      }
    },
  },
  mounted() {
    this.getAllMemorys();
  },
  created() {
    this.$root.$on('searchQueryForMemorysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllMemorys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllMemorys('memoryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
