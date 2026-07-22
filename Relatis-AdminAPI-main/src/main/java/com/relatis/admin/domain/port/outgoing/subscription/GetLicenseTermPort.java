package com.relatis.admin.domain.port.outgoing.subscription;

import java.util.List;

import com.relatis.admin.domain.model.LicenseTerm;


public interface GetLicenseTermPort {

	List<LicenseTerm> getLicenseTerm();
	
}
