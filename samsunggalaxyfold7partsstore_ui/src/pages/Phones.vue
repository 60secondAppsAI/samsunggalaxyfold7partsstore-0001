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
            <phone-table
            v-if="phones && phones.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:phones="phones"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-phones="getAllPhones"
             >

            </phone-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PhoneTable from "@/components/PhoneTable";
import PhoneService from "../services/PhoneService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PhoneTable,
  },
  data() {
    return {
      phones: [],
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
    async getAllPhones(sortBy='phoneId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PhoneService.getAllPhones(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.phones.length) {
					this.phones = response.data.phones;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching phones:", error);
        }
        
      } catch (error) {
        console.error("Error fetching phone details:", error);
      }
    },
  },
  mounted() {
    this.getAllPhones();
  },
  created() {
    this.$root.$on('searchQueryForPhonesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPhones();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPhones('phoneId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
