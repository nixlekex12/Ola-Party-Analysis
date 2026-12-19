package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiVideo extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiVideo> CREATOR;
    public String access_key;
    public int album_id;
    public boolean can_comment;
    public boolean can_repost;
    public int comments;
    public long date;
    public String description;
    public int duration;
    public String external;
    public int id;
    public int likes;
    public String link;
    public String mp4_1080;
    public String mp4_240;
    public String mp4_360;
    public String mp4_480;
    public String mp4_720;
    public int owner_id;
    public VKPhotoSizes photo;
    public String photo_130;
    public String photo_320;
    public String photo_640;
    public String player;
    public int privacy_comment;
    public int privacy_view;
    public boolean repeat;
    public String title;
    public boolean user_likes;
    public int views;

    static class a implements Parcelable.Creator<VKApiVideo> {
        a() {
        }

        public VKApiVideo a(Parcel r2) {
            return new VKApiVideo(r2);
        }

        public VKApiVideo[] b(int r1) {
            return new VKApiVideo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiVideo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiVideo[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiVideo() {
        this.photo = new VKPhotoSizes();
    }

    public VKApiVideo(Parcel r4) {
        this.photo = new VKPhotoSizes();
        this.id = r4.readInt();
        this.owner_id = r4.readInt();
        this.album_id = r4.readInt();
        this.title = r4.readString();
        this.description = r4.readString();
        this.duration = r4.readInt();
        this.link = r4.readString();
        this.date = r4.readLong();
        this.views = r4.readInt();
        this.player = r4.readString();
        this.photo_130 = r4.readString();
        this.photo_320 = r4.readString();
        this.photo_640 = r4.readString();
        this.photo = (VKPhotoSizes) r4.readParcelable(VKPhotoSizes.class.getClassLoader());
        this.access_key = r4.readString();
        this.comments = r4.readInt();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.can_comment = r0;
        if (r4.readByte() == 0) goto L9;
        boolean r2 = true;
    L10:
        this.can_repost = r2;
        if (r4.readByte() == 0) goto L13;
        boolean r3 = true;
    L14:
        this.user_likes = r3;
        if (r4.readByte() != 0) goto L18;
        r1 = false;
    L18:
        this.repeat = r1;
        this.likes = r4.readInt();
        this.privacy_view = r4.readInt();
        this.privacy_comment = r4.readInt();
        this.mp4_240 = r4.readString();
        this.mp4_360 = r4.readString();
        this.mp4_480 = r4.readString();
        this.mp4_720 = r4.readString();
        this.mp4_1080 = r4.readString();
        this.external = r4.readString();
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

    public VKApiVideo(JSONObject r2) throws JSONException {
        this.photo = new VKPhotoSizes();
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
        return "video";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiVideo parse(JSONObject r4) {
        this.id = r4.optInt("id");
        this.owner_id = r4.optInt("owner_id");
        this.title = r4.optString("title");
        this.description = r4.optString("description");
        this.duration = r4.optInt("duration");
        this.link = r4.optString("link");
        this.date = r4.optLong("date");
        this.views = r4.optInt("views");
        this.comments = r4.optInt("comments");
        this.player = r4.optString("player");
        this.access_key = r4.optString("access_key");
        this.album_id = r4.optInt("album_id");
        JSONObject r0 = r4.optJSONObject("likes");
        if (r0 == null) goto L5;
        this.likes = r0.optInt("count");
        this.user_likes = b.b(r0, "user_likes");
    L5:
        this.can_comment = b.b(r4, "can_comment");
        this.can_repost = b.b(r4, "can_repost");
        this.repeat = b.b(r4, "repeat");
        this.privacy_view = c.a(r4.optJSONObject("privacy_view"));
        this.privacy_comment = c.a(r4.optJSONObject("privacy_comment"));
        JSONObject r1 = r4.optJSONObject("files");
        if (r1 == null) goto L8;
        this.mp4_240 = r1.optString("mp4_240");
        this.mp4_360 = r1.optString("mp4_360");
        this.mp4_480 = r1.optString("mp4_480");
        this.mp4_720 = r1.optString("mp4_720");
        this.mp4_1080 = r1.optString("mp4_1080");
        this.external = r1.optString("external");
    L8:
        String r2 = r4.optString("photo_130");
        this.photo_130 = r2;
        if (TextUtils.isEmpty(r2) == true) goto L11;
        this.photo.add(VKApiPhotoSize.create(this.photo_130, 130));
    L11:
        String r3 = r4.optString("photo_320");
        this.photo_320 = r3;
        if (TextUtils.isEmpty(r3) == true) goto L14;
        this.photo.add(VKApiPhotoSize.create(this.photo_320, 320));
    L14:
        String r5 = r4.optString("photo_640");
        this.photo_640 = r5;
        if (TextUtils.isEmpty(r5) == true) goto L17;
        this.photo.add(VKApiPhotoSize.create(this.photo_640, 640));
    L17:
        return this;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("video");
        r0.append(this.owner_id);
        r0.append('_');
        r0.append(this.id);
        if (TextUtils.isEmpty(this.access_key) == true) goto L5;
        r0.append('_');
        r0.append(this.access_key);
    L5:
        return r0;
    }

    public String toString() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.owner_id);
        r3.writeInt(this.album_id);
        r3.writeString(this.title);
        r3.writeString(this.description);
        r3.writeInt(this.duration);
        r3.writeString(this.link);
        r3.writeLong(this.date);
        r3.writeInt(this.views);
        r3.writeString(this.player);
        r3.writeString(this.photo_130);
        r3.writeString(this.photo_320);
        r3.writeString(this.photo_640);
        r3.writeParcelable(this.photo, r4);
        r3.writeString(this.access_key);
        r3.writeInt(this.comments);
        r3.writeByte(this.can_comment ? 1 : 0);
        r3.writeByte(this.can_repost ? 1 : 0);
        r3.writeByte(this.user_likes ? 1 : 0);
        r3.writeByte(this.repeat ? 1 : 0);
        r3.writeInt(this.likes);
        r3.writeInt(this.privacy_view);
        r3.writeInt(this.privacy_comment);
        r3.writeString(this.mp4_240);
        r3.writeString(this.mp4_360);
        r3.writeString(this.mp4_480);
        r3.writeString(this.mp4_720);
        r3.writeString(this.mp4_1080);
        r3.writeString(this.external);
    }
}
