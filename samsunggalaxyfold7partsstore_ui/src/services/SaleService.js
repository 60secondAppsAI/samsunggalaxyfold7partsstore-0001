import http from "../http-common"; 

class SaleService {
  getAllSales(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/sale/sales`, searchDTO);
  }
 

  get(saleId) {
    return this.getRequest(`/sale/${saleId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/sale?field=${matchData}`, null);
  }

  addSale(data) {
    return http.post("/sale/addSale", data);
  }

  update(data) {
  	return http.post("/sale/updateSale", data);
  }
  
  uploadImage(data,saleId) {
  	return http.postForm("/sale/uploadImage/"+saleId, data);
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

export default new SaleService();
