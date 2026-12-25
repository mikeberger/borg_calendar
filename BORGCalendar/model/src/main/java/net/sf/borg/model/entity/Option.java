/*
This file is part of BORG.
 
    BORG is free software; you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation; either version 2 of the License, or
    (at your option) any later version.
 
    BORG is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.
 
    You should have received a copy of the GNU General Public License
    along with BORG; if not, write to the Free Software
    Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 
Copyright 2003 by Mike Berger
 */

package net.sf.borg.model.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.Objects;

/**
 * Each BorgOption instance holds a single row from the options table in the database
 */
@XmlRootElement(name = "Option")
@XmlAccessorType(XmlAccessType.NONE)
public class Option {

    /**
     * for JAXB
     */
    @SuppressWarnings("unused")
    private Option() {
        // empty
    }

    /**
     * Instantiates a new borg option.
     *
     * @param key   the key
     * @param value the value
     */
    public Option(String key, String value) {
        this.key = key;
        this.value = value;
    }


    /**
     * The key.
     */
    @XmlElement(name = "Key")
    private String key;

    /**
     * The value.
     */
    @XmlElement(name = "Value")
    private String value;

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Option;
    }

    public String toString() {
        return "Option(key=" + this.getKey() + ", value=" + this.getValue() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Option option = (Option) o;
        return Objects.equals(getKey(), option.getKey()) && Objects.equals(getValue(), option.getValue());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getKey());
        result = 31 * result + Objects.hashCode(getValue());
        return result;
    }
}