package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPlace extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiPlace> CREATOR;
    public String address;
    public int checkins;
    public int city_id;
    public int country_id;
    public long created;
    public int id;
    public double latitude;
    public double longitude;
    public String title;
    public long updated;

    static class a implements Parcelable.Creator<VKApiPlace> {
        a() {
        }

        public VKApiPlace a(Parcel r2) {
            return new VKApiPlace(r2);
        }

        public VKApiPlace[] b(int r1) {
            return new VKApiPlace[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPlace createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPlace[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPlace() {
    }

    public VKApiPlace(Parcel r3) {
        this.id = r3.readInt();
        this.title = r3.readString();
        this.latitude = r3.readDouble();
        this.longitude = r3.readDouble();
        this.created = r3.readLong();
        this.checkins = r3.readInt();
        this.updated = r3.readLong();
        this.country_id = r3.readInt();
        this.city_id = r3.readInt();
        this.address = r3.readString();
    }

    public VKApiPlace(JSONObject r1) throws JSONException {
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
    public VKApiPlace parse(JSONObject r3) {
        this.id = r3.optInt("id");
        this.title = r3.optString("title");
        this.latitude = r3.optDouble("latitude");
        this.longitude = r3.optDouble("longitude");
        this.created = r3.optLong("created");
        this.checkins = r3.optInt("checkins");
        this.updated = r3.optLong("updated");
        this.country_id = r3.optInt("country");
        this.city_id = r3.optInt("city");
        this.address = r3.optString("address");
        return this;
    }

    public String toString() {
        return this.address;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeString(this.title);
        r3.writeDouble(this.latitude);
        r3.writeDouble(this.longitude);
        r3.writeLong(this.created);
        r3.writeInt(this.checkins);
        r3.writeLong(this.updated);
        r3.writeInt(this.country_id);
        r3.writeInt(this.city_id);
        r3.writeString(this.address);
    }
}
