package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPost extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiPost> CREATOR;
    public VKAttachments attachments;
    public boolean can_like;
    public boolean can_post_comment;
    public boolean can_publish;
    public int comments_count;
    public VKList<VKApiPost> copy_history;
    public long date;
    public boolean friends_only;
    public int from_id;
    public VKApiPlace geo;
    public int id;
    public int likes_count;
    public String post_type;
    public int reply_owner_id;
    public int reply_post_id;
    public int reposts_count;
    public int signer_id;
    public String text;
    public int to_id;
    public boolean user_likes;
    public boolean user_reposted;

    static class a implements Parcelable.Creator<VKApiPost> {
        a() {
        }

        public VKApiPost a(Parcel r2) {
            return new VKApiPost(r2);
        }

        public VKApiPost[] b(int r1) {
            return new VKApiPost[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPost createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPost[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPost() {
        this.attachments = new VKAttachments();
    }

    public VKApiPost(Parcel r4) {
        this.attachments = new VKAttachments();
        this.id = r4.readInt();
        this.to_id = r4.readInt();
        this.from_id = r4.readInt();
        this.date = r4.readLong();
        this.text = r4.readString();
        this.reply_owner_id = r4.readInt();
        this.reply_post_id = r4.readInt();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.friends_only = r0;
        this.comments_count = r4.readInt();
        if (r4.readByte() == 0) goto L9;
        boolean r2 = true;
    L10:
        this.can_post_comment = r2;
        this.likes_count = r4.readInt();
        if (r4.readByte() == 0) goto L13;
        boolean r3 = true;
    L14:
        this.user_likes = r3;
        if (r4.readByte() == 0) goto L17;
        boolean r5 = true;
    L18:
        this.can_like = r5;
        if (r4.readByte() == 0) goto L21;
        boolean r6 = true;
    L22:
        this.can_publish = r6;
        this.reposts_count = r4.readInt();
        if (r4.readByte() != 0) goto L26;
        r1 = false;
    L26:
        this.user_reposted = r1;
        this.post_type = r4.readString();
        this.attachments = (VKAttachments) r4.readParcelable(VKAttachments.class.getClassLoader());
        this.geo = (VKApiPlace) r4.readParcelable(VKApiPlace.class.getClassLoader());
        this.signer_id = r4.readInt();
        return;
    L21:
        r6 = false;
        goto L22
    L17:
        r5 = false;
        goto L18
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

    public VKApiPost(JSONObject r2) throws JSONException {
        this.attachments = new VKAttachments();
        parse(r2);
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
        return "wall";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiPost parse(JSONObject r4) throws JSONException {
        this.id = r4.optInt("id");
        this.to_id = r4.optInt("to_id");
        this.from_id = r4.optInt("from_id");
        this.date = r4.optLong("date");
        this.text = r4.optString("text");
        this.reply_owner_id = r4.optInt("reply_owner_id");
        this.reply_post_id = r4.optInt("reply_post_id");
        this.friends_only = b.b(r4, "friends_only");
        JSONObject r0 = r4.optJSONObject("comments");
        if (r0 == null) goto L5;
        this.comments_count = r0.optInt("count");
        this.can_post_comment = b.b(r0, "can_post");
    L5:
        JSONObject r1 = r4.optJSONObject("likes");
        if (r1 == null) goto L8;
        this.likes_count = r1.optInt("count");
        this.user_likes = b.b(r1, "user_likes");
        this.can_like = b.b(r1, "can_like");
        this.can_publish = b.b(r1, "can_publish");
    L8:
        JSONObject r2 = r4.optJSONObject("reposts");
        if (r2 == null) goto L11;
        this.reposts_count = r2.optInt("count");
        this.user_reposted = b.b(r2, "user_reposted");
    L11:
        this.post_type = r4.optString("post_type");
        this.attachments.fill(r4.optJSONArray("attachments"));
        JSONObject r3 = r4.optJSONObject("geo");
        if (r3 == null) goto L14;
        this.geo = new VKApiPlace().parse(r3);
    L14:
        this.signer_id = r4.optInt("signer_id");
        this.copy_history = new VKList(r4.optJSONArray("copy_history"), VKApiPost.class);
        return this;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("wall");
        r0.append(this.to_id);
        r0.append('_');
        r0.append(this.id);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.to_id);
        r3.writeInt(this.from_id);
        r3.writeLong(this.date);
        r3.writeString(this.text);
        r3.writeInt(this.reply_owner_id);
        r3.writeInt(this.reply_post_id);
        r3.writeByte(this.friends_only ? 1 : 0);
        r3.writeInt(this.comments_count);
        r3.writeByte(this.can_post_comment ? 1 : 0);
        r3.writeInt(this.likes_count);
        r3.writeByte(this.user_likes ? 1 : 0);
        r3.writeByte(this.can_like ? 1 : 0);
        r3.writeByte(this.can_publish ? 1 : 0);
        r3.writeInt(this.reposts_count);
        r3.writeByte(this.user_reposted ? 1 : 0);
        r3.writeString(this.post_type);
        r3.writeParcelable(this.attachments, r4);
        r3.writeParcelable(this.geo, r4);
        r3.writeInt(this.signer_id);
    }
}
