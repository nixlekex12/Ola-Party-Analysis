package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKUsersArray extends VKList<VKApiUserFull> {
    public static Parcelable.Creator<VKUsersArray> CREATOR;

    static class a implements Parcelable.Creator<VKUsersArray> {
        a() {
        }

        public VKUsersArray a(Parcel r2) {
            return new VKUsersArray(r2);
        }

        public VKUsersArray[] b(int r1) {
            return new VKUsersArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKUsersArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKUsersArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKUsersArray() {
    }

    public VKUsersArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiUserFull.class);
        return this;
    }
}
