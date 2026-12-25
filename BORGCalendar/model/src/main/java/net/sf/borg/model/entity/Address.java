/*
 * This file is part of BORG.
 *
 * BORG is free software; you can redistribute it and/or modify it under the
 * terms of the GNU General Public License as published by the Free Software
 * Foundation; either version 2 of the License, or (at your option) any later
 * version.
 *
 * BORG is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR
 * A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with
 * BORG; if not, write to the Free Software Foundation, Inc., 59 Temple Place,
 * Suite 330, Boston, MA 02111-1307 USA
 *
 * Copyright 2003 by Mike Berger
 */
package net.sf.borg.model.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.Date;
import java.util.Objects;


/**
 * The Address Entity
 */
@XmlRootElement(name = "Address")
@XmlAccessorType(XmlAccessType.FIELD)
public class Address extends KeyedEntity<Address> {


	private static final long serialVersionUID = 1996612351860988688L;

	private String FirstName;
	private String LastName;
	private String Nickname;
	private String Email;
	private String ScreenName;
	private String WorkPhone;
	private String HomePhone;
	private String CellPhone;
	private String Fax;
	private String Pager;
	private String StreetAddress;
	private String City;
	private String State;
	private String Zip;
	private String Country;
	private String Company;
	private String WorkStreetAddress;
	private String WorkCity;
	private String WorkState;
	private String WorkZip;
	private String WorkCountry;
	private String WebPage;
	private String Notes;
	private java.util.Date Birthday;
	private String vcard;

	public Address() {
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.KeyedEntity#clone()
	 */
	@Override
	protected Address clone() {
		Address dst = new Address();
		dst.setKey(getKey());
		dst.setFirstName(getFirstName());
		dst.setLastName(getLastName());
		dst.setNickname(getNickname());
		dst.setEmail(getEmail());
		dst.setScreenName(getScreenName());
		dst.setWorkPhone(getWorkPhone());
		dst.setHomePhone(getHomePhone());
		dst.setCellPhone(getCellPhone());
		dst.setFax(getFax());
		dst.setPager(getPager());
		dst.setStreetAddress(getStreetAddress());
		dst.setCity(getCity());
		dst.setState(getState());
		dst.setZip(getZip());
		dst.setCountry(getCountry());
		dst.setCompany(getCompany());
		dst.setWorkStreetAddress(getWorkStreetAddress());
		dst.setWorkCity(getWorkCity());
		dst.setWorkState(getWorkState());
		dst.setWorkZip(getWorkZip());
		dst.setWorkCountry(getWorkCountry());
		dst.setWebPage(getWebPage());
		dst.setNotes(getNotes());
		dst.setBirthday(getBirthday());
		dst.setVcard(getVcard());
		return (dst);
	}

	public String getFirstName() {
		return this.FirstName;
	}

	public String getLastName() {
		return this.LastName;
	}

	public String getNickname() {
		return this.Nickname;
	}

	public String getEmail() {
		return this.Email;
	}

	public String getScreenName() {
		return this.ScreenName;
	}

	public String getWorkPhone() {
		return this.WorkPhone;
	}

	public String getHomePhone() {
		return this.HomePhone;
	}

	public String getCellPhone() {
		return this.CellPhone;
	}

	public String getFax() {
		return this.Fax;
	}

	public String getPager() {
		return this.Pager;
	}

	public String getStreetAddress() {
		return this.StreetAddress;
	}

	public String getCity() {
		return this.City;
	}

	public String getState() {
		return this.State;
	}

	public String getZip() {
		return this.Zip;
	}

	public String getCountry() {
		return this.Country;
	}

	public String getCompany() {
		return this.Company;
	}

	public String getWorkStreetAddress() {
		return this.WorkStreetAddress;
	}

	public String getWorkCity() {
		return this.WorkCity;
	}

	public String getWorkState() {
		return this.WorkState;
	}

	public String getWorkZip() {
		return this.WorkZip;
	}

	public String getWorkCountry() {
		return this.WorkCountry;
	}

	public String getWebPage() {
		return this.WebPage;
	}

	public String getNotes() {
		return this.Notes;
	}

	public Date getBirthday() {
		return this.Birthday;
	}

	public String getVcard() {
		return this.vcard;
	}

	public void setFirstName(String FirstName) {
		this.FirstName = FirstName;
	}

	public void setLastName(String LastName) {
		this.LastName = LastName;
	}

	public void setNickname(String Nickname) {
		this.Nickname = Nickname;
	}

	public void setEmail(String Email) {
		this.Email = Email;
	}

	public void setScreenName(String ScreenName) {
		this.ScreenName = ScreenName;
	}

	public void setWorkPhone(String WorkPhone) {
		this.WorkPhone = WorkPhone;
	}

	public void setHomePhone(String HomePhone) {
		this.HomePhone = HomePhone;
	}

	public void setCellPhone(String CellPhone) {
		this.CellPhone = CellPhone;
	}

	public void setFax(String Fax) {
		this.Fax = Fax;
	}

	public void setPager(String Pager) {
		this.Pager = Pager;
	}

	public void setStreetAddress(String StreetAddress) {
		this.StreetAddress = StreetAddress;
	}

	public void setCity(String City) {
		this.City = City;
	}

	public void setState(String State) {
		this.State = State;
	}

	public void setZip(String Zip) {
		this.Zip = Zip;
	}

	public void setCountry(String Country) {
		this.Country = Country;
	}

	public void setCompany(String Company) {
		this.Company = Company;
	}

	public void setWorkStreetAddress(String WorkStreetAddress) {
		this.WorkStreetAddress = WorkStreetAddress;
	}

	public void setWorkCity(String WorkCity) {
		this.WorkCity = WorkCity;
	}

	public void setWorkState(String WorkState) {
		this.WorkState = WorkState;
	}

	public void setWorkZip(String WorkZip) {
		this.WorkZip = WorkZip;
	}

	public void setWorkCountry(String WorkCountry) {
		this.WorkCountry = WorkCountry;
	}

	public void setWebPage(String WebPage) {
		this.WebPage = WebPage;
	}

	public void setNotes(String Notes) {
		this.Notes = Notes;
	}

	public void setBirthday(Date Birthday) {
		this.Birthday = Birthday;
	}

	public void setVcard(String vcard) {
		this.vcard = vcard;
	}

	public String toString() {
		return "Address(FirstName=" + this.getFirstName() + ", LastName=" + this.getLastName() + ", Nickname=" + this.getNickname() + ", Email=" + this.getEmail() + ", ScreenName=" + this.getScreenName() + ", WorkPhone=" + this.getWorkPhone() + ", HomePhone=" + this.getHomePhone() + ", CellPhone=" + this.getCellPhone() + ", Fax=" + this.getFax() + ", Pager=" + this.getPager() + ", StreetAddress=" + this.getStreetAddress() + ", City=" + this.getCity() + ", State=" + this.getState() + ", Zip=" + this.getZip() + ", Country=" + this.getCountry() + ", Company=" + this.getCompany() + ", WorkStreetAddress=" + this.getWorkStreetAddress() + ", WorkCity=" + this.getWorkCity() + ", WorkState=" + this.getWorkState() + ", WorkZip=" + this.getWorkZip() + ", WorkCountry=" + this.getWorkCountry() + ", WebPage=" + this.getWebPage() + ", Notes=" + this.getNotes() + ", Birthday=" + this.getBirthday() + ", vcard=" + this.getVcard() + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;

		Address address = (Address) o;
		return Objects.equals(FirstName, address.FirstName) && Objects.equals(LastName, address.LastName) && Objects.equals(Nickname, address.Nickname) && Objects.equals(Email, address.Email) && Objects.equals(ScreenName, address.ScreenName) && Objects.equals(WorkPhone, address.WorkPhone) && Objects.equals(HomePhone, address.HomePhone) && Objects.equals(CellPhone, address.CellPhone) && Objects.equals(Fax, address.Fax) && Objects.equals(Pager, address.Pager) && Objects.equals(StreetAddress, address.StreetAddress) && Objects.equals(City, address.City) && Objects.equals(State, address.State) && Objects.equals(Zip, address.Zip) && Objects.equals(Country, address.Country) && Objects.equals(Company, address.Company) && Objects.equals(WorkStreetAddress, address.WorkStreetAddress) && Objects.equals(WorkCity, address.WorkCity) && Objects.equals(WorkState, address.WorkState) && Objects.equals(WorkZip, address.WorkZip) && Objects.equals(WorkCountry, address.WorkCountry) && Objects.equals(WebPage, address.WebPage) && Objects.equals(Notes, address.Notes) && Objects.equals(Birthday, address.Birthday) && Objects.equals(vcard, address.vcard);
	}

	@Override
	public int hashCode() {
		int result = super.hashCode();
		result = 31 * result + Objects.hashCode(FirstName);
		result = 31 * result + Objects.hashCode(LastName);
		result = 31 * result + Objects.hashCode(Nickname);
		result = 31 * result + Objects.hashCode(Email);
		result = 31 * result + Objects.hashCode(ScreenName);
		result = 31 * result + Objects.hashCode(WorkPhone);
		result = 31 * result + Objects.hashCode(HomePhone);
		result = 31 * result + Objects.hashCode(CellPhone);
		result = 31 * result + Objects.hashCode(Fax);
		result = 31 * result + Objects.hashCode(Pager);
		result = 31 * result + Objects.hashCode(StreetAddress);
		result = 31 * result + Objects.hashCode(City);
		result = 31 * result + Objects.hashCode(State);
		result = 31 * result + Objects.hashCode(Zip);
		result = 31 * result + Objects.hashCode(Country);
		result = 31 * result + Objects.hashCode(Company);
		result = 31 * result + Objects.hashCode(WorkStreetAddress);
		result = 31 * result + Objects.hashCode(WorkCity);
		result = 31 * result + Objects.hashCode(WorkState);
		result = 31 * result + Objects.hashCode(WorkZip);
		result = 31 * result + Objects.hashCode(WorkCountry);
		result = 31 * result + Objects.hashCode(WebPage);
		result = 31 * result + Objects.hashCode(Notes);
		result = 31 * result + Objects.hashCode(Birthday);
		result = 31 * result + Objects.hashCode(vcard);
		return result;
	}

	protected boolean canEqual(final Object other) {
		return other instanceof Address;
	}

}
