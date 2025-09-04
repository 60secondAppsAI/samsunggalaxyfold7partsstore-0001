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
            <chipset-table
            v-if="chipsets && chipsets.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:chipsets="chipsets"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-chipsets="getAllChipsets"
             >

            </chipset-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ChipsetTable from "@/components/ChipsetTable";
import ChipsetService from "../services/ChipsetService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ChipsetTable,
  },
  data() {
    return {
      chipsets: [],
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
    async getAllChipsets(sortBy='chipsetId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ChipsetService.getAllChipsets(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.chipsets.length) {
					this.chipsets = response.data.chipsets;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching chipsets:", error);
        }
        
      } catch (error) {
        console.error("Error fetching chipset details:", error);
      }
    },
  },
  mounted() {
    this.getAllChipsets();
  },
  created() {
    this.$root.$on('searchQueryForChipsetsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllChipsets();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllChipsets('chipsetId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
