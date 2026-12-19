package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiUniversity extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiUniversity> CREATOR;
    public int chair;
    public String chair_name;
    public int city_id;
    public int country_id;
    public String education_form;
    public String education_status;
    public String faculty;
    public String faculty_name;
    private String fullName;
    public int graduation;
    public int id;
    public String name;

    static class a implements Parcelable.Creator<VKApiUniversity> {
        a() {
        }

        public VKApiUniversity a(Parcel r2) {
            return new VKApiUniversity(r2);
        }

        public VKApiUniversity[] b(int r1) {
            return new VKApiUniversity[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUniversity createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUniversity[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiUniversity() {
    }

    public VKApiUniversity(Parcel r2) {
        this.id = r2.readInt();
        this.country_id = r2.readInt();
        this.city_id = r2.readInt();
        this.name = r2.readString();
        this.faculty = r2.readString();
        this.faculty_name = r2.readString();
        this.chair = r2.readInt();
        this.chair_name = r2.readString();
        this.graduation = r2.readInt();
        this.education_form = r2.readString();
        this.education_status = r2.readString();
    }

    public VKApiUniversity(JSONObject r1) throws JSONException {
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
    public VKApiUniversity parse(JSONObject r2) {
        this.id = r2.optInt("id");
        this.country_id = r2.optInt("country_id");
        this.city_id = r2.optInt("city_id");
        this.name = r2.optString("name");
        this.faculty = r2.optString("faculty");
        this.faculty_name = r2.optString("faculty_name");
        this.chair = r2.optInt("chair");
        this.chair_name = r2.optString("chair_name");
        this.graduation = r2.optInt("graduation");
        this.education_form = r2.optString("education_form");
        this.education_status = r2.optString("education_status");
        return this;
    }

    public String toString() {
        if (this.fullName != null) goto L12;
        StringBuilder r0 = new StringBuilder(this.name);
        r0.append(" '");
        r0.append(String.format("%02d", new Object[]{Integer.valueOf(this.graduation % 100)}));
        if (TextUtils.isEmpty(this.faculty_name) == true) goto L8;
        r0.append(", ");
        r0.append(this.faculty_name);
    L8:
        if (TextUtils.isEmpty(this.chair_name) == true) goto L10;
        r0.append(", ");
        r0.append(this.chair_name);
    L10:
        this.fullName = r0.toString();
    L12:
        return this.fullName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeInt(this.country_id);
        r1.writeInt(this.city_id);
        r1.writeString(this.name);
        r1.writeString(this.faculty);
        r1.writeString(this.faculty_name);
        r1.writeInt(this.chair);
        r1.writeString(this.chair_name);
        r1.writeInt(this.graduation);
        r1.writeString(this.education_form);
        r1.writeString(this.education_status);
    }
}
