package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiNote extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiNote> CREATOR;
    public int comments;
    public long date;
    public int id;
    public int read_comments;
    public String text;
    public String title;
    public int user_id;
    public String view_url;

    static class a implements Parcelable.Creator<VKApiNote> {
        a() {
        }

        public VKApiNote a(Parcel r2) {
            return new VKApiNote(r2);
        }

        public VKApiNote[] b(int r1) {
            return new VKApiNote[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiNote createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiNote[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiNote() {
    }

    public VKApiNote(Parcel r3) {
        this.id = r3.readInt();
        this.user_id = r3.readInt();
        this.title = r3.readString();
        this.text = r3.readString();
        this.date = r3.readLong();
        this.comments = r3.readInt();
        this.read_comments = r3.readInt();
        this.view_url = r3.readString();
    }

    public VKApiNote(JSONObject r1) throws JSONException {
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
        return "note";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiNote parse(JSONObject r3) {
        this.id = r3.optInt("id");
        this.user_id = r3.optInt("user_id");
        this.title = r3.optString("title");
        this.text = r3.optString("text");
        this.date = r3.optLong("date");
        this.comments = r3.optInt("comments");
        this.read_comments = r3.optInt("read_comments");
        this.view_url = r3.optString("view_url");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("note");
        r0.append(this.user_id);
        r0.append('_');
        r0.append(this.id);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.user_id);
        r3.writeString(this.title);
        r3.writeString(this.text);
        r3.writeLong(this.date);
        r3.writeInt(this.comments);
        r3.writeInt(this.read_comments);
        r3.writeString(this.view_url);
    }
}
