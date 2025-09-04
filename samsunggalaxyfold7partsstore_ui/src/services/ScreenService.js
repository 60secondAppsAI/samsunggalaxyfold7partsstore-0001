import http from "../http-common"; 

class ScreenService {
  getAllScreens(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/screen/screens`, searchDTO);
  }
 

  get(screenId) {
    return this.getRequest(`/screen/${screenId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/screen?field=${matchData}`, null);
  }

  addScreen(data) {
    return http.post("/screen/addScreen", data);
  }

  update(data) {
  	return http.post("/screen/updateScreen", data);
  }
  
  uploadImage(data,screenId) {
  	return http.postForm("/screen/uploadImage/"+screenId, data);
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

export default new ScreenService();
