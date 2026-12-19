package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiCommunity extends VKApiOwner {
    public static Parcelable.Creator<VKApiCommunity> CREATOR;
    public int admin_level;
    public boolean is_admin;
    public int is_closed;
    public boolean is_member;
    public String name;
    public VKPhotoSizes photo;
    public String photo_100;
    public String photo_200;
    public String photo_50;
    public String screen_name;
    public int type;

    static class a implements Parcelable.Creator<VKApiCommunity> {
        a() {
        }

        public VKApiCommunity a(Parcel r2) {
            return new VKApiCommunity(r2);
        }

        public VKApiCommunity[] b(int r1) {
            return new VKApiCommunity[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCommunity createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCommunity[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiCommunity() {
        this.photo = new VKPhotoSizes();
    }

    public VKApiCommunity(Parcel r4) {
        super(r4);
        this.photo = new VKPhotoSizes();
        this.name = r4.readString();
        this.screen_name = r4.readString();
        this.is_closed = r4.readInt();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.is_admin = r0;
        this.admin_level = r4.readInt();
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.is_member = r1;
        this.type = r4.readInt();
        this.photo_50 = r4.readString();
        this.photo_100 = r4.readString();
        this.photo_200 = r4.readString();
        this.photo = (VKPhotoSizes) r4.readParcelable(VKPhotoSizes.class.getClassLoader());
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiCommunity(JSONObject r2) {
        this.photo = new VKPhotoSizes();
        parse(r2);
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public VKApiCommunity parse(JSONObject r6) {
        super.parse(r6);
        this.name = r6.optString("name");
        this.screen_name = r6.optString("screen_name", String.format("club%d", new Object[]{Integer.valueOf(Math.abs(this.id))}));
        this.is_closed = r6.optInt("is_closed");
        this.is_admin = b.b(r6, "is_admin");
        this.admin_level = r6.optInt("admin_level");
        this.is_member = b.b(r6, "is_member");
        String r1 = r6.optString("photo_50", "http://vk.com/images/community_50.gif");
        this.photo_50 = r1;
        if (TextUtils.isEmpty(r1) == true) goto L5;
        this.photo.add(VKApiPhotoSize.create(this.photo_50, 50));
    L5:
        String r2 = r6.optString("photo_100", "http://vk.com/images/community_100.gif");
        this.photo_100 = r2;
        if (TextUtils.isEmpty(r2) == true) goto L8;
        this.photo.add(VKApiPhotoSize.create(this.photo_100, 100));
    L8:
        String r3 = r6.optString("photo_200", null);
        this.photo_200 = r3;
        if (TextUtils.isEmpty(r3) == true) goto L11;
        this.photo.add(VKApiPhotoSize.create(this.photo_200, CrashConfig.DEFAULT_MAX_NO_OF_LINES));
    L11:
        this.photo.sort();
        String r7 = r6.optString("type", "group");
        if ("group".equals(r7) == false) goto L15;
        this.type = 0;
    L20:
        return this;
    L15:
        if ("page".equals(r7) == false) goto L18;
        this.type = 1;
        goto L20
    L18:
        if ("event".equals(r7) == false) goto L20;
        this.type = 2;
        goto L20
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiOwner parse(JSONObject r1) {
        return parse(r1);
    }

    public String toString() {
        return this.name;
    }

    @Override // com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        super.writeToParcel(r2, r3);
        r2.writeString(this.name);
        r2.writeString(this.screen_name);
        r2.writeInt(this.is_closed);
        r2.writeByte(this.is_admin ? 1 : 0);
        r2.writeInt(this.admin_level);
        r2.writeByte(this.is_member ? 1 : 0);
        r2.writeInt(this.type);
        r2.writeString(this.photo_50);
        r2.writeString(this.photo_100);
        r2.writeString(this.photo_200);
        r2.writeParcelable(this.photo, r3);
    }
}
