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
            <screen-table
            v-if="screens && screens.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:screens="screens"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-screens="getAllScreens"
             >

            </screen-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ScreenTable from "@/components/ScreenTable";
import ScreenService from "../services/ScreenService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ScreenTable,
  },
  data() {
    return {
      screens: [],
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
    async getAllScreens(sortBy='screenId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ScreenService.getAllScreens(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.screens.length) {
					this.screens = response.data.screens;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching screens:", error);
        }
        
      } catch (error) {
        console.error("Error fetching screen details:", error);
      }
    },
  },
  mounted() {
    this.getAllScreens();
  },
  created() {
    this.$root.$on('searchQueryForScreensChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllScreens();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllScreens('screenId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
