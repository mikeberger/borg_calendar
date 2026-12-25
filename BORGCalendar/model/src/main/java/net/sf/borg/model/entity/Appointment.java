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
import net.sf.borg.common.EncryptionHelper;
import net.sf.borg.common.Resource;

import java.util.Date;
import java.util.Objects;
import java.util.Vector;

/**
 * The Appointment Entity
 */
@XmlRootElement(name = "Appointment")
@XmlAccessorType(XmlAccessType.FIELD)
// exclude key and encryption field from hashcode
public class Appointment extends KeyedEntity<Appointment> implements
        CalendarEntity, EncryptableEntity, SyncableEntity {

    private static final long serialVersionUID = 7225675837209156249L;

    private Date Date;
    /**
     * The Duration in minutes
     */
    private Integer Duration = 0;
    private String Text;
    /**
     * The Skip list. - a list of repeat occurrences that are marked as skipped.
     */
    private Vector<String> SkipList;
    /**
     * The Next todo - the date of the next todo for repeating todos
     */
    private Date NextTodo;
    /**
     * The Vacation flag - 0 = not vacation 1 = vacation day, 2 = half day
     */
    private Integer Vacation = 0;
    /**
     * The Holiday flag (1 = holiday)
     */
    private Integer Holiday = 0;
    /**
     * The Private flag (1 = private)
     */
    private boolean Private;
    /**
     * The number of Repeat Times.
     */
    private Integer Times = 1;
    /**
     * The repeat Frequency.
     */
    private String Frequency;
    /**
     * The Todo flag.
     */
    private boolean Todo;
    private String Color;
    private boolean RepeatFlag;
    private String Category;
    /**
     * The Reminder times. See ReminderTimes.java
     */
    private String ReminderTimes;
    /**
     * The Untimed flag.Y = untimed provides a positive indication that an
     * appointment has no specific time of day
     */
    private String Untimed;
    private Date repeatUntil;
    private Integer priority = 5;
    private Date createTime;
    private Date lastMod;
    private String uid;
    private String url;
    private boolean encrypted = false;

    public Appointment() {
    }


    @SuppressWarnings("unchecked")
    @Override
    protected Appointment clone() {
        Appointment dst = new Appointment();
        dst.setKey(getKey());
        dst.setDate(getDate());
        dst.setDuration(getDuration());
        dst.setText(getText());
        Vector<String> v = getSkipList();
        if (v != null) {
            dst.setSkipList((Vector<String>) v.clone());
        }
        dst.setNextTodo(getNextTodo());
        dst.setVacation(getVacation());
        dst.setHoliday(getHoliday());
        dst.setPrivate(isPrivate());
        dst.setTimes(getTimes());
        dst.setFrequency(getFrequency());
        dst.setTodo(isTodo());
        dst.setColor(getColor());
        dst.setRepeatFlag(isRepeatFlag());
        dst.setCategory(getCategory());
        dst.setReminderTimes(getReminderTimes());
        dst.setUntimed(getUntimed());
        dst.setEncrypted(isEncrypted());
        dst.setRepeatUntil(getRepeatUntil());
        dst.setPriority(getPriority());
        dst.setCreateTime(getCreateTime());
        dst.setLastMod(getLastMod());
        dst.setUid(getUid());
        dst.setUrl(getUrl());
        return (dst);
    }

    @Override
    public void decrypt(String password) throws Exception {
        if (!isEncrypted())
            return;

        EncryptionHelper helper = new EncryptionHelper(password);
        String clearText = helper.decrypt(this.getText());
        this.setText(clearText);
        this.setEncrypted(false);
    }

    @Override
    public void encrypt(String password) throws Exception {
        if (isEncrypted())
            return;

        EncryptionHelper helper = new EncryptionHelper(password);
        String cipherText = helper.encrypt(this.getText());
        this.setText(cipherText);
        this.setEncrypted(true);

    }

    /**
     * get the appointment text or a generic message if encrypted
     *
     * @return
     */
    public String getClearText() {
        if (isEncrypted())
            return (Resource.getResourceString("EncryptedItemShort"));
        return getText();
    }

    @Override
    public SyncableEntity.ObjectType getObjectType() {
        return SyncableEntity.ObjectType.APPOINTMENT;
    }

    public String getTitle() {
        String t = getText();
        if (t == null)
            t = "";
        int newlineIndex = t.indexOf('\n');
        if (newlineIndex != -1) {
            return t.substring(0, newlineIndex);
        }

        return getText();
    }

    public String getBody() {
        String t = getText();
        if (t == null)
            t = "";
        int newlineIndex = t.indexOf('\n');
        if (newlineIndex != -1) {
            return t.substring(newlineIndex + 1);
        }

        return "";
    }

    public Date getDate() {
        return this.Date;
    }

    public Integer getDuration() {
        return this.Duration;
    }

    public String getText() {
        return this.Text;
    }

    public Vector<String> getSkipList() {
        return this.SkipList;
    }

    public Date getNextTodo() {
        return this.NextTodo;
    }

    public Integer getVacation() {
        return this.Vacation;
    }

    public Integer getHoliday() {
        return this.Holiday;
    }

    public boolean isPrivate() {
        return this.Private;
    }

    public Integer getTimes() {
        return this.Times;
    }

    public String getFrequency() {
        return this.Frequency;
    }

    public boolean isTodo() {
        return this.Todo;
    }

    public String getColor() {
        return this.Color;
    }

    public boolean isRepeatFlag() {
        return this.RepeatFlag;
    }

    public String getCategory() {
        return this.Category;
    }

    public String getReminderTimes() {
        return this.ReminderTimes;
    }

    public String getUntimed() {
        return this.Untimed;
    }

    public Date getRepeatUntil() {
        return this.repeatUntil;
    }

    public Integer getPriority() {
        return this.priority;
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

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public void setDate(Date Date) {
        this.Date = Date;
    }

    public void setDuration(Integer Duration) {
        this.Duration = Duration;
    }

    public void setText(String Text) {
        this.Text = Text;
    }

    public void setSkipList(Vector<String> SkipList) {
        this.SkipList = SkipList;
    }

    public void setNextTodo(Date NextTodo) {
        this.NextTodo = NextTodo;
    }

    public void setVacation(Integer Vacation) {
        this.Vacation = Vacation;
    }

    public void setHoliday(Integer Holiday) {
        this.Holiday = Holiday;
    }

    public void setPrivate(boolean Private) {
        this.Private = Private;
    }

    public void setTimes(Integer Times) {
        this.Times = Times;
    }

    public void setFrequency(String Frequency) {
        this.Frequency = Frequency;
    }

    public void setTodo(boolean Todo) {
        this.Todo = Todo;
    }

    public void setColor(String Color) {
        this.Color = Color;
    }

    public void setRepeatFlag(boolean RepeatFlag) {
        this.RepeatFlag = RepeatFlag;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public void setReminderTimes(String ReminderTimes) {
        this.ReminderTimes = ReminderTimes;
    }

    public void setUntimed(String Untimed) {
        this.Untimed = Untimed;
    }

    public void setRepeatUntil(Date repeatUntil) {
        this.repeatUntil = repeatUntil;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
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

    public void setEncrypted(boolean encrypted) {
        this.encrypted = encrypted;
    }

    public String toString() {
        return "Appointment(Date=" + this.getDate() + ", Duration=" + this.getDuration() + ", Text=" + this.getText() + ", SkipList=" + this.getSkipList() + ", NextTodo=" + this.getNextTodo() + ", Vacation=" + this.getVacation() + ", Holiday=" + this.getHoliday() + ", Private=" + this.isPrivate() + ", Times=" + this.getTimes() + ", Frequency=" + this.getFrequency() + ", Todo=" + this.isTodo() + ", Color=" + this.getColor() + ", RepeatFlag=" + this.isRepeatFlag() + ", Category=" + this.getCategory() + ", ReminderTimes=" + this.getReminderTimes() + ", Untimed=" + this.getUntimed() + ", repeatUntil=" + this.getRepeatUntil() + ", priority=" + this.getPriority() + ", createTime=" + this.getCreateTime() + ", lastMod=" + this.getLastMod() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ", encrypted=" + this.isEncrypted() + ")";
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Appointment;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Appointment that = (Appointment) o;
        return Private == that.Private && Todo == that.Todo && RepeatFlag == that.RepeatFlag && encrypted == that.encrypted && Objects.equals(Date, that.Date) && Objects.equals(Duration, that.Duration) && Objects.equals(Text, that.Text) && Objects.equals(SkipList, that.SkipList) && Objects.equals(NextTodo, that.NextTodo) && Objects.equals(Vacation, that.Vacation) && Objects.equals(Holiday, that.Holiday) && Objects.equals(Times, that.Times) && Objects.equals(Frequency, that.Frequency) && Objects.equals(Color, that.Color) && Objects.equals(Category, that.Category) && Objects.equals(ReminderTimes, that.ReminderTimes) && Objects.equals(Untimed, that.Untimed) && Objects.equals(repeatUntil, that.repeatUntil) && Objects.equals(priority, that.priority) && Objects.equals(createTime, that.createTime) && Objects.equals(lastMod, that.lastMod) && Objects.equals(uid, that.uid) && Objects.equals(url, that.url);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(Date);
        result = 31 * result + Objects.hashCode(Duration);
        result = 31 * result + Objects.hashCode(Text);
        result = 31 * result + Objects.hashCode(SkipList);
        result = 31 * result + Objects.hashCode(NextTodo);
        result = 31 * result + Objects.hashCode(Vacation);
        result = 31 * result + Objects.hashCode(Holiday);
        result = 31 * result + Boolean.hashCode(Private);
        result = 31 * result + Objects.hashCode(Times);
        result = 31 * result + Objects.hashCode(Frequency);
        result = 31 * result + Boolean.hashCode(Todo);
        result = 31 * result + Objects.hashCode(Color);
        result = 31 * result + Boolean.hashCode(RepeatFlag);
        result = 31 * result + Objects.hashCode(Category);
        result = 31 * result + Objects.hashCode(ReminderTimes);
        result = 31 * result + Objects.hashCode(Untimed);
        result = 31 * result + Objects.hashCode(repeatUntil);
        result = 31 * result + Objects.hashCode(priority);
        result = 31 * result + Objects.hashCode(createTime);
        result = 31 * result + Objects.hashCode(lastMod);
        result = 31 * result + Objects.hashCode(uid);
        result = 31 * result + Objects.hashCode(url);
        result = 31 * result + Boolean.hashCode(encrypted);
        return result;
    }
}
