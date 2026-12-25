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
import net.sf.borg.common.Errmsg;
import net.sf.borg.common.PrefName;
import net.sf.borg.common.Prefs;
import net.sf.borg.model.TaskModel;

import java.util.Date;
import java.util.Objects;

/**
 * Subtask entity
 */
@XmlRootElement(name = "Subtask")
@XmlAccessorType(XmlAccessType.FIELD)
public class Subtask extends KeyedEntity<Subtask> implements CalendarEntity, SyncableEntity {

	private static final long serialVersionUID = -5794908342032518360L;

	private Date StartDate;
	private Date CloseDate;
	private Date DueDate;
	private String Description;
	private Integer Task;
	private Date createTime;
	private Date lastMod;
	private String uid;
	private String url;

	// cached task description
	private String taskDesc = null;

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;

		Subtask subtask = (Subtask) o;
		return Objects.equals(getStartDate(), subtask.getStartDate()) && Objects.equals(getCloseDate(), subtask.getCloseDate()) && Objects.equals(getDueDate(), subtask.getDueDate()) && Objects.equals(getDescription(), subtask.getDescription()) && Objects.equals(getTask(), subtask.getTask()) && Objects.equals(getCreateTime(), subtask.getCreateTime()) && Objects.equals(getLastMod(), subtask.getLastMod()) && Objects.equals(getUid(), subtask.getUid()) && Objects.equals(getUrl(), subtask.getUrl()) && Objects.equals(getTaskDesc(), subtask.getTaskDesc());
	}

	@Override
	public int hashCode() {
		int result = super.hashCode();
		result = 31 * result + Objects.hashCode(getStartDate());
		result = 31 * result + Objects.hashCode(getCloseDate());
		result = 31 * result + Objects.hashCode(getDueDate());
		result = 31 * result + Objects.hashCode(getDescription());
		result = 31 * result + Objects.hashCode(getTask());
		result = 31 * result + Objects.hashCode(getCreateTime());
		result = 31 * result + Objects.hashCode(getLastMod());
		result = 31 * result + Objects.hashCode(getUid());
		result = 31 * result + Objects.hashCode(getUrl());
		result = 31 * result + Objects.hashCode(getTaskDesc());
		return result;
	}

	public Subtask() {
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.KeyedEntity#clone()
	 */
	@Override
	protected Subtask clone() {
		Subtask dst = new Subtask();
		dst.setKey(getKey());
		dst.setStartDate(getStartDate());
		dst.setCloseDate(getCloseDate());
		dst.setDueDate(getDueDate());
		dst.setDescription(getDescription());
		dst.setTask(getTask());
		dst.setCreateTime(getCreateTime());
		dst.setLastMod(getLastMod());
		dst.setUid(getUid());
		dst.setUrl(getUrl());
		return (dst);
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getColor()
	 */
	@Override
	public String getColor() {
		return "taskColor";
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getDate()
	 */
	@Override
	public Date getDate() {
		return getDueDate();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getDuration()
	 */
	@Override
	public Integer getDuration() {
		return Integer.valueOf(0);
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getNextTodo()
	 */
	@Override
	public Date getNextTodo() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getText()
	 */
	@Override
	public String getText() {
		// return the text as it should appear on the calendar
		String showabb = Prefs.getPref(PrefName.TASK_SHOW_ABBREV);
		String abb = "";
		if (showabb.equals("true"))
			abb = "BT" + getTask() + "/ST" + getKey() + " ";
		else {
			if (taskDesc == null) {
				Task t;
				try {
					t = TaskModel.getReference().getTask(Task);
					if (t != null) {
						taskDesc = t.getSummary();
					}
				} catch (Exception e) {
					Errmsg.getErrorHandler().errmsg(e);
				}

			}
			abb = "[" + taskDesc + "] ";
		}
		String de = abb + getDescription();
		String tx = de.replace('\n', ' ');
		return tx;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see net.sf.borg.model.entity.CalendarEntity#getTodo()
	 */
	@Override
	public boolean isTodo() {
		return true;
	}

	@Override
	public Integer getPriority() {
		return null;
	}

	@Override
	public boolean isPrivate() {
		return false;
	}

	@Override
	public ObjectType getObjectType() {
		return ObjectType.SUBTASK;
	}

	@Override
	public String getTitle() {
		return getText();
	}

	@Override
	public String getBody() {
		return getDescription();
	}

	public Date getStartDate() {
		return this.StartDate;
	}

	public Date getCloseDate() {
		return this.CloseDate;
	}

	public Date getDueDate() {
		return this.DueDate;
	}

	public String getDescription() {
		return this.Description;
	}

	public Integer getTask() {
		return this.Task;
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

	public String getTaskDesc() {
		return this.taskDesc;
	}

	public void setStartDate(Date StartDate) {
		this.StartDate = StartDate;
	}

	public void setCloseDate(Date CloseDate) {
		this.CloseDate = CloseDate;
	}

	public void setDueDate(Date DueDate) {
		this.DueDate = DueDate;
	}

	public void setDescription(String Description) {
		this.Description = Description;
	}

	public void setTask(Integer Task) {
		this.Task = Task;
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

	public void setTaskDesc(String taskDesc) {
		this.taskDesc = taskDesc;
	}

	public String toString() {
		return "Subtask(StartDate=" + this.getStartDate() + ", CloseDate=" + this.getCloseDate() + ", DueDate=" + this.getDueDate() + ", Description=" + this.getDescription() + ", Task=" + this.getTask() + ", createTime=" + this.getCreateTime() + ", lastMod=" + this.getLastMod() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ", taskDesc=" + this.getTaskDesc() + ")";
	}

	protected boolean canEqual(final Object other) {
		return other instanceof Subtask;
	}

}
