package com.relatis.admin.domain.model;

public class UserStatusDTO {

	 private Long activeUserCount;
     private Long loggedInThisMonth;
     private Long inActiveThisMonth;

	    public UserStatusDTO(Long activeUserCount,
	                       Long loggedInThisMonth,
	                       Long inActiveThisMonth) {
	        this.activeUserCount = activeUserCount;
	        this.loggedInThisMonth = loggedInThisMonth;
	        this.inActiveThisMonth = inActiveThisMonth;
	    }

		public Long getActiveUserCount() {
			return activeUserCount;
		}

		public void setActiveUserCount(Long activeUserCount) {
			this.activeUserCount = activeUserCount;
		}

		public Long getLoggedInThisMonth() {
			return loggedInThisMonth;
		}

		public void setLoggedInThisMonth(Long loggedInThisMonth) {
			this.loggedInThisMonth = loggedInThisMonth;
		}

		public Long getInActiveThisMonth() {
			return inActiveThisMonth;
		}

		public void setInActiveThisMonth(Long inActiveThisMonth) {
			this.inActiveThisMonth = inActiveThisMonth;
		}
}
