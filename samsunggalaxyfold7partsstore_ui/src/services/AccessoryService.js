import http from "../http-common"; 

class AccessoryService {
  getAllAccessorys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/accessory/accessorys`, searchDTO);
  }
 

  get(accessoryId) {
    return this.getRequest(`/accessory/${accessoryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/accessory?field=${matchData}`, null);
  }

  addAccessory(data) {
    return http.post("/accessory/addAccessory", data);
  }

  update(data) {
  	return http.post("/accessory/updateAccessory", data);
  }
  
  uploadImage(data,accessoryId) {
  	return http.postForm("/accessory/uploadImage/"+accessoryId, data);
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

export default new AccessoryService();
