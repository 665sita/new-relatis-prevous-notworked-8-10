package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.LicenseTerm;
import com.relatis.admin.domain.port.incoming.subscription.GetLicenseTerm;
import com.relatis.admin.domain.port.outgoing.subscription.GetLicenseTermPort;

@Service
public class GetLicenseTermService implements GetLicenseTerm{

	private GetLicenseTermPort getLicenseTermPort;
	
	public GetLicenseTermService(GetLicenseTermPort getLicenseTermPort) {
      this.getLicenseTermPort = getLicenseTermPort;
  }
		
	@Override
	public List<LicenseTerm> execute() {
		
		return getLicenseTermPort.getLicenseTerm();
	}
	
}
