package com.relatis.admin.domain.commonutils;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.relatis.admin.domain.customExceptions.FailedToValidateUserLogin;
/**
 * This class contains RELATISBase common Utilities.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

public class RelatisUtility {
    public static String jsonConvertor(Object obj) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new FailedToValidateUserLogin(e.getMessage());

        }
    }
    public static String splitString(String data, int maxLength) {

        if (data.length() > maxLength) {

            return data.substring(0, maxLength);
        } else {

            return data;
        }
    }
    
    public static ZonedDateTime getZonedDateTime(Date utilDate) {
		return ZonedDateTime.ofInstant(utilDate.toInstant(), ZoneId.of("UTC"));
	}
}