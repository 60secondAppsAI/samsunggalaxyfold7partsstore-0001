
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Chipsets</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalChipsets = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalChipsets">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Chipset</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ChipsetId" type="text" placeholder="Enter ChipsetId" v-model="chipsetToAdd.chipsetId"></base-input>
  <base-input label="Model" type="text" placeholder="Enter Model" v-model="chipsetToAdd.model"></base-input>
  <base-input label="Manufacturer" type="text" placeholder="Enter Manufacturer" v-model="chipsetToAdd.manufacturer"></base-input>
  <base-input label="PhoneId" type="text" placeholder="Enter PhoneId" v-model="chipsetToAdd.phoneId"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Chipsets</span>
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
            <a-table :columns="columnsBound" :data-source="chipsets" :row-key="record => record.ChipsetId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="chipsetId" slot-scope="dataIndex">
	              	<router-link  :to="`/chipset/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <ChipsetPictureView :chipsets="chipsets" />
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
import ChipsetService from "../services/ChipsetService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ChipsetPictureView from './ChipsetPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const chipsetsColumns = [
  "chipsetId",
  "chipsetId"
]

export default {
  props: {
    chipsets: {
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
    ChipsetPictureView
  },

  data() {
    return {
      modalChipsets: false,
        isTableView: false,

      columns: [
        {
          title: 'Chipset Id',
		dataIndex: 'chipsetId',
          visible: true,
          scopedSlots: { customRender: 'chipsetId' },
          sorter: true
          //sorter: (a, b) => a.chipsetId - b.chipsetId,
          //sorter: (a, b) => a.chipsetId.localeCompare(b.chipsetId),
        },
        {
          title: 'Model',
		dataIndex: 'model',
          visible: true,
          scopedSlots: { customRender: 'model' },
          sorter: true
          //sorter: (a, b) => a.model - b.model,
          //sorter: (a, b) => a.model.localeCompare(b.model),
        },
        {
          title: 'Manufacturer',
		dataIndex: 'manufacturer',
          visible: true,
          scopedSlots: { customRender: 'manufacturer' },
          sorter: true
          //sorter: (a, b) => a.manufacturer - b.manufacturer,
          //sorter: (a, b) => a.manufacturer.localeCompare(b.manufacturer),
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
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} chipsets`,
			},

			chipsets: [],
			chipsetToAdd: {},

			chipsetsTable: {
				columns: [...chipsetsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'chipsetId',           // Column to sort by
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
			this.$root.$emit('searchQueryForChipsetsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderChipsetsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let chipsetsTableData = [];
			for (let i = 0; i < this.chipsets.length; i++) {
				chipsetsTableData.push({
					id: i,
					chipsetId: this.chipsets[i].chipsetId,
					chipsetId: this.chipsets[i].chipsetId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-chipsets', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalChipsets = false;
	
	      const currentDate = new Date().getTime();
	      this.chipsetToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.chipsetToAdd);
	      console.log(jsonData);
	      
	      const res = await ChipsetService.addChipset(jsonData);
	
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
	    this.renderChipsetsTable();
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

.chipset-link {
	color: #11ba81;
}

</style>
