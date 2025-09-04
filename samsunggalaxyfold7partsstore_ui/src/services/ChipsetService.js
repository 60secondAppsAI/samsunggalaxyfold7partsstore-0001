import http from "../http-common"; 

class ChipsetService {
  getAllChipsets(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/chipset/chipsets`, searchDTO);
  }
 

  get(chipsetId) {
    return this.getRequest(`/chipset/${chipsetId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/chipset?field=${matchData}`, null);
  }

  addChipset(data) {
    return http.post("/chipset/addChipset", data);
  }

  update(data) {
  	return http.post("/chipset/updateChipset", data);
  }
  
  uploadImage(data,chipsetId) {
  	return http.postForm("/chipset/uploadImage/"+chipsetId, data);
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

export default new ChipsetService();
