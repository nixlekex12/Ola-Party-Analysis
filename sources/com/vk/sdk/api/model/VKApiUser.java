package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiUser extends VKApiOwner {
    public static Parcelable.Creator<VKApiUser> CREATOR;
    public static final String FIELDS_DEFAULT = null;
    public String first_name;
    private String full_name;
    public String last_name;
    public boolean online;
    public boolean online_mobile;
    public VKPhotoSizes photo;
    public String photo_100;
    public String photo_200;
    public String photo_200_orig;
    public String photo_400_orig;
    public String photo_50;
    public String photo_big;
    public String photo_max;
    public String photo_max_orig;

    static class a implements Parcelable.Creator<VKApiUser> {
        a() {
        }

        public VKApiUser a(Parcel r2) {
            return new VKApiUser(r2);
        }

        public VKApiUser[] b(int r1) {
            return new VKApiUser[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUser createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUser[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        FIELDS_DEFAULT = TextUtils.join(",", new String[]{"online", "online_mobile", "photo_50", "photo_100", "photo_200"});
        CREATOR = new a();
    }

    public VKApiUser() {
        this.first_name = "DELETED";
        this.last_name = "DELETED";
        this.photo_50 = "http://vk.com/images/camera_c.gif";
        this.photo_100 = "http://vk.com/images/camera_b.gif";
        this.photo_200 = "http://vk.com/images/camera_a.gif";
        this.photo_200_orig = "http://vk.com/images/camera_a.gif";
        this.photo_400_orig = "";
        this.photo_max = "http://vk.com/images/camera_b.gif";
        this.photo_max_orig = "http://vk.com/images/camera_a.gif";
        this.photo_big = "";
        this.photo = new VKPhotoSizes();
    }

    public VKApiUser(Parcel r4) {
        super(r4);
        this.first_name = "DELETED";
        this.last_name = "DELETED";
        this.photo_50 = "http://vk.com/images/camera_c.gif";
        this.photo_100 = "http://vk.com/images/camera_b.gif";
        this.photo_200 = "http://vk.com/images/camera_a.gif";
        this.photo_200_orig = "http://vk.com/images/camera_a.gif";
        this.photo_400_orig = "";
        this.photo_max = "http://vk.com/images/camera_b.gif";
        this.photo_max_orig = "http://vk.com/images/camera_a.gif";
        this.photo_big = "";
        this.photo = new VKPhotoSizes();
        this.first_name = r4.readString();
        this.last_name = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.online = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.online_mobile = r1;
        this.photo_50 = r4.readString();
        this.photo_100 = r4.readString();
        this.photo_200 = r4.readString();
        this.photo = (VKPhotoSizes) r4.readParcelable(VKPhotoSizes.class.getClassLoader());
        this.full_name = r4.readString();
        this.photo_400_orig = r4.readString();
        this.photo_max = r4.readString();
        this.photo_max_orig = r4.readString();
        this.photo_big = r4.readString();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiUser(JSONObject r4) throws JSONException {
        this.first_name = "DELETED";
        this.last_name = "DELETED";
        this.photo_50 = "http://vk.com/images/camera_c.gif";
        this.photo_100 = "http://vk.com/images/camera_b.gif";
        this.photo_200 = "http://vk.com/images/camera_a.gif";
        this.photo_200_orig = "http://vk.com/images/camera_a.gif";
        this.photo_400_orig = "";
        this.photo_max = "http://vk.com/images/camera_b.gif";
        this.photo_max_orig = "http://vk.com/images/camera_a.gif";
        this.photo_big = "";
        this.photo = new VKPhotoSizes();
        parse(r4);
    }

    protected String addSquarePhoto(String r2, int r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.photo.add(VKApiPhotoSize.create(r2, r3));
    L5:
        return r2;
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiOwner parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public VKApiUser parse(JSONObject r3) {
        super.parse(r3);
        this.first_name = r3.optString("first_name", this.first_name);
        this.last_name = r3.optString("last_name", this.last_name);
        this.online = b.b(r3, "online");
        this.online_mobile = b.b(r3, "online_mobile");
        this.photo_50 = addSquarePhoto(r3.optString("photo_50", this.photo_50), 50);
        this.photo_100 = addSquarePhoto(r3.optString("photo_100", this.photo_100), 100);
        this.photo_200 = addSquarePhoto(r3.optString("photo_200", this.photo_200), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.photo_400_orig = r3.optString("photo_400_orig", this.photo_400_orig);
        this.photo_max = r3.optString("photo_max", this.photo_max);
        this.photo_max_orig = r3.optString("photo_max_orig", this.photo_max_orig);
        this.photo_big = r3.optString("photo_big", this.photo_big);
        this.photo.sort();
        return this;
    }

    public String toString() {
        if (this.full_name != null) goto L6;
        this.full_name = this.first_name + ' ' + this.last_name;
    L6:
        return this.full_name;
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        super.writeToParcel(r2, r3);
        r2.writeString(this.first_name);
        r2.writeString(this.last_name);
        r2.writeByte(this.online ? 1 : 0);
        r2.writeByte(this.online_mobile ? 1 : 0);
        r2.writeString(this.photo_50);
        r2.writeString(this.photo_100);
        r2.writeString(this.photo_200);
        r2.writeParcelable(this.photo, r3);
        r2.writeString(this.full_name);
        r2.writeString(this.photo_400_orig);
        r2.writeString(this.photo_max);
        r2.writeString(this.photo_max_orig);
        r2.writeString(this.photo_big);
    }
}
