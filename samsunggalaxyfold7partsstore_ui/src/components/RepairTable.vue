
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Repairs</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalRepairs = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalRepairs">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Repair</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="RepairId" type="text" placeholder="Enter RepairId" v-model="repairToAdd.repairId"></base-input>
  <base-input label="PhoneId" type="text" placeholder="Enter PhoneId" v-model="repairToAdd.phoneId"></base-input>
  <base-input label="Date" type="text" placeholder="Enter Date" v-model="repairToAdd.date"></base-input>
  <base-input label="EmployeeId" type="text" placeholder="Enter EmployeeId" v-model="repairToAdd.employeeId"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Repairs</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="repairs" :row-key="record => record.RepairId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="repairId" slot-scope="dataIndex">
	              	<router-link  :to="`/repair/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <RepairPictureView :repairs="repairs" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import RepairService from "../services/RepairService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import RepairPictureView from './RepairPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const repairsColumns = [
  "repairId",
  "repairId"
]

export default {
  props: {
    repairs: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    RepairPictureView
  },

  data() {
    return {
      modalRepairs: false,
        isTableView: false,

      columns: [
        {
          title: 'Repair Id',
		dataIndex: 'repairId',
          visible: true,
          scopedSlots: { customRender: 'repairId' },
          sorter: true
          //sorter: (a, b) => a.repairId - b.repairId,
          //sorter: (a, b) => a.repairId.localeCompare(b.repairId),
        },
        {
          title: 'Phone Id',
		dataIndex: 'phoneId',
          visible: true,
          scopedSlots: { customRender: 'phoneId' },
          sorter: true
          //sorter: (a, b) => a.phoneId - b.phoneId,
          //sorter: (a, b) => a.phoneId.localeCompare(b.phoneId),
        },
        {
          title: 'Date',
		dataIndex: 'date',
          visible: true,
          scopedSlots: { customRender: 'date' },
          sorter: true
          //sorter: (a, b) => a.date - b.date,
          //sorter: (a, b) => a.date.localeCompare(b.date),
        },
        {
          title: 'Employee Id',
		dataIndex: 'employeeId',
          visible: true,
          scopedSlots: { customRender: 'employeeId' },
          sorter: true
          //sorter: (a, b) => a.employeeId - b.employeeId,
          //sorter: (a, b) => a.employeeId.localeCompare(b.employeeId),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} repairs`,
			},

			repairs: [],
			repairToAdd: {},

			repairsTable: {
				columns: [...repairsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'repairId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForRepairsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderRepairsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let repairsTableData = [];
			for (let i = 0; i < this.repairs.length; i++) {
				repairsTableData.push({
					id: i,
					repairId: this.repairs[i].repairId,
					repairId: this.repairs[i].repairId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-repairs', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPhoneDetail(id) {
	      this.$router.push({ name: 'PhoneDetail', params: { phoneId: id.toString() }})
	    },
	    routingToScreenDetail(id) {
	      this.$router.push({ name: 'ScreenDetail', params: { screenId: id.toString() }})
	    },
	    routingToBatteryDetail(id) {
	      this.$router.push({ name: 'BatteryDetail', params: { batteryId: id.toString() }})
	    },
	    routingToCameraDetail(id) {
	      this.$router.push({ name: 'CameraDetail', params: { cameraId: id.toString() }})
	    },
	    routingToChipsetDetail(id) {
	      this.$router.push({ name: 'ChipsetDetail', params: { chipsetId: id.toString() }})
	    },
	    routingToMemoryDetail(id) {
	      this.$router.push({ name: 'MemoryDetail', params: { memoryId: id.toString() }})
	    },
	    routingToStorageDetail(id) {
	      this.$router.push({ name: 'StorageDetail', params: { storageId: id.toString() }})
	    },
	    routingToOperatingSystemDetail(id) {
	      this.$router.push({ name: 'OperatingSystemDetail', params: { operatingSystemId: id.toString() }})
	    },
	    routingToConnectivityDetail(id) {
	      this.$router.push({ name: 'ConnectivityDetail', params: { connectivityId: id.toString() }})
	    },
	    routingToSensorDetail(id) {
	      this.$router.push({ name: 'SensorDetail', params: { sensorId: id.toString() }})
	    },
	    routingToAccessoryDetail(id) {
	      this.$router.push({ name: 'AccessoryDetail', params: { accessoryId: id.toString() }})
	    },
	    routingToSupplierDetail(id) {
	      this.$router.push({ name: 'SupplierDetail', params: { supplierId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToCustomerDetail(id) {
	      this.$router.push({ name: 'CustomerDetail', params: { customerId: id.toString() }})
	    },
	    routingToSaleDetail(id) {
	      this.$router.push({ name: 'SaleDetail', params: { saleId: id.toString() }})
	    },
	    routingToWarrantyDetail(id) {
	      this.$router.push({ name: 'WarrantyDetail', params: { warrantyId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToEmployeeDetail(id) {
	      this.$router.push({ name: 'EmployeeDetail', params: { employeeId: id.toString() }})
	    },
	    routingToRepairDetail(id) {
	      this.$router.push({ name: 'RepairDetail', params: { repairId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalRepairs = false;
	
	      const currentDate = new Date().getTime();
	      this.repairToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.repairToAdd);
	      console.log(jsonData);
	      
	      const res = await RepairService.addRepair(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderRepairsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.repair-link {
	color: #11ba81;
}

</style>
