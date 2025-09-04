import http from "../http-common"; 

class MemoryService {
  getAllMemorys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/memory/memorys`, searchDTO);
  }
 

  get(memoryId) {
    return this.getRequest(`/memory/${memoryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/memory?field=${matchData}`, null);
  }

  addMemory(data) {
    return http.post("/memory/addMemory", data);
  }

  update(data) {
  	return http.post("/memory/updateMemory", data);
  }
  
  uploadImage(data,memoryId) {
  	return http.postForm("/memory/uploadImage/"+memoryId, data);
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

export default new MemoryService();
