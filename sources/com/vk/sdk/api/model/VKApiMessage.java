package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiMessage extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiMessage> CREATOR;
    public VKAttachments attachments;
    public String body;
    public long date;
    public boolean deleted;
    public boolean emoji;
    public VKList<VKApiMessage> fwd_messages;
    public int id;
    public boolean out;
    public boolean read_state;
    public String title;
    public int user_id;

    static class a implements Parcelable.Creator<VKApiMessage> {
        a() {
        }

        public VKApiMessage a(Parcel r2) {
            return new VKApiMessage(r2);
        }

        public VKApiMessage[] b(int r1) {
            return new VKApiMessage[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiMessage createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiMessage[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiMessage() {
        this.attachments = new VKAttachments();
    }

    public VKApiMessage(Parcel r4) {
        this.attachments = new VKAttachments();
        this.id = r4.readInt();
        this.user_id = r4.readInt();
        this.date = r4.readLong();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.read_state = r0;
        if (r4.readByte() == 0) goto L9;
        boolean r2 = true;
    L10:
        this.out = r2;
        this.title = r4.readString();
        this.body = r4.readString();
        this.attachments = (VKAttachments) r4.readParcelable(VKAttachments.class.getClassLoader());
        this.fwd_messages = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        if (r4.readByte() == 0) goto L13;
        boolean r3 = true;
    L14:
        this.emoji = r3;
        if (r4.readByte() != 0) goto L18;
        r1 = false;
    L18:
        this.deleted = r1;
        return;
    L13:
        r3 = false;
        goto L14
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public VKApiMessage(JSONObject r2) throws JSONException {
        this.attachments = new VKAttachments();
        parse(r2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.a
    public int getId() {
        return this.id;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiMessage parse(JSONObject r4) throws JSONException {
        this.id = r4.optInt("id");
        this.user_id = r4.optInt("user_id");
        this.date = r4.optLong("date");
        this.read_state = b.b(r4, "read_state");
        this.out = b.b(r4, "out");
        this.title = r4.optString("title");
        this.body = r4.optString("body");
        this.attachments.fill(r4.optJSONArray("attachments"));
        this.fwd_messages = new VKList(r4.optJSONArray("fwd_messages"), VKApiMessage.class);
        this.emoji = b.b(r4, "emoji");
        this.deleted = b.b(r4, "deleted");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.user_id);
        r3.writeLong(this.date);
        r3.writeByte(this.read_state ? 1 : 0);
        r3.writeByte(this.out ? 1 : 0);
        r3.writeString(this.title);
        r3.writeString(this.body);
        r3.writeParcelable(this.attachments, r4);
        r3.writeParcelable(this.fwd_messages, r4);
        r3.writeByte(this.emoji ? 1 : 0);
        r3.writeByte(this.deleted ? 1 : 0);
    }
}
