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

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;


/**
 * Memo Entity. A Memo is a simple text entry keyed by a memo name. It remains simple
 * since it corresponds to the simple memo objects that can be synced to a palm pilot.
 */
@XmlRootElement(name = "Memo")
@XmlAccessorType(XmlAccessType.FIELD)
public class Memo implements EncryptableEntity, Serializable {


    private static final long serialVersionUID = -6793670294661709573L;

    private String MemoName;
    private String MemoText;
    private Date Created;
    private Date Updated;
    private boolean encrypted = false;

    public Memo() {
    }


    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.KeyedEntity#clone()
     */
    public Memo copy() {
        Memo dst = new Memo();
        dst.setMemoName(getMemoName());
        dst.setMemoText(getMemoText());
        dst.setEncrypted(isEncrypted());
        dst.setCreated(getCreated());
        dst.setUpdated(getUpdated());
        return (dst);
    }

    @Override
    public void decrypt(String password) throws Exception {
        if (!isEncrypted())
            return;

        /* decrypt the memo text field */
        EncryptionHelper helper = new EncryptionHelper(password);
        String clearText = helper.decrypt(this.getMemoText());
        this.setMemoText(clearText);
        this.setEncrypted(false);
    }

    @Override
    public void encrypt(String password) throws Exception {
        if (isEncrypted())
            return;

        /* encrypt the memo text field */
        EncryptionHelper helper = new EncryptionHelper(password);
        String cipherText = helper.encrypt(this.getMemoText());
        this.setMemoText(cipherText);
        this.setEncrypted(true);

    }

    public String getMemoName() {
        return this.MemoName;
    }

    public String getMemoText() {
        return this.MemoText;
    }

    public Date getCreated() {
        return this.Created;
    }

    public Date getUpdated() {
        return this.Updated;
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public void setMemoName(String MemoName) {
        this.MemoName = MemoName;
    }

    public void setMemoText(String MemoText) {
        this.MemoText = MemoText;
    }

    public void setCreated(Date Created) {
        this.Created = Created;
    }

    public void setUpdated(Date Updated) {
        this.Updated = Updated;
    }

    public void setEncrypted(boolean encrypted) {
        this.encrypted = encrypted;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Memo;
    }

    public String toString() {
        return "Memo(MemoName=" + this.getMemoName() + ", MemoText=" + this.getMemoText() + ", Created=" + this.getCreated() + ", Updated=" + this.getUpdated() + ", encrypted=" + this.isEncrypted() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Memo memo = (Memo) o;
        return isEncrypted() == memo.isEncrypted() && Objects.equals(getMemoName(), memo.getMemoName()) && Objects.equals(getMemoText(), memo.getMemoText()) && Objects.equals(getCreated(), memo.getCreated()) && Objects.equals(getUpdated(), memo.getUpdated());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getMemoName());
        result = 31 * result + Objects.hashCode(getMemoText());
        result = 31 * result + Objects.hashCode(getCreated());
        result = 31 * result + Objects.hashCode(getUpdated());
        result = 31 * result + Boolean.hashCode(isEncrypted());
        return result;
    }
}
