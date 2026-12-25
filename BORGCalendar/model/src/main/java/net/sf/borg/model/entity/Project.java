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
 * Project Entity - a project contains tasks and can have child projects
 */
@XmlRootElement(name = "Project")
@XmlAccessorType(XmlAccessType.FIELD)
public class Project extends KeyedEntity<Project> implements CalendarEntity {


    private static final long serialVersionUID = -3250115693306817331L;

    private Date StartDate;
    private Date DueDate;
    private String Description;
    private String Category;
    private String Status;
    private Integer Parent;

    public Project() {
    }

    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.KeyedEntity#clone()
     */
    @Override
    protected Project clone() {
        Project dst = new Project();
        dst.setKey(getKey());
        dst.setStartDate(getStartDate());
        dst.setDueDate(getDueDate());
        dst.setDescription(getDescription());
        dst.setCategory(getCategory());
        dst.setStatus(getStatus());
        dst.setParent(getParent());
        return (dst);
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
            abb = "PR" + getKey() + " ";
        String de = abb + getDescription();
        String tx = de.replace('\n', ' ');
        return tx;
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
    public Date getCreateTime() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Date getLastMod() {
        // TODO Auto-generated method stub
        return null;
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

    public Date getDueDate() {
        return this.DueDate;
    }

    public String getDescription() {
        return this.Description;
    }

    public String getCategory() {
        return this.Category;
    }

    public String getStatus() {
        return this.Status;
    }

    public Integer getParent() {
        return this.Parent;
    }

    public void setStartDate(Date StartDate) {
        this.StartDate = StartDate;
    }

    public void setDueDate(Date DueDate) {
        this.DueDate = DueDate;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public void setParent(Integer Parent) {
        this.Parent = Parent;
    }

    public String toString() {
        return "Project(StartDate=" + this.getStartDate() + ", DueDate=" + this.getDueDate() + ", Description=" + this.getDescription() + ", Category=" + this.getCategory() + ", Status=" + this.getStatus() + ", Parent=" + this.getParent() + ")";
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Project;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Project project = (Project) o;
        return Objects.equals(getStartDate(), project.getStartDate()) && Objects.equals(getDueDate(), project.getDueDate()) && Objects.equals(getDescription(), project.getDescription()) && Objects.equals(getCategory(), project.getCategory()) && Objects.equals(getStatus(), project.getStatus()) && Objects.equals(getParent(), project.getParent());
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(getStartDate());
        result = 31 * result + Objects.hashCode(getDueDate());
        result = 31 * result + Objects.hashCode(getDescription());
        result = 31 * result + Objects.hashCode(getCategory());
        result = 31 * result + Objects.hashCode(getStatus());
        result = 31 * result + Objects.hashCode(getParent());
        return result;
    }
}
