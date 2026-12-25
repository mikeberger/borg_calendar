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

import java.util.Date;
import java.util.Objects;


/**
 * This class is a non-persisted entity that is used when the model needs to package
 * a transient, calculated entity for the UI, such as a calculated holiday or birthday based on the
 * address book.
 */
public class LabelEntity implements CalendarEntity {

    private String color;
    private Date date;
    private String Text;
    private String tooltipText;

    public LabelEntity() {
    }


    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.CalendarEntity#getDuration()
     */
    @Override
    public Integer getDuration() {
        return Integer.valueOf(0);
    }

    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.CalendarEntity#getNextTodo()
     */
    @Override
    public Date getNextTodo() {
        return null;
    }

    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.CalendarEntity#getTodo()
     */
    @Override
    public boolean isTodo() {
        return false;
    }

    @Override
    public Integer getPriority() {
        return null;
    }

    @Override
    public boolean isPrivate() {
        return false;
    }

    public String getTooltipText() {
        // TODO Auto-generated method stub
        return tooltipText;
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
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getBody() {
        // TODO Auto-generated method stub
        return null;
    }


    public String getColor() {
        return this.color;
    }

    public Date getDate() {
        return this.date;
    }

    public String getText() {
        return this.Text;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setText(String Text) {
        this.Text = Text;
    }

    public void setTooltipText(String tooltipText) {
        this.tooltipText = tooltipText;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof LabelEntity;
    }

    public String toString() {
        return "LabelEntity(color=" + this.getColor() + ", date=" + this.getDate() + ", Text=" + this.getText() + ", tooltipText=" + this.getTooltipText() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        LabelEntity that = (LabelEntity) o;
        return Objects.equals(color, that.color) && Objects.equals(date, that.date) && Objects.equals(Text, that.Text) && Objects.equals(tooltipText, that.tooltipText);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(color);
        result = 31 * result + Objects.hashCode(date);
        result = 31 * result + Objects.hashCode(Text);
        result = 31 * result + Objects.hashCode(tooltipText);
        return result;
    }
}
