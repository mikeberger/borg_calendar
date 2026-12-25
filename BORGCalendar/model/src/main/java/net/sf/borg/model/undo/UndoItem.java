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
package net.sf.borg.model.undo;


import java.util.Objects;

/**
 * Abstract base class for holding a single item of work that can be undone.
 */
public abstract class UndoItem<T> {

	/**
	 * The description of the event that can be undone.
	 */
	private String description;

	/**
	 * The action that was taken.
	 */
	protected ActionType action;

	/**
	 * the KeyedEntity that can be undone
	 */
	protected T item;

	public UndoItem() {
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		UndoItem<?> undoItem = (UndoItem<?>) o;
		return Objects.equals(getDescription(), undoItem.getDescription()) && getAction() == undoItem.getAction() && Objects.equals(getItem(), undoItem.getItem());
	}

	@Override
	public int hashCode() {
		int result = Objects.hashCode(getDescription());
		result = 31 * result + Objects.hashCode(getAction());
		result = 31 * result + Objects.hashCode(getItem());
		return result;
	}

	public String getDescription() {
		return this.description;
	}

	public ActionType getAction() {
		return this.action;
	}

	public T getItem() {
		return this.item;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setAction(ActionType action) {
		this.action = action;
	}

	public void setItem(T item) {
		this.item = item;
	}

	protected boolean canEqual(final Object other) {
		return other instanceof UndoItem;
	}

	public String toString() {
		return "UndoItem(description=" + this.getDescription() + ", action=" + this.getAction() + ", item=" + this.getItem() + ")";
	}

	/**
	 * actions that can be applied to an item that need to be undone
	 */
	protected enum ActionType {

		ADD, DELETE, UPDATE
	}

	/**
	 * execute the undo action on the item.
	 */
	public abstract void executeUndo() throws Exception;


}
