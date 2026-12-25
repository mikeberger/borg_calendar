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
 * The Tasklog Entity
 */
@XmlRootElement(name = "Tasklog")
@XmlAccessorType(XmlAccessType.FIELD)
public class Tasklog extends KeyedEntity<Tasklog> {


	private static final long serialVersionUID = -7296390517941361874L;

	private java.util.Date logTime;
	private String Description;
	private Integer Task;

	public Tasklog() {
	}


	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;

		Tasklog tasklog = (Tasklog) o;
		return Objects.equals(getLogTime(), tasklog.getLogTime()) && Objects.equals(getDescription(), tasklog.getDescription()) && Objects.equals(getTask(), tasklog.getTask());
	}

	@Override
	public int hashCode() {
		int result = super.hashCode();
		result = 31 * result + Objects.hashCode(getLogTime());
		result = 31 * result + Objects.hashCode(getDescription());
		result = 31 * result + Objects.hashCode(getTask());
		return result;
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.KeyedEntity#clone()
	 */
	@Override
	protected Tasklog clone() {
		Tasklog dst = new Tasklog();
		dst.setKey(getKey());
		dst.setLogTime(getLogTime());
		dst.setDescription(getDescription());
		dst.setTask(getTask());
		return (dst);
	}

	public Date getLogTime() {
		return this.logTime;
	}

	public String getDescription() {
		return this.Description;
	}

	public Integer getTask() {
		return this.Task;
	}

	public void setLogTime(Date logTime) {
		this.logTime = logTime;
	}

	public void setDescription(String Description) {
		this.Description = Description;
	}

	public void setTask(Integer Task) {
		this.Task = Task;
	}

	public String toString() {
		return "Tasklog(logTime=" + this.getLogTime() + ", Description=" + this.getDescription() + ", Task=" + this.getTask() + ")";
	}

	protected boolean canEqual(final Object other) {
		return other instanceof Tasklog;
	}

}
