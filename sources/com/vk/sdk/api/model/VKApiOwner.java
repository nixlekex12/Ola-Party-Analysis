package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiOwner extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiOwner> CREATOR;
    public int id;

    static class a implements Parcelable.Creator<VKApiOwner> {
        a() {
        }

        public VKApiOwner a(Parcel r2) {
            return new VKApiOwner(r2);
        }

        public VKApiOwner[] b(int r1) {
            return new VKApiOwner[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiOwner createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiOwner[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiOwner() {
    }

    public VKApiOwner(int r1) {
        this.id = r1;
    }

    public VKApiOwner(Parcel r1) {
        this.id = r1.readInt();
    }

    public VKApiOwner(JSONObject r1) throws JSONException {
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
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiOwner parse(JSONObject r2) {
        this.fields = r2;
        this.id = r2.optInt("id");
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
    }
}
