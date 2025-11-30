package com.javaweb.Beans.ErrorResponseDTO;

import java.util.List;
import java.util.ArrayList;

public class ErrorResponseDTO{
	private String Error;
	private List<String> details = new ArrayList<String>();
	public String getError() {
		return Error;
	}
	public void setError(String error) {
		Error = error;
	}
	public List<String> getDetails() {
		return details;
	}
	public void setDetails(List<String> details) {
		this.details = details;
	}
}