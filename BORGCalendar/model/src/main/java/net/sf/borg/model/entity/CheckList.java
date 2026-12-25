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

 Copyright 2003-2010 by Mike Berger
 */
package net.sf.borg.model.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * CheckList Entity. A CheckList holds a list of items that can be either checked or unchecked
 */
@XmlRootElement(name = "CheckList")
@XmlAccessorType(XmlAccessType.FIELD)
public class CheckList implements Cloneable {

    public CheckList() {
    }

    public String getCheckListName() {
        return this.CheckListName;
    }

    public List<Item> getItems() {
        return this.items;
    }

    public void setCheckListName(String CheckListName) {
        this.CheckListName = CheckListName;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof CheckList;
    }

    public String toString() {
        return "CheckList(CheckListName=" + this.getCheckListName() + ", items=" + this.getItems() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        CheckList checkList = (CheckList) o;
        return Objects.equals(CheckListName, checkList.CheckListName) && Objects.equals(items, checkList.items);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(CheckListName);
        result = 31 * result + Objects.hashCode(items);
        return result;
    }

    /**
     * Item hold a single net.sf.borg.ui.checklist entry.
     */
    @XmlRootElement(name = "Item")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Item {

        private Boolean checked;
        private String text;

        public Item() {
        }

        @Override
        protected Object clone() throws CloneNotSupportedException {
            Item copy = new Item();
            copy.setText(text);
            copy.setChecked(checked);
            return copy;
        }

        public Boolean getChecked() {
            return this.checked;
        }

        public String getText() {
            return this.text;
        }

        public void setChecked(Boolean checked) {
            this.checked = checked;
        }

        public void setText(String text) {
            this.text = text;
        }

        public boolean equals(final Object o) {
            if (o == this) return true;
            if (!(o instanceof Item)) return false;
            final Item other = (Item) o;
            if (!other.canEqual((Object) this)) return false;
            final Object this$checked = this.getChecked();
            final Object other$checked = other.getChecked();
            if (this$checked == null ? other$checked != null : !this$checked.equals(other$checked)) return false;
            final Object this$text = this.getText();
            final Object other$text = other.getText();
            if (this$text == null ? other$text != null : !this$text.equals(other$text)) return false;
            return true;
        }

        protected boolean canEqual(final Object other) {
            return other instanceof Item;
        }

        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final Object $checked = this.getChecked();
            result = result * PRIME + ($checked == null ? 43 : $checked.hashCode());
            final Object $text = this.getText();
            result = result * PRIME + ($text == null ? 43 : $text.hashCode());
            return result;
        }

        public String toString() {
            return "CheckList.Item(checked=" + this.getChecked() + ", text=" + this.getText() + ")";
        }
    }

    private String CheckListName;
    private List<Item> items = new ArrayList<Item>();

    /* (non-Javadoc)
     * @see net.sf.borg.model.entity.KeyedEntity#clone()
     */
    @Override
    public CheckList clone() {
        CheckList dst = new CheckList();
        dst.setCheckListName(getCheckListName());
        dst.items.addAll(items);
        return (dst);
    }


}
