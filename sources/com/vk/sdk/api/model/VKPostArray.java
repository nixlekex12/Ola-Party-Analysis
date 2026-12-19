package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKPostArray extends VKList<VKApiPost> {
    public static Parcelable.Creator<VKPostArray> CREATOR;

    static class a implements Parcelable.Creator<VKPostArray> {
        a() {
        }

        public VKPostArray a(Parcel r2) {
            return new VKPostArray(r2);
        }

        public VKPostArray[] b(int r1) {
            return new VKPostArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPostArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPostArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKPostArray() {
    }

    public VKPostArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiPost.class);
        return this;
    }
}
