package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiSchool extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiSchool> CREATOR;
    public int city_id;
    public String clazz;
    public int country_id;
    private String fullName;
    public int id;
    public String name;
    public String speciality;
    public int year_from;
    public int year_graduated;
    public int year_to;

    static class a implements Parcelable.Creator<VKApiSchool> {
        a() {
        }

        public VKApiSchool a(Parcel r2) {
            return new VKApiSchool(r2);
        }

        public VKApiSchool[] b(int r1) {
            return new VKApiSchool[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiSchool createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiSchool[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiSchool() {
    }

    public VKApiSchool(Parcel r2) {
        this.id = r2.readInt();
        this.country_id = r2.readInt();
        this.city_id = r2.readInt();
        this.name = r2.readString();
        this.year_from = r2.readInt();
        this.year_to = r2.readInt();
        this.year_graduated = r2.readInt();
        this.clazz = r2.readString();
        this.speciality = r2.readString();
    }

    public VKApiSchool(JSONObject r1) throws JSONException {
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
    public VKApiSchool parse(JSONObject r2) {
        this.id = r2.optInt("id");
        this.country_id = r2.optInt("country_id");
        this.city_id = r2.optInt("city_id");
        this.name = r2.optString("name");
        this.year_from = r2.optInt("year_from");
        this.year_to = r2.optInt("year_to");
        this.year_graduated = r2.optInt("year_graduated");
        this.clazz = r2.optString("class");
        this.speciality = r2.optString("speciality");
        return this;
    }

    public String toString() {
        if (this.fullName != null) goto L20;
        StringBuilder r0 = new StringBuilder(this.name);
        if (this.year_graduated == 0) goto L8;
        r0.append(" '");
        r0.append(String.format("%02d", new Object[]{Integer.valueOf(this.year_graduated % 100)}));
    L8:
        if (this.year_from == 0) goto L13;
        if (this.year_to == 0) goto L13;
        r0.append(", ");
        r0.append(this.year_from);
        r0.append('-');
        r0.append(this.year_to);
    L13:
        if (TextUtils.isEmpty(this.clazz) == true) goto L16;
        r0.append('(');
        r0.append(this.clazz);
        r0.append(')');
    L16:
        if (TextUtils.isEmpty(this.speciality) == true) goto L18;
        r0.append(", ");
        r0.append(this.speciality);
    L18:
        this.fullName = r0.toString();
    L20:
        return this.fullName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeInt(this.country_id);
        r1.writeInt(this.city_id);
        r1.writeString(this.name);
        r1.writeInt(this.year_from);
        r1.writeInt(this.year_to);
        r1.writeInt(this.year_graduated);
        r1.writeString(this.clazz);
        r1.writeString(this.speciality);
    }
}
