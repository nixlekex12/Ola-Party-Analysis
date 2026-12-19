package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKPhotoArray extends VKList<VKApiPhoto> {
    public static Parcelable.Creator<VKPhotoArray> CREATOR;

    static class a implements Parcelable.Creator<VKPhotoArray> {
        a() {
        }

        public VKPhotoArray a(Parcel r2) {
            return new VKPhotoArray(r2);
        }

        public VKPhotoArray[] b(int r1) {
            return new VKPhotoArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPhotoArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPhotoArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKPhotoArray() {
    }

    public VKPhotoArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiPhoto.class);
        return this;
    }
}
