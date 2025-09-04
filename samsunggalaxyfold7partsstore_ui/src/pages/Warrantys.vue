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
            <warranty-table
            v-if="warrantys && warrantys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:warrantys="warrantys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-warrantys="getAllWarrantys"
             >

            </warranty-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import WarrantyTable from "@/components/WarrantyTable";
import WarrantyService from "../services/WarrantyService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    WarrantyTable,
  },
  data() {
    return {
      warrantys: [],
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
    async getAllWarrantys(sortBy='warrantyId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await WarrantyService.getAllWarrantys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.warrantys.length) {
					this.warrantys = response.data.warrantys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching warrantys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching warranty details:", error);
      }
    },
  },
  mounted() {
    this.getAllWarrantys();
  },
  created() {
    this.$root.$on('searchQueryForWarrantysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllWarrantys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllWarrantys('warrantyId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
