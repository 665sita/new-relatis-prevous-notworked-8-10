package com.relatis.admin.infrastructure.util;

import java.security.Key;
import java.util.Date;
import java.util.ResourceBundle;

import javax.crypto.spec.SecretKeySpec;

import com.relatis.admin.infrastructure.database.entity.AppUserEntity;

import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.xml.bind.DatatypeConverter;


public class TokenUtil {
	public static final String secretKey = "oyMyiMn8vxoAcHAe4hhRIrFoow2bZ7GGIAa3AFt0RtvTwkrDjN9Rl94ubWK0ccWpNtidZWzEuy7zTzJhaSIucf6PcNMnPfxNiiGFfrvyt9Nq9L268uaEKChBunSSbdzd5y9nyJ7f24fAwnl30zrhjBOj5P2ATAlQkErtIoDvb3QNBfnrjvlUUYe8n9U4yMGo4TvIEaDo5ZB2ljF0Od813Was3XWjnp6cynRHo20xRCP4idKvceIRCvj5jHlrlhwVX75sRa77dvpq6Ty0jVBBZXY7eCGBsINZIFeBjw0S1G9UfEOi65iK2aosjfYiJqj6ngHh0A79BI86VspSPS0ds"
			+ "4Bmn7cpz1JG101ehDOtUfS9DYroJRMXgZAFFY8qatNueElEzyoCikahIdz1vMXwEx2WkIdAFjoRAeFQVpvP7UwmUpczSE2gg6BBahaUEw4PxGatWdJu1wiDTv8mvpGKXgzVyS2Jgg81w9qONbP2hTp7Nbl1YsWpbcGuzNX1j4xDd0RA8B4efyXyGJrDsCb0xdOsw3yatVUDjSX0eom4o4oPPqNKnJug59O9YG3tUOJNPJZvr7c8uCLXcb7yl5uWp6Twz15Xv7MSjSrUrje0I0Zkhr5wfTZt9RMAFRfTIKt1t1c1A4iHN8iegjQTEs2MpD4KUlii8e7hMmv39RTzCy5DXZR7yDp9KqZNG8O8J8qgdxbs12Hl"
			+ "sPlDv8hBDAVDCjxvqKjBVQTtCLMA9S3pHtgI9z36lKgHyvZOtRuINpbhyKLuWp4DtRU8DnDFiC33AXvALZZ14z3NwtYnOaddo0A9FiQpnmJoGrQM0RFnoCDduf5xzN6G1ddnQThT1RGMsFR8Kal86bnBi7A4ekD98uwQvN2ERoltmibmPN2flejA7xGL4c49fGcNLkg8lEcdffVWm744jLdS35Z9xmxakqOLUQBO6GWwXweIihr3CfRwTGN8hOSjkwF7nwR5HgtusIzuFCE4ZUc0g0iV8cz7s2H6v1Ec1PAadmjeKVCHUOdZLwKaWhAdo6j5yF9XBy50OU3cSjLIbp8O6lxlehQpYB0shnFWYeAEs6odFyn"
			+ "1zDi7PqhA5Z3TR9sX4a5S6TPLhzrLdZpONkFQm2ArcPnQIZsaVlrJ2PB2qPUk03mG8zqSnuJzuESvvzfPoMGAznjj2YEaKNABorEjn0VJQdcF4B3YWi3W8ABlT9NDHzGYWTUjJEsoTBHF5Hla5pSr4OZuAid7JyNAVroYMconXN87qvNiAGSJ0JljrBOEDWZQDyrF9yTXKx1rGEG3ZevB6QHaOktVTjXCPSqaRsMatYvNGaKSSsEO44WldwEdF8o2gJ8YtuGw2n8et1eWY4zA3zkxvH8LzdfqS0dVvDxkM3aBjtJjvzl1gsXNmg7GVYuYyPodnTXn0fpaWRIdpFFYcmJraKbPTkbAHZiLO8P9kPIvlQ1kRyK85guP1Qc6zPQVhaakFxudnDmfFMKAoHrG3hCnTw7z6MONYsHsvy6kpxlcBkMSMMrrPzpH2bTMqyhRHhcDvjFOeQw0n88X6vW6pwN1LJ1IjcQ1sTktoobkRt2ZKkLbW9bYjaOso1J3yGMFfDOtki5VKQ4jwsEnW0LC6vNAcVjCmnTGkzWCn5EWnJ9RWea7nOShd1miN8jI5wpBdl9zW0AdigjjHBHiou2nVfqMs2vNg6fhK8cbbDG07l79ZiATKRsqJWO8GRarCvtX28H06G4rAW6JJjJSvK6yaNrjRwWkWC6f8bvHjN9zuVtvLGmUQDpdjlhx9BBGLdoXoWq6elbdstlKWCLUB7ju5cE4yQOaODO2xd05qzbIvHtYOZmMNMo09A1KJBJWtY5za4j1ZgrpUH7iRO53m4Ue8ssSViqm8RltINA9RrNGjo2Kd8eG";

	private static final String secretKey2 = "asgfJHBGSDUVSVF$%%#$#^&^76543758756UJHGFCGHCvgdK%$#%$^/n ^$^$^SJHSDYVBSBDH69876876dfbkjbKGTYDOKPSJHGFYTFSDLLKSIHKNLkkm;mi/JHVSVJVvfzv chvxzchmnzxcb^$^SJHV07686dflk;lkiosdkjfbjv hjbjahskdj  sdfh OYYHJVJ adfhvhjvm  123126%$#^&^&%*^84e6544sdhjmvGVASDyvjabsdhjoinkjsb &$&hjhvasd %$#cs   asdjv jhgjhOJOIGUFGxbmnb8734jhbjVJVj  jhvgshudvn  sdhb";

	public String createJWT(String id, AppUserEntity appUser) {		  
	    SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;

	    long nowMillis = System.currentTimeMillis();
	    Date now = new Date(nowMillis);

	    byte[] apiKeySecretBytes = DatatypeConverter.parseBase64Binary(secretKey);
	    Key signingKey = new SecretKeySpec(apiKeySecretBytes, signatureAlgorithm.getJcaName());

	    
	    
	    JwtBuilder builder = Jwts.builder().setId(id)
                .claim("userName", appUser.getLoginName())
                .claim("userPCode", appUser.getPasscode())
                //.claim("orgId", appUser.getAssociatedOrgs().get(0))
	            .setIssuedAt(now)
	            .signWith(signatureAlgorithm, signingKey);
	  
	    return builder.compact();
	}
	public Date getCurrentDateTime() {
		Date utilDate = null;
		try {
			utilDate = new java.util.Date();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return utilDate;
	}
	public Date getExpiredDateTime() {
		ResourceBundle rb = ResourceBundle.getBundle("config");
		Integer expiryTime = Integer.valueOf(rb.getString("tokenExpiryTimeMins"));
		Date utilDate = null;
		try {
			utilDate = new java.util.Date();
			//utilDate.setHours(utilDate.getHours()+expiryTimeHrs);
			utilDate.setMinutes(utilDate.getMinutes()+expiryTime);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return utilDate;
	}
	public String getSecondSecVal() {
		return secretKey2;
	}
}
