package com.relatis.admin.infrastructure.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.xml.bind.DatatypeConverter;

public class EncryptionUtil {

	private static final Logger LOGGER = LoggerFactory.getLogger(EncryptionUtil.class);
	private static SecretKeySpec objSecretKeySpecEncryptData;
	private static byte[] byteArrayForSecretKey;
	private static final String secretKey = "oyMyiMn8vxoAcHAe4hhRIrFoow2bZ7GGIAa3AFt0RtvTwkrDjN9Rl94ubWK0ccWpNtidZWzEuy7zTzJhaSIucf6PcNMnPfxNiiGFfrvyt9Nq9L268uaEKChBunSSbdzd5y9nyJ7f24fAwnl30zrhjBOj5P2ATAlQkErtIoDvb3QNBfnrjvlUUYe8n9U4yMGo4TvIEaDo5ZB2ljF0Od813Was3XWjnp6cynRHo20xRCP4idKvceIRCvj5jHlrlhwVX75sRa77dvpq6Ty0jVBBZXY7eCGBsINZIFeBjw0S1G9UfEOi65iK2aosjfYiJqj6ngHh0A79BI86VspSPS0ds4Bmn7cpz1JG101ehDOtUfS9DYroJRMXgZAFFY8qatNueElEzyoCikahIdz1vMXwEx"
			+ "2WkIdAFjoRAeFQVpvP7UwmUpczSE2gg6BBahaUEw4PxGatWdJu1wiDTv8mvpGKXgzVyS2Jgg81w9qONbP2hTp7Nbl1YsWpbcGuzNX1j4xDd0RA8B4efyXyGJrDsCb0xdOsw3yatVUDjSX0eom4o4oPPqNKnJug59O9YG3tUOJNPJZvr7c8uCLXcb7yl5uWp6Twz15Xv7MSjSrUrje0I0Zkhr5wfTZt9RMAFRfTIKt1t1c1A4iHN8iegjQTEs2MpD4KUlii8e7hMmv39RTzCy5DXZR7yDp9KqZNG8O8J8qgdxbs12HlsPlDv8hBDAVDCjxvqKjBVQTtCLMA9S3pHtgI9z36lKgHyvZOtRuINpbhyKLuWp4DtRU8DnDFiC33AXvALZZ14z3NwtYnOaddo0A9FiQpnmJoGrQM0RFnoCDduf5xzN6G1dd"
			+ "nQThT1RGMsFR8Kal86bnBi7A4ekD98uwQvN2ERoltmibmPN2flejA7xGL4c49fGcNLkg8lEcdffVWm744jLdS35Z9xmxakqOLUQBO6GWwXweIihr3CfRwTGN8hOSjkwF7nwR5HgtusIzuFCE4ZUc0g0iV8cz7s2H6v1Ec1PAadmjeKVCHUOdZLwKaWhAdo6j5yF9XBy50OU3cSjLIbp8O6lxlehQpYB0shnFWYeAEs6odFyn1zDi7PqhA5Z3TR9sX4a5S6TPLhzrLdZpONkFQm2ArcPnQIZsaVlrJ2PB2qPUk03mG8zqSnuJzuESvvzfPoMGAznjj2YEaKNABorEjn0VJQdcF4B3YWi3W8ABlT9NDHzGYWTUjJEsoTBHF5Hla5pSr4OZuAid7JyNAVroYMconXN87qvNiAGSJ0JljrBOEDWZQDyrF9"
			+ "yTXKx1rGEG3ZevB6QHaOktVTjXCPSqaRsMatYvNGaKSSsEO44WldwEdF8o2gJ8YtuGw2n8et1eWY4zA3zkxvH8LzdfqS0dVvDxkM3aBjtJjvzl1gsXNmg7GVYuYyPodnTXn0fpaWRIdpFFYcmJraKbPTkbAHZiLO8P9kPIvlQ1kRyK85guP1Qc6zPQVhaakFxudnDmfFMKAoHrG3hCnTw7z6MONYsHsvy6kpxlcBkMSMMrrPzpH2bTMqyhRHhcDvjFOeQw0n88X6vW6pwN1LJ1IjcQ1sTktoobkRt2ZKkLbW9bYjaOso1J3yGMFfDOtki5VKQ4jwsEnW0LC6vNAcVjCmnTGkzWCn5EWnJ9RWea7nOShd1miN8jI5wpBdl9zW0AdigjjHBHiou2nVfqMs2vNg6fhK8cbbDG07l79ZiATKRsqJWO8GRarCvtX28H06G4rAW6JJjJSvK6yaNrjRwWkWC6f8bvHjN9zuVtvLGmUQDpdjlhx9BBGLdoXoWq6elbdstlKWCLUB7ju5cE4yQOaODO2xd05qzbIvHtYOZmMNMo09A1KJBJWtY5za4j1ZgrpUH7iRO53m4Ue8ssSViqm8RltINA9RrNGjo2Kd8eG";

	public static void setKey(String myKey) {
		MessageDigest objMessageDigest = null;
		try {
			byteArrayForSecretKey = myKey.getBytes("UTF-8");
			objMessageDigest = MessageDigest.getInstance("SHA-1");
			byteArrayForSecretKey = objMessageDigest.digest(byteArrayForSecretKey);
			byteArrayForSecretKey = Arrays.copyOf(byteArrayForSecretKey, 16);
			objSecretKeySpecEncryptData = new SecretKeySpec(byteArrayForSecretKey, "AES");
		//System.out.println("key "+objSecretKeySpecEncryptData);
		} catch (NoSuchAlgorithmException nSA) {
			nSA.printStackTrace();
		} catch (UnsupportedEncodingException uSE) {
			uSE.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String encrypt(String strToEncrypt) {
		try {
			setKey(secretKey);
			Cipher objCipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			objCipher.init(Cipher.ENCRYPT_MODE, objSecretKeySpecEncryptData);
			return Base64.getEncoder().encodeToString(objCipher.doFinal(strToEncrypt.getBytes("UTF-8")));
		} catch (Exception e) {
			LOGGER.error("Error Occured While Encrypt Data : " + e.toString());
			e.printStackTrace();
		}
		return null;
	}

	public static String decrypt(String strToDecrypt) {
		try {
			setKey(secretKey);
			Cipher objCipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
			objCipher.init(Cipher.DECRYPT_MODE, objSecretKeySpecEncryptData);
			return new String(objCipher.doFinal(Base64.getDecoder().decode(strToDecrypt)));
		} catch (Exception e) {
			LOGGER.error("Error Occured While Decrypt Data : " + e.toString());
			e.printStackTrace();
		}
		return null;
	}

	public static String encryptwithKey(String strToEncrypt, String key) {
		try {
			setKey(key);
			Cipher objCipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			objCipher.init(Cipher.ENCRYPT_MODE, objSecretKeySpecEncryptData);
			byte[] objInputInBytes = strToEncrypt.getBytes("UTF-8");
			return DatatypeConverter.printBase64Binary(objCipher.doFinal(objInputInBytes));
		} catch (Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}
		return null;
	}

	public static String decryptwithKey(String strToDecrypt, String key) {
		try {
			setKey(key);
			Cipher objCipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
			objCipher.init(Cipher.DECRYPT_MODE, objSecretKeySpecEncryptData);
			return new String(objCipher.doFinal(Base64.getDecoder().decode(strToDecrypt)));
		} catch (Exception e) {
			LOGGER.error("Error Occured While Decrypt Data : " + e.toString());
			e.printStackTrace();
		}
		return null;
	}
	
	public static String base64Encode(String input) {
	
		return Base64.getEncoder().encodeToString(input.getBytes());
	}
	
	public static String base64Decode(String input) {
		return Base64.getDecoder().decode(input.getBytes()).toString();
	}

	public static void main(String args[]) {
		//System.out.println(decrypt("2p1+RkelJu8pDgdWpvyyAQ=="));
		System.out.println(encrypt("risLoginDec"));
	}
}
