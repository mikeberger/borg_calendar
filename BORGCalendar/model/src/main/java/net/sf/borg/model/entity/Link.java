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
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.Objects;


/**
 * Link entity. A Link represents an association between an Entity (Appointment, Project, Task, Address) and
 * another Entity, a URL, or a File
 */
@XmlRootElement(name = "Link")
@XmlAccessorType(XmlAccessType.NONE)
public class Link extends KeyedEntity<Link> {


    private static final long serialVersionUID = 1476303921088473573L;

    /**
     * The key of the owning KeyedEntity.
     */
    @XmlElement(name = "OwnerKey")
    private Integer ownerKey;

    /**
     * The type of the KeyedEntity - mapped in LinkModel.java
     */
    @XmlElement(name = "OwnerType")
    private String ownerType;

    /**
     * The identifier of the link target - i.e. an entity id, file path, or url
     */
    @XmlElement(name = "Path")
    private String path;

    /**
     * The link type - see LinkModel.LinkType.
     */
    @XmlElement(name = "LinkType")
    private String linkType;

    public Link() {
    }

    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.KeyedEntity#clone()
     */
    @Override
    protected Link clone() {
        Link dst = new Link();
        dst.setKey(getKey());
        dst.setLinkType(getLinkType());
        dst.setOwnerKey(getOwnerKey());
        dst.setOwnerType(getOwnerType());
        dst.setPath(getPath());
        return (dst);
    }


    public Integer getOwnerKey() {
        return this.ownerKey;
    }

    public String getOwnerType() {
        return this.ownerType;
    }

    public String getPath() {
        return this.path;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public void setOwnerKey(Integer ownerKey) {
        this.ownerKey = ownerKey;
    }

    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setLinkType(String linkType) {
        this.linkType = linkType;
    }

    public String toString() {
        return "Link(ownerKey=" + this.getOwnerKey() + ", ownerType=" + this.getOwnerType() + ", path=" + this.getPath() + ", linkType=" + this.getLinkType() + ")";
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Link;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Link link = (Link) o;
        return Objects.equals(ownerKey, link.ownerKey) && Objects.equals(ownerType, link.ownerType) && Objects.equals(path, link.path) && Objects.equals(linkType, link.linkType);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(ownerKey);
        result = 31 * result + Objects.hashCode(ownerType);
        result = 31 * result + Objects.hashCode(path);
        result = 31 * result + Objects.hashCode(linkType);
        return result;
    }
}
