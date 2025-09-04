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
            <camera-table
            v-if="cameras && cameras.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:cameras="cameras"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-cameras="getAllCameras"
             >

            </camera-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import CameraTable from "@/components/CameraTable";
import CameraService from "../services/CameraService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    CameraTable,
  },
  data() {
    return {
      cameras: [],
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
    async getAllCameras(sortBy='cameraId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await CameraService.getAllCameras(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.cameras.length) {
					this.cameras = response.data.cameras;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching cameras:", error);
        }
        
      } catch (error) {
        console.error("Error fetching camera details:", error);
      }
    },
  },
  mounted() {
    this.getAllCameras();
  },
  created() {
    this.$root.$on('searchQueryForCamerasChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllCameras();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllCameras('cameraId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
