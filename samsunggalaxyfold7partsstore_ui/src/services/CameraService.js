import http from "../http-common"; 

class CameraService {
  getAllCameras(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/camera/cameras`, searchDTO);
  }
 

  get(cameraId) {
    return this.getRequest(`/camera/${cameraId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/camera?field=${matchData}`, null);
  }

  addCamera(data) {
    return http.post("/camera/addCamera", data);
  }

  update(data) {
  	return http.post("/camera/updateCamera", data);
  }
  
  uploadImage(data,cameraId) {
  	return http.postForm("/camera/uploadImage/"+cameraId, data);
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

export default new CameraService();
