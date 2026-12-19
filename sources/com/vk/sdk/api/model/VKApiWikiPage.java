package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiWikiPage extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiWikiPage> CREATOR;
    public long created;
    public int creator_id;
    public boolean current_user_can_edit;
    public boolean current_user_can_edit_access;
    public long edited;
    public int editor_id;
    public int group_id;
    public int id;
    public String parent;
    public String parent2;
    public String source;
    public String title;
    public int who_can_edit;
    public int who_can_view;

    static class a implements Parcelable.Creator<VKApiWikiPage> {
        a() {
        }

        public VKApiWikiPage a(Parcel r2) {
            return new VKApiWikiPage(r2);
        }

        public VKApiWikiPage[] b(int r1) {
            return new VKApiWikiPage[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiWikiPage createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiWikiPage[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiWikiPage() {
    }

    public VKApiWikiPage(Parcel r4) {
        this.id = r4.readInt();
        this.group_id = r4.readInt();
        this.creator_id = r4.readInt();
        this.title = r4.readString();
        this.source = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.current_user_can_edit = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.current_user_can_edit_access = r1;
        this.who_can_view = r4.readInt();
        this.who_can_edit = r4.readInt();
        this.editor_id = r4.readInt();
        this.edited = r4.readLong();
        this.created = r4.readLong();
        this.parent = r4.readString();
        this.parent2 = r4.readString();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiWikiPage(JSONObject r1) throws JSONException {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment, com.vk.sdk.api.model.a
    public int getId() {
        return this.id;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public String getType() {
        return "page";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiWikiPage parse(JSONObject r3) {
        this.id = r3.optInt("id");
        this.group_id = r3.optInt("group_id");
        this.creator_id = r3.optInt("creator_id");
        this.title = r3.optString("title");
        this.source = r3.optString("source");
        this.current_user_can_edit = b.b(r3, "current_user_can_edit");
        this.current_user_can_edit_access = b.b(r3, "current_user_can_edit_access");
        this.who_can_view = r3.optInt("who_can_view");
        this.who_can_edit = r3.optInt("who_can_edit");
        this.editor_id = r3.optInt("editor_id");
        this.edited = r3.optLong("edited");
        this.created = r3.optLong("created");
        this.parent = r3.optString("parent");
        this.parent2 = r3.optString("parent2");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("page");
        r0.append(this.group_id);
        r0.append('_');
        r0.append(this.id);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.group_id);
        r3.writeInt(this.creator_id);
        r3.writeString(this.title);
        r3.writeString(this.source);
        r3.writeByte(this.current_user_can_edit ? 1 : 0);
        r3.writeByte(this.current_user_can_edit_access ? 1 : 0);
        r3.writeInt(this.who_can_view);
        r3.writeInt(this.who_can_edit);
        r3.writeInt(this.editor_id);
        r3.writeLong(this.edited);
        r3.writeLong(this.created);
        r3.writeString(this.parent);
        r3.writeString(this.parent2);
    }
}
