import http from "../http-common"; 

class BatteryService {
  getAllBatterys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/battery/batterys`, searchDTO);
  }
 

  get(batteryId) {
    return this.getRequest(`/battery/${batteryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/battery?field=${matchData}`, null);
  }

  addBattery(data) {
    return http.post("/battery/addBattery", data);
  }

  update(data) {
  	return http.post("/battery/updateBattery", data);
  }
  
  uploadImage(data,batteryId) {
  	return http.postForm("/battery/uploadImage/"+batteryId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new BatteryService();
