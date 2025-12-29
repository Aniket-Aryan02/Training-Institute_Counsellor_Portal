package in.ashokit.dto;

import lombok.Data;


@Data
public class ViewEnquiriesWithFilte {

	private String courseName;
	private String classMode;
	private Long enqStatus;
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getClassMode() {
		return classMode;
	}
	public void setClassMode(String classMode) {
		this.classMode = classMode;
	}
	public Long getEnqStatus() {
		return enqStatus;
	}
	public void setEnqStatus(Long enqStatus) {
		this.enqStatus = enqStatus;
	}
	
	
}
