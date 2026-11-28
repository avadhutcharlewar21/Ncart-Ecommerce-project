package com.NcartBean;

import java.io.Serializable;

public class AdminBean implements Serializable
{
     private String aUname;
     private String aPword;
     private String aFname;
     private String aLname;
     private String aAddr;
     private String aMid;
     private String aPhno;
     
     
     public AdminBean() {
    	 
     }
     
	 public String getaUname() {
		 return aUname;
	 }
	 public void setaUname(String aUname) {
		 this.aUname = aUname;
	 }
	 public String getaPword() {
		 return aPword;
	 }
	 public void setaPword(String aPword) {
		 this.aPword = aPword;
	 }
	 public String getaFname() {
		 return aFname;
	 }
	 public void setaFname(String aFname) {
		 this.aFname = aFname;
	 }
	 public String getaLname() {
		 return aLname;
	 }
	 public void setaLname(String aLname) {
		 this.aLname = aLname;
	 }
	 public String getaAddr() {
		 return aAddr;
	 }
	 public void setaAddr(String aAddr) {
		 this.aAddr = aAddr;
	 }

	 public String getaMid() {
		 return aMid;
	 }

	 public void setaMid(String aMid) {
		 this.aMid = aMid;
	 }

	 public String getaPhno() {
		 return aPhno;
	 }

	 public void setaPhno(String aPhno) {
		 this.aPhno = aPhno;
	 }
     
     
}
