import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Phones from  '@/pages/Phones.vue';
import PhoneDetail from  '@/pages/PhoneDetail.vue';
import Screens from  '@/pages/Screens.vue';
import ScreenDetail from  '@/pages/ScreenDetail.vue';
import Batterys from  '@/pages/Batterys.vue';
import BatteryDetail from  '@/pages/BatteryDetail.vue';
import Cameras from  '@/pages/Cameras.vue';
import CameraDetail from  '@/pages/CameraDetail.vue';
import Chipsets from  '@/pages/Chipsets.vue';
import ChipsetDetail from  '@/pages/ChipsetDetail.vue';
import Memorys from  '@/pages/Memorys.vue';
import MemoryDetail from  '@/pages/MemoryDetail.vue';
import Storages from  '@/pages/Storages.vue';
import StorageDetail from  '@/pages/StorageDetail.vue';
import OperatingSystems from  '@/pages/OperatingSystems.vue';
import OperatingSystemDetail from  '@/pages/OperatingSystemDetail.vue';
import Connectivitys from  '@/pages/Connectivitys.vue';
import ConnectivityDetail from  '@/pages/ConnectivityDetail.vue';
import Sensors from  '@/pages/Sensors.vue';
import SensorDetail from  '@/pages/SensorDetail.vue';
import Accessorys from  '@/pages/Accessorys.vue';
import AccessoryDetail from  '@/pages/AccessoryDetail.vue';
import Suppliers from  '@/pages/Suppliers.vue';
import SupplierDetail from  '@/pages/SupplierDetail.vue';
import Orders from  '@/pages/Orders.vue';
import OrderDetail from  '@/pages/OrderDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Customers from  '@/pages/Customers.vue';
import CustomerDetail from  '@/pages/CustomerDetail.vue';
import Sales from  '@/pages/Sales.vue';
import SaleDetail from  '@/pages/SaleDetail.vue';
import Warrantys from  '@/pages/Warrantys.vue';
import WarrantyDetail from  '@/pages/WarrantyDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Employees from  '@/pages/Employees.vue';
import EmployeeDetail from  '@/pages/EmployeeDetail.vue';
import Repairs from  '@/pages/Repairs.vue';
import RepairDetail from  '@/pages/RepairDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/phones',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/phones',
		name: 'Phones',
		layout: DefaultLayout,
		component: Phones,
	},
	{
	    path: '/phone/:phoneId', 
	    name: 'PhoneDetail',
		layout: DefaultLayout,
	    component: PhoneDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/screens',
		name: 'Screens',
		layout: DefaultLayout,
		component: Screens,
	},
	{
	    path: '/screen/:screenId', 
	    name: 'ScreenDetail',
		layout: DefaultLayout,
	    component: ScreenDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/batterys',
		name: 'Batterys',
		layout: DefaultLayout,
		component: Batterys,
	},
	{
	    path: '/battery/:batteryId', 
	    name: 'BatteryDetail',
		layout: DefaultLayout,
	    component: BatteryDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/cameras',
		name: 'Cameras',
		layout: DefaultLayout,
		component: Cameras,
	},
	{
	    path: '/camera/:cameraId', 
	    name: 'CameraDetail',
		layout: DefaultLayout,
	    component: CameraDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/chipsets',
		name: 'Chipsets',
		layout: DefaultLayout,
		component: Chipsets,
	},
	{
	    path: '/chipset/:chipsetId', 
	    name: 'ChipsetDetail',
		layout: DefaultLayout,
	    component: ChipsetDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/memorys',
		name: 'Memorys',
		layout: DefaultLayout,
		component: Memorys,
	},
	{
	    path: '/memory/:memoryId', 
	    name: 'MemoryDetail',
		layout: DefaultLayout,
	    component: MemoryDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/storages',
		name: 'Storages',
		layout: DefaultLayout,
		component: Storages,
	},
	{
	    path: '/storage/:storageId', 
	    name: 'StorageDetail',
		layout: DefaultLayout,
	    component: StorageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/operatingSystems',
		name: 'OperatingSystems',
		layout: DefaultLayout,
		component: OperatingSystems,
	},
	{
	    path: '/operatingSystem/:operatingSystemId', 
	    name: 'OperatingSystemDetail',
		layout: DefaultLayout,
	    component: OperatingSystemDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/connectivitys',
		name: 'Connectivitys',
		layout: DefaultLayout,
		component: Connectivitys,
	},
	{
	    path: '/connectivity/:connectivityId', 
	    name: 'ConnectivityDetail',
		layout: DefaultLayout,
	    component: ConnectivityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/sensors',
		name: 'Sensors',
		layout: DefaultLayout,
		component: Sensors,
	},
	{
	    path: '/sensor/:sensorId', 
	    name: 'SensorDetail',
		layout: DefaultLayout,
	    component: SensorDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/accessorys',
		name: 'Accessorys',
		layout: DefaultLayout,
		component: Accessorys,
	},
	{
	    path: '/accessory/:accessoryId', 
	    name: 'AccessoryDetail',
		layout: DefaultLayout,
	    component: AccessoryDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/suppliers',
		name: 'Suppliers',
		layout: DefaultLayout,
		component: Suppliers,
	},
	{
	    path: '/supplier/:supplierId', 
	    name: 'SupplierDetail',
		layout: DefaultLayout,
	    component: SupplierDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/orders',
		name: 'Orders',
		layout: DefaultLayout,
		component: Orders,
	},
	{
	    path: '/order/:orderId', 
	    name: 'OrderDetail',
		layout: DefaultLayout,
	    component: OrderDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/customers',
		name: 'Customers',
		layout: DefaultLayout,
		component: Customers,
	},
	{
	    path: '/customer/:customerId', 
	    name: 'CustomerDetail',
		layout: DefaultLayout,
	    component: CustomerDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/sales',
		name: 'Sales',
		layout: DefaultLayout,
		component: Sales,
	},
	{
	    path: '/sale/:saleId', 
	    name: 'SaleDetail',
		layout: DefaultLayout,
	    component: SaleDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/warrantys',
		name: 'Warrantys',
		layout: DefaultLayout,
		component: Warrantys,
	},
	{
	    path: '/warranty/:warrantyId', 
	    name: 'WarrantyDetail',
		layout: DefaultLayout,
	    component: WarrantyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/employees',
		name: 'Employees',
		layout: DefaultLayout,
		component: Employees,
	},
	{
	    path: '/employee/:employeeId', 
	    name: 'EmployeeDetail',
		layout: DefaultLayout,
	    component: EmployeeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/repairs',
		name: 'Repairs',
		layout: DefaultLayout,
		component: Repairs,
	},
	{
	    path: '/repair/:repairId', 
	    name: 'RepairDetail',
		layout: DefaultLayout,
	    component: RepairDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
