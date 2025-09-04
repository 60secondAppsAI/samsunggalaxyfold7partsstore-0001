import http from "../http-common"; 

class OperatingSystemService {
  getAllOperatingSystems(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/operatingSystem/operatingSystems`, searchDTO);
  }
 

  get(operatingSystemId) {
    return this.getRequest(`/operatingSystem/${operatingSystemId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/operatingSystem?field=${matchData}`, null);
  }

  addOperatingSystem(data) {
    return http.post("/operatingSystem/addOperatingSystem", data);
  }

  update(data) {
  	return http.post("/operatingSystem/updateOperatingSystem", data);
  }
  
  uploadImage(data,operatingSystemId) {
  	return http.postForm("/operatingSystem/uploadImage/"+operatingSystemId, data);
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

export default new OperatingSystemService();
