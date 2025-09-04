import http from "../http-common"; 

class ConnectivityService {
  getAllConnectivitys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/connectivity/connectivitys`, searchDTO);
  }
 

  get(connectivityId) {
    return this.getRequest(`/connectivity/${connectivityId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/connectivity?field=${matchData}`, null);
  }

  addConnectivity(data) {
    return http.post("/connectivity/addConnectivity", data);
  }

  update(data) {
  	return http.post("/connectivity/updateConnectivity", data);
  }
  
  uploadImage(data,connectivityId) {
  	return http.postForm("/connectivity/uploadImage/"+connectivityId, data);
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

export default new ConnectivityService();
