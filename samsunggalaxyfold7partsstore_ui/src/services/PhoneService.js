import http from "../http-common"; 

class PhoneService {
  getAllPhones(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/phone/phones`, searchDTO);
  }
 

  get(phoneId) {
    return this.getRequest(`/phone/${phoneId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/phone?field=${matchData}`, null);
  }

  addPhone(data) {
    return http.post("/phone/addPhone", data);
  }

  update(data) {
  	return http.post("/phone/updatePhone", data);
  }
  
  uploadImage(data,phoneId) {
  	return http.postForm("/phone/uploadImage/"+phoneId, data);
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

export default new PhoneService();
