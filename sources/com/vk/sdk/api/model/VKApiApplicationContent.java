package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiApplicationContent extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiApplicationContent> CREATOR;
    public int id;
    public String name;
    public VKPhotoSizes photo;
    public String photo_130;
    public String photo_604;

    static class a implements Parcelable.Creator<VKApiApplicationContent> {
        a() {
        }

        public VKApiApplicationContent a(Parcel r2) {
            return new VKApiApplicationContent(r2);
        }

        public VKApiApplicationContent[] b(int r1) {
            return new VKApiApplicationContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiApplicationContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiApplicationContent[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiApplicationContent() {
        this.photo = new VKPhotoSizes();
    }

    public VKApiApplicationContent(Parcel r2) {
        this.photo = new VKPhotoSizes();
        this.id = r2.readInt();
        this.name = r2.readString();
        this.photo_130 = r2.readString();
        this.photo_604 = r2.readString();
        this.photo = (VKPhotoSizes) r2.readParcelable(VKPhotoSizes.class.getClassLoader());
    }

    public VKApiApplicationContent(JSONObject r2) {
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
        return "app";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiApplicationContent parse(JSONObject r4) {
        this.id = r4.optInt("id");
        this.name = r4.optString("name");
        String r0 = r4.optString("photo_130");
        this.photo_130 = r0;
        if (TextUtils.isEmpty(r0) == true) goto L5;
        this.photo.add(VKApiPhotoSize.create(this.photo_130, 130));
    L5:
        String r5 = r4.optString("photo_604");
        this.photo_604 = r5;
        if (TextUtils.isEmpty(r5) == true) goto L8;
        this.photo.add(VKApiPhotoSize.create(this.photo_604, 604));
    L8:
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        throw new UnsupportedOperationException("Attaching app info is not supported by VK.com API");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.id);
        r2.writeString(this.name);
        r2.writeString(this.photo_130);
        r2.writeString(this.photo_604);
        r2.writeParcelable(this.photo, r3);
    }
}
