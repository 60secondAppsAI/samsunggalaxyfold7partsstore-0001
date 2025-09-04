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
            <sale-table
            v-if="sales && sales.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:sales="sales"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-sales="getAllSales"
             >

            </sale-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SaleTable from "@/components/SaleTable";
import SaleService from "../services/SaleService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SaleTable,
  },
  data() {
    return {
      sales: [],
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
    async getAllSales(sortBy='saleId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SaleService.getAllSales(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.sales.length) {
					this.sales = response.data.sales;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching sales:", error);
        }
        
      } catch (error) {
        console.error("Error fetching sale details:", error);
      }
    },
  },
  mounted() {
    this.getAllSales();
  },
  created() {
    this.$root.$on('searchQueryForSalesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSales();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSales('saleId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
