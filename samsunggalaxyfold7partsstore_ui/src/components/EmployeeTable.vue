
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Employees</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalEmployees = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalEmployees">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Employee</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="EmployeeId" type="text" placeholder="Enter EmployeeId" v-model="employeeToAdd.employeeId"></base-input>
  <base-input label="Name" type="text" placeholder="Enter Name" v-model="employeeToAdd.name"></base-input>
  <base-input label="Position" type="text" placeholder="Enter Position" v-model="employeeToAdd.position"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Employees</span>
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
            <a-table :columns="columnsBound" :data-source="employees" :row-key="record => record.EmployeeId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="employeeId" slot-scope="dataIndex">
	              	<router-link  :to="`/employee/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <EmployeePictureView :employees="employees" />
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
import EmployeeService from "../services/EmployeeService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import EmployeePictureView from './EmployeePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const employeesColumns = [
  "employeeId",
  "employeeId"
]

export default {
  props: {
    employees: {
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
    EmployeePictureView
  },

  data() {
    return {
      modalEmployees: false,
        isTableView: false,

      columns: [
        {
          title: 'Employee Id',
		dataIndex: 'employeeId',
          visible: true,
          scopedSlots: { customRender: 'employeeId' },
          sorter: true
          //sorter: (a, b) => a.employeeId - b.employeeId,
          //sorter: (a, b) => a.employeeId.localeCompare(b.employeeId),
        },
        {
          title: 'Name',
		dataIndex: 'name',
          visible: true,
          scopedSlots: { customRender: 'name' },
          sorter: true
          //sorter: (a, b) => a.name - b.name,
          //sorter: (a, b) => a.name.localeCompare(b.name),
        },
        {
          title: 'Position',
		dataIndex: 'position',
          visible: true,
          scopedSlots: { customRender: 'position' },
          sorter: true
          //sorter: (a, b) => a.position - b.position,
          //sorter: (a, b) => a.position.localeCompare(b.position),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} employees`,
			},

			employees: [],
			employeeToAdd: {},

			employeesTable: {
				columns: [...employeesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'employeeId',           // Column to sort by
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
			this.$root.$emit('searchQueryForEmployeesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderEmployeesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let employeesTableData = [];
			for (let i = 0; i < this.employees.length; i++) {
				employeesTableData.push({
					id: i,
					employeeId: this.employees[i].employeeId,
					employeeId: this.employees[i].employeeId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-employees', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalEmployees = false;
	
	      const currentDate = new Date().getTime();
	      this.employeeToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.employeeToAdd);
	      console.log(jsonData);
	      
	      const res = await EmployeeService.addEmployee(jsonData);
	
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
	    this.renderEmployeesTable();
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

.employee-link {
	color: #11ba81;
}

</style>
