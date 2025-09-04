import http from "../http-common"; 

class RepairService {
  getAllRepairs(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/repair/repairs`, searchDTO);
  }
 

  get(repairId) {
    return this.getRequest(`/repair/${repairId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/repair?field=${matchData}`, null);
  }

  addRepair(data) {
    return http.post("/repair/addRepair", data);
  }

  update(data) {
  	return http.post("/repair/updateRepair", data);
  }
  
  uploadImage(data,repairId) {
  	return http.postForm("/repair/uploadImage/"+repairId, data);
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

export default new RepairService();
