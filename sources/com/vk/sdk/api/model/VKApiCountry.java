package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiCountry extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiCountry> CREATOR;
    public int id;
    public String title;

    static class a implements Parcelable.Creator<VKApiCountry> {
        a() {
        }

        public VKApiCountry a(Parcel r2) {
            return new VKApiCountry(r2);
        }

        public VKApiCountry[] b(int r1) {
            return new VKApiCountry[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCountry createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCountry[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiCountry() {
    }

    public VKApiCountry(Parcel r2) {
        this.id = r2.readInt();
        this.title = r2.readString();
    }

    public VKApiCountry(JSONObject r1) throws JSONException {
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
    public VKApiCountry parse(JSONObject r2) {
        this.id = r2.optInt("id");
        this.title = r2.optString("title");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    public String toString() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeString(this.title);
    }
}
