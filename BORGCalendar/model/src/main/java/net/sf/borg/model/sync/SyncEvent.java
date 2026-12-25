package net.sf.borg.model.sync;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import net.sf.borg.model.Model.ChangeEvent.ChangeAction;
import net.sf.borg.model.entity.SyncableEntity.ObjectType;

import java.util.Objects;

@XmlRootElement(name = "SyncEvent")
@XmlAccessorType(XmlAccessType.FIELD)
public class SyncEvent {


	private Integer id;
	private String uid;
	private String url;
	private ChangeAction action;
	private ObjectType objectType;

	public SyncEvent(Integer id, String uid, String url, ChangeAction action, ObjectType objectType) {
		this.id = id;
		this.uid = uid;
		this.url = url;
		this.action = action;
		this.objectType = objectType;
	}

	public SyncEvent() {
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		SyncEvent syncEvent = (SyncEvent) o;
		return Objects.equals(getId(), syncEvent.getId()) && Objects.equals(getUid(), syncEvent.getUid()) && Objects.equals(getUrl(), syncEvent.getUrl()) && getAction() == syncEvent.getAction() && getObjectType() == syncEvent.getObjectType();
	}

	@Override
	public int hashCode() {
		int result = Objects.hashCode(getId());
		result = 31 * result + Objects.hashCode(getUid());
		result = 31 * result + Objects.hashCode(getUrl());
		result = 31 * result + Objects.hashCode(getAction());
		result = 31 * result + Objects.hashCode(getObjectType());
		return result;
	}

	public Integer getId() {
		return this.id;
	}

	public String getUid() {
		return this.uid;
	}

	public String getUrl() {
		return this.url;
	}

	public ChangeAction getAction() {
		return this.action;
	}

	public ObjectType getObjectType() {
		return this.objectType;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public void setAction(ChangeAction action) {
		this.action = action;
	}

	public void setObjectType(ObjectType objectType) {
		this.objectType = objectType;
	}

	protected boolean canEqual(final Object other) {
		return other instanceof SyncEvent;
	}

	public String toString() {
		return "SyncEvent(id=" + this.getId() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ", action=" + this.getAction() + ", objectType=" + this.getObjectType() + ")";
	}
}
