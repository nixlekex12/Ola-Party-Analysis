package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiDocument extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiDocument> CREATOR;
    public String access_key;
    public long date;
    public String ext;
    public int id;
    private boolean mIsGif;
    private boolean mIsImage;
    public int owner_id;
    public VKPhotoSizes photo;
    public String photo_100;
    public String photo_130;
    public long size;
    public String title;
    public String url;

    static class a implements Parcelable.Creator<VKApiDocument> {
        a() {
        }

        public VKApiDocument a(Parcel r2) {
            return new VKApiDocument(r2);
        }

        public VKApiDocument[] b(int r1) {
            return new VKApiDocument[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiDocument createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiDocument[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiDocument() {
        this.photo = new VKPhotoSizes();
        this.date = 0;
    }

    public VKApiDocument(Parcel r4) {
        this.photo = new VKPhotoSizes();
        this.date = 0;
        this.id = r4.readInt();
        this.owner_id = r4.readInt();
        this.title = r4.readString();
        this.size = r4.readLong();
        this.ext = r4.readString();
        this.url = r4.readString();
        this.date = r4.readLong();
        this.photo_100 = r4.readString();
        this.photo_130 = r4.readString();
        this.photo = (VKPhotoSizes) r4.readParcelable(VKPhotoSizes.class.getClassLoader());
        this.access_key = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.mIsImage = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.mIsGif = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiDocument(JSONObject r3) throws JSONException {
        this.photo = new VKPhotoSizes();
        this.date = 0;
        parse(r3);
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
        return "doc";
    }

    public boolean isGif() {
        if (this.mIsGif == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        this.mIsGif = r0;
        return r0;
    L5:
        if ("gif".equals(this.ext) == true) goto L8;
        r0 = false;
        goto L9
    }

    public boolean isImage() {
        if (this.mIsImage == false) goto L5;
    L14:
        boolean r0 = true;
    L15:
        this.mIsImage = r0;
        return r0;
    L5:
        if ("jpg".equals(this.ext) == true) goto L14;
        if ("jpeg".equals(this.ext) == true) goto L14;
        if ("png".equals(this.ext) == true) goto L14;
        if ("bmp".equals(this.ext) == true) goto L14;
        r0 = false;
        goto L15
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiDocument parse(JSONObject r5) {
        this.id = r5.optInt("id");
        this.owner_id = r5.optInt("owner_id");
        this.title = r5.optString("title");
        this.size = r5.optLong("size");
        this.ext = r5.optString("ext");
        this.url = r5.optString(RemoteMessageConst.Notification.URL);
        this.access_key = r5.optString("access_key");
        this.date = r5.optLong("date", 0) * 1000;
        String r0 = r5.optString("photo_100");
        this.photo_100 = r0;
        if (TextUtils.isEmpty(r0) == true) goto L5;
        this.photo.add(VKApiPhotoSize.create(this.photo_100, 100, 75));
    L5:
        String r6 = r5.optString("photo_130");
        this.photo_130 = r6;
        if (TextUtils.isEmpty(r6) == true) goto L8;
        this.photo.add(VKApiPhotoSize.create(this.photo_130, 130, 100));
    L8:
        this.photo.sort();
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("doc");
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
        r3.writeString(this.title);
        r3.writeLong(this.size);
        r3.writeString(this.ext);
        r3.writeString(this.url);
        r3.writeLong(this.date);
        r3.writeString(this.photo_100);
        r3.writeString(this.photo_130);
        r3.writeParcelable(this.photo, r4);
        r3.writeString(this.access_key);
        r3.writeByte(this.mIsImage ? 1 : 0);
        r3.writeByte(this.mIsGif ? 1 : 0);
    }
}
