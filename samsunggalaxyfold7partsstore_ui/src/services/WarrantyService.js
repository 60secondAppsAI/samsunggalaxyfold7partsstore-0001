import http from "../http-common"; 

class WarrantyService {
  getAllWarrantys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/warranty/warrantys`, searchDTO);
  }
 

  get(warrantyId) {
    return this.getRequest(`/warranty/${warrantyId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/warranty?field=${matchData}`, null);
  }

  addWarranty(data) {
    return http.post("/warranty/addWarranty", data);
  }

  update(data) {
  	return http.post("/warranty/updateWarranty", data);
  }
  
  uploadImage(data,warrantyId) {
  	return http.postForm("/warranty/uploadImage/"+warrantyId, data);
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

export default new WarrantyService();
