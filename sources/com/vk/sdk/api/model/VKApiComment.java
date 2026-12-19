package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiComment extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiComment> CREATOR;
    public VKAttachments attachments;
    public boolean can_like;
    public long date;
    public int from_id;
    public int id;
    public int likes;
    public int reply_to_comment;
    public int reply_to_user;
    public String text;
    public boolean user_likes;

    static class a implements Parcelable.Creator<VKApiComment> {
        a() {
        }

        public VKApiComment a(Parcel r2) {
            return new VKApiComment(r2);
        }

        public VKApiComment[] b(int r1) {
            return new VKApiComment[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiComment createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiComment[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiComment() {
        this.attachments = new VKAttachments();
    }

    public VKApiComment(Parcel r4) {
        this.attachments = new VKAttachments();
        this.id = r4.readInt();
        this.from_id = r4.readInt();
        this.date = r4.readLong();
        this.text = r4.readString();
        this.reply_to_user = r4.readInt();
        this.reply_to_comment = r4.readInt();
        this.likes = r4.readInt();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.user_likes = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.can_like = r1;
        this.attachments = (VKAttachments) r4.readParcelable(VKAttachments.class.getClassLoader());
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiComment(JSONObject r2) {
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
    public VKApiComment parse(JSONObject r3) {
        this.id = r3.optInt("id");
        this.from_id = r3.optInt("from_id");
        this.date = r3.optLong("date");
        this.text = r3.optString("text");
        this.reply_to_user = r3.optInt("reply_to_user");
        this.reply_to_comment = r3.optInt("reply_to_comment");
        this.attachments.fill(r3.optJSONArray("attachments"));
        JSONObject r4 = r3.optJSONObject("likes");
        this.likes = b.c(r4, "count");
        this.user_likes = b.b(r4, "user_likes");
        this.can_like = b.b(r4, "can_like");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.from_id);
        r3.writeLong(this.date);
        r3.writeString(this.text);
        r3.writeInt(this.reply_to_user);
        r3.writeInt(this.reply_to_comment);
        r3.writeInt(this.likes);
        r3.writeByte(this.user_likes ? 1 : 0);
        r3.writeByte(this.can_like ? 1 : 0);
        r3.writeParcelable(this.attachments, r4);
    }
}
