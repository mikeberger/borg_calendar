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
import net.sf.borg.common.PrefName;
import net.sf.borg.common.Prefs;
import net.sf.borg.model.Theme;

import java.util.Date;
import java.util.Objects;


/**
 * The Task Entity
 */
@XmlRootElement(name = "Task")
@XmlAccessorType(XmlAccessType.FIELD)
public class Task extends KeyedEntity<Task> implements CalendarEntity, SyncableEntity {


	private static final long serialVersionUID = -8980203293028263282L;

	private Date StartDate;
	private Date CompletionDate;
	private Date DueDate;
	private String PersonAssigned;
	private Integer Priority;
	private String State;
	private String Type;
	private String Description;
	private String Resolution;

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;

		Task task = (Task) o;
		return Objects.equals(getStartDate(), task.getStartDate()) && Objects.equals(getCompletionDate(), task.getCompletionDate()) && Objects.equals(getDueDate(), task.getDueDate()) && Objects.equals(getPersonAssigned(), task.getPersonAssigned()) && Objects.equals(getPriority(), task.getPriority()) && Objects.equals(getState(), task.getState()) && Objects.equals(getType(), task.getType()) && Objects.equals(getDescription(), task.getDescription()) && Objects.equals(getResolution(), task.getResolution()) && Objects.equals(getCategory(), task.getCategory()) && Objects.equals(getProject(), task.getProject()) && Objects.equals(getSummary(), task.getSummary()) && Objects.equals(getCreateTime(), task.getCreateTime()) && Objects.equals(getLastMod(), task.getLastMod()) && Objects.equals(getUid(), task.getUid()) && Objects.equals(getUrl(), task.getUrl());
	}

	@Override
	public int hashCode() {
		int result = super.hashCode();
		result = 31 * result + Objects.hashCode(getStartDate());
		result = 31 * result + Objects.hashCode(getCompletionDate());
		result = 31 * result + Objects.hashCode(getDueDate());
		result = 31 * result + Objects.hashCode(getPersonAssigned());
		result = 31 * result + Objects.hashCode(getPriority());
		result = 31 * result + Objects.hashCode(getState());
		result = 31 * result + Objects.hashCode(getType());
		result = 31 * result + Objects.hashCode(getDescription());
		result = 31 * result + Objects.hashCode(getResolution());
		result = 31 * result + Objects.hashCode(getCategory());
		result = 31 * result + Objects.hashCode(getProject());
		result = 31 * result + Objects.hashCode(getSummary());
		result = 31 * result + Objects.hashCode(getCreateTime());
		result = 31 * result + Objects.hashCode(getLastMod());
		result = 31 * result + Objects.hashCode(getUid());
		result = 31 * result + Objects.hashCode(getUrl());
		return result;
	}

	private String Category;
	private Integer Project;
	private String summary;
	private Date createTime;
	private Date lastMod;
	private String uid;
	private String url;

	public Task() {
	}


	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getColor()
	 */
	@Override
	public String getColor() {
		return Theme.TASKCOLOR;
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getDuration()
	 */
	@Override
	public Integer getDuration() {
		return Integer.valueOf(0);
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getDate()
	 */
	@Override
	public Date getDate() {
		return getDueDate();
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getTodo()
	 */
	@Override
	public boolean isTodo() {
		return true;
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getNextTodo()
	 */
	@Override
	public Date getNextTodo() {
		return null;
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.CalendarEntity#getText()
	 */
	@Override
	public String getText() {
		// return the text as it should appear on the calendar
		String showabb = Prefs.getPref(PrefName.TASK_SHOW_ABBREV);
		String abb = "";
		if (showabb.equals("true"))
			abb = "BT" + getKey() + " ";
		return abb + getSummary();
	}

	// for backwards compatibility
	public String getSummary() {
		if (summary != null && !summary.isEmpty())
			return summary;

		if (Description != null && !Description.isEmpty()) {
			String de = Description;
			if (de.indexOf('\n') != -1)
				de = de.substring(0, de.indexOf('\n'));
			return de;
		}

		return "";
	}

	/* (non-Javadoc)
	 * @see net.sf.borg.model.entity.KeyedEntity#clone()
	 */
	@Override
	protected Task clone() {
		Task dst = new Task();
		dst.setKey(getKey());
		dst.setStartDate(getStartDate());
		dst.setCompletionDate(getCompletionDate());
		dst.setDueDate(getDueDate());
		dst.setPersonAssigned(getPersonAssigned());
		dst.setPriority(getPriority());
		dst.setState(getState());
		dst.setType(getType());
		dst.setDescription(getDescription());
		dst.setResolution(getResolution());
		dst.setCategory(getCategory());
		dst.setProject(getProject());
		dst.setSummary(getSummary());
		dst.setCreateTime(getCreateTime());
		dst.setLastMod(getLastMod());
		dst.setUid(getUid());
		dst.setUrl(getUrl());
		return (dst);
	}

	@Override
	public boolean isPrivate() {
		return false;
	}

	@Override
	public ObjectType getObjectType() {
		return ObjectType.TASK;
	}

	@Override
	public String getTitle() {
		return getSummary();
	}

	@Override
	public String getBody() {
		return getDescription();
	}

	public Date getStartDate() {
		return this.StartDate;
	}

	public Date getCompletionDate() {
		return this.CompletionDate;
	}

	public Date getDueDate() {
		return this.DueDate;
	}

	public String getPersonAssigned() {
		return this.PersonAssigned;
	}

	public Integer getPriority() {
		return this.Priority;
	}

	public String getState() {
		return this.State;
	}

	public String getType() {
		return this.Type;
	}

	public String getDescription() {
		return this.Description;
	}

	public String getResolution() {
		return this.Resolution;
	}

	public String getCategory() {
		return this.Category;
	}

	public Integer getProject() {
		return this.Project;
	}

	public Date getCreateTime() {
		return this.createTime;
	}

	public Date getLastMod() {
		return this.lastMod;
	}

	public String getUid() {
		return this.uid;
	}

	public String getUrl() {
		return this.url;
	}

	public void setStartDate(Date StartDate) {
		this.StartDate = StartDate;
	}

	public void setCompletionDate(Date CompletionDate) {
		this.CompletionDate = CompletionDate;
	}

	public void setDueDate(Date DueDate) {
		this.DueDate = DueDate;
	}

	public void setPersonAssigned(String PersonAssigned) {
		this.PersonAssigned = PersonAssigned;
	}

	public void setPriority(Integer Priority) {
		this.Priority = Priority;
	}

	public void setState(String State) {
		this.State = State;
	}

	public void setType(String Type) {
		this.Type = Type;
	}

	public void setDescription(String Description) {
		this.Description = Description;
	}

	public void setResolution(String Resolution) {
		this.Resolution = Resolution;
	}

	public void setCategory(String Category) {
		this.Category = Category;
	}

	public void setProject(Integer Project) {
		this.Project = Project;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public void setLastMod(Date lastMod) {
		this.lastMod = lastMod;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String toString() {
		return "Task(StartDate=" + this.getStartDate() + ", CompletionDate=" + this.getCompletionDate() + ", DueDate=" + this.getDueDate() + ", PersonAssigned=" + this.getPersonAssigned() + ", Priority=" + this.getPriority() + ", State=" + this.getState() + ", Type=" + this.getType() + ", Description=" + this.getDescription() + ", Resolution=" + this.getResolution() + ", Category=" + this.getCategory() + ", Project=" + this.getProject() + ", summary=" + this.getSummary() + ", createTime=" + this.getCreateTime() + ", lastMod=" + this.getLastMod() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ")";
	}

	protected boolean canEqual(final Object other) {
		return other instanceof Task;
	}

}
