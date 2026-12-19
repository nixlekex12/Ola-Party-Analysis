package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPhoto extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiPhoto> CREATOR;
    public String access_key;
    public int album_id;
    public boolean can_comment;
    public int comments;
    public long date;
    public int height;
    public int id;
    public int likes;
    public int owner_id;
    public String photo_1280;
    public String photo_130;
    public String photo_2560;
    public String photo_604;
    public String photo_75;
    public String photo_807;
    public VKPhotoSizes src;
    public int tags;
    public String text;
    public boolean user_likes;
    public int width;

    static class a implements Parcelable.Creator<VKApiPhoto> {
        a() {
        }

        public VKApiPhoto a(Parcel r2) {
            return new VKApiPhoto(r2);
        }

        public VKApiPhoto[] b(int r1) {
            return new VKApiPhoto[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhoto createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhoto[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPhoto() {
        this.src = new VKPhotoSizes();
    }

    public VKApiPhoto(Parcel r4) {
        this.src = new VKPhotoSizes();
        this.id = r4.readInt();
        this.album_id = r4.readInt();
        this.owner_id = r4.readInt();
        this.width = r4.readInt();
        this.height = r4.readInt();
        this.text = r4.readString();
        this.date = r4.readLong();
        this.src = (VKPhotoSizes) r4.readParcelable(VKPhotoSizes.class.getClassLoader());
        this.photo_75 = r4.readString();
        this.photo_130 = r4.readString();
        this.photo_604 = r4.readString();
        this.photo_807 = r4.readString();
        this.photo_1280 = r4.readString();
        this.photo_2560 = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.user_likes = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.can_comment = r1;
        this.likes = r4.readInt();
        this.comments = r4.readInt();
        this.tags = r4.readInt();
        this.access_key = r4.readString();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiPhoto(String r2) {
        this.src = new VKPhotoSizes();
        if (r2.startsWith("photo") == false) goto L6;
        String[] r3 = r2.substring(5).split("_");
        this.owner_id = Integer.parseInt(r3[0]);
        this.id = Integer.parseInt(r3[1]);
        return;
    }

    public VKApiPhoto(JSONObject r2) throws JSONException {
        this.src = new VKPhotoSizes();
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
        return "photo";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiPhoto parse(JSONObject r5) {
        this.album_id = r5.optInt("album_id");
        this.date = r5.optLong("date");
        this.height = r5.optInt("height");
        this.width = r5.optInt("width");
        this.owner_id = r5.optInt("owner_id");
        this.id = r5.optInt("id");
        this.text = r5.optString("text");
        this.access_key = r5.optString("access_key");
        this.photo_75 = r5.optString("photo_75");
        this.photo_130 = r5.optString("photo_130");
        this.photo_604 = r5.optString("photo_604");
        this.photo_807 = r5.optString("photo_807");
        this.photo_1280 = r5.optString("photo_1280");
        this.photo_2560 = r5.optString("photo_2560");
        JSONObject r0 = r5.optJSONObject("likes");
        this.likes = b.c(r0, "count");
        this.user_likes = b.b(r0, "user_likes");
        this.comments = b.c(r5.optJSONObject("comments"), "count");
        this.tags = b.c(r5.optJSONObject("tags"), "count");
        this.can_comment = b.b(r5, "can_comment");
        this.src.setOriginalDimension(this.width, this.height);
        JSONArray r6 = r5.optJSONArray("sizes");
        if (r6 == null) goto L6;
        this.src.fill(r6);
    L24:
        return this;
    L6:
        if (TextUtils.isEmpty(this.photo_75) == true) goto L9;
        this.src.add(VKApiPhotoSize.create(this.photo_75, 's', this.width, this.height));
    L9:
        if (TextUtils.isEmpty(this.photo_130) == true) goto L12;
        this.src.add(VKApiPhotoSize.create(this.photo_130, 'm', this.width, this.height));
    L12:
        if (TextUtils.isEmpty(this.photo_604) == true) goto L15;
        this.src.add(VKApiPhotoSize.create(this.photo_604, 'x', this.width, this.height));
    L15:
        if (TextUtils.isEmpty(this.photo_807) == true) goto L18;
        this.src.add(VKApiPhotoSize.create(this.photo_807, 'y', this.width, this.height));
    L18:
        if (TextUtils.isEmpty(this.photo_1280) == true) goto L21;
        this.src.add(VKApiPhotoSize.create(this.photo_1280, 'z', this.width, this.height));
    L21:
        if (TextUtils.isEmpty(this.photo_2560) == true) goto L23;
        this.src.add(VKApiPhotoSize.create(this.photo_2560, 'w', this.width, this.height));
    L23:
        this.src.sort();
        goto L24
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("photo");
        r0.append(this.owner_id);
        r0.append('_');
        r0.append(this.id);
        if (TextUtils.isEmpty(this.access_key) == true) goto L5;
        r0.append('_');
        r0.append(this.access_key);
    L5:
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.album_id);
        r3.writeInt(this.owner_id);
        r3.writeInt(this.width);
        r3.writeInt(this.height);
        r3.writeString(this.text);
        r3.writeLong(this.date);
        r3.writeParcelable(this.src, r4);
        r3.writeString(this.photo_75);
        r3.writeString(this.photo_130);
        r3.writeString(this.photo_604);
        r3.writeString(this.photo_807);
        r3.writeString(this.photo_1280);
        r3.writeString(this.photo_2560);
        r3.writeByte(this.user_likes ? 1 : 0);
        r3.writeByte(this.can_comment ? 1 : 0);
        r3.writeInt(this.likes);
        r3.writeInt(this.comments);
        r3.writeInt(this.tags);
        r3.writeString(this.access_key);
    }
}
