package com.teks.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String doctorId;
    private String doctorName;

    private String patientName;
    private String patientEmail;
    private String patientPhone;

    private String date;
    private String time;
    private String reason;

    private String status = "pending";

	public Appointment() {
		super();
	}

	public Appointment( String doctorId, String doctorName, String patientName, String patientEmail,
			String patientPhone, String date, String time, String reason, String status) {
		
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.patientName = patientName;
		this.patientEmail = patientEmail;
		this.patientPhone = patientPhone;
		this.date = date;
		this.time = time;
		this.reason = reason;
		this.status = status;
	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		this.Id = id;
	}

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(String patientPhone) {
		this.patientPhone = patientPhone;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Appointment [Id=" + Id + ", doctorId=" + doctorId + ", doctorName=" + doctorName
				+ ", patientName=" + patientName + ", patientEmail=" + patientEmail + ", patientPhone=" + patientPhone
				+ ", date=" + date + ", time=" + time + ", reason=" + reason + ", status=" + status + "]";
	}

    
}
