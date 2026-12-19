package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiChat extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiChat> CREATOR;
    public int admin_id;
    public int id;
    public String title;
    public String type;
    public int[] users;

    static class a implements Parcelable.Creator<VKApiChat> {
        a() {
        }

        public VKApiChat a(Parcel r2) {
            return new VKApiChat(r2);
        }

        public VKApiChat[] b(int r1) {
            return new VKApiChat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiChat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiChat[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiChat() {
    }

    public VKApiChat(Parcel r2) {
        this.id = r2.readInt();
        this.type = r2.readString();
        this.title = r2.readString();
        this.admin_id = r2.readInt();
        this.users = r2.createIntArray();
    }

    public VKApiChat(JSONObject r1) {
        parse(r1);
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
    public VKApiChat parse(JSONObject r4) {
        this.id = r4.optInt("id");
        this.type = r4.optString("type");
        this.title = r4.optString("title");
        this.admin_id = r4.optInt("admin_id");
        JSONArray r5 = r4.optJSONArray("users");
        if (r5 == null) goto L8;
        this.users = new int[r5.length()];
        int r0 = 0;
    L5:
        int[] r1 = this.users;
        if (r0 >= r1.length) goto L8;
        r1[r0] = r5.optInt(r0);
        r0 = r0 + 1;
    L8:
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeString(this.type);
        r1.writeString(this.title);
        r1.writeInt(this.admin_id);
        r1.writeIntArray(this.users);
    }
}
