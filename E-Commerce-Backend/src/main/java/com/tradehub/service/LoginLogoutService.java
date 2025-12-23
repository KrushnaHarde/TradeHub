package com.tradehub.service;

import com.tradehub.models.CustomerDTO;
import com.tradehub.models.SellerDTO;
import com.tradehub.models.SessionDTO;
import com.tradehub.models.UserSession;


public interface LoginLogoutService {
	
	public UserSession loginCustomer(CustomerDTO customer);
	
	public SessionDTO logoutCustomer(SessionDTO session);
	
	public void checkTokenStatus(String token);
	
	public void deleteExpiredTokens();
	
	
	public UserSession loginSeller(SellerDTO seller);
	
	public SessionDTO logoutSeller(SessionDTO session);
	
	
}

