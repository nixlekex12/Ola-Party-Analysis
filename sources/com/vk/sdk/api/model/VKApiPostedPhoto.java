package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPostedPhoto extends VKApiPhoto {
    public static Parcelable.Creator<VKApiPostedPhoto> CREATOR;

    static class a implements Parcelable.Creator<VKApiPostedPhoto> {
        a() {
        }

        public VKApiPostedPhoto a(Parcel r2) {
            return new VKApiPostedPhoto(r2);
        }

        public VKApiPostedPhoto[] b(int r1) {
            return new VKApiPostedPhoto[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPostedPhoto createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPostedPhoto[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPostedPhoto() {
    }

    public VKApiPostedPhoto(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiPhoto, com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public String getType() {
        return "posted_photo";
    }

    @Override // com.vk.sdk.api.model.VKApiPhoto, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiPhoto, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiPhoto parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiPhoto, com.vk.sdk.api.model.VKApiModel
    public VKApiPostedPhoto parse(JSONObject r1) {
        super.parse(r1);
        return this;
    }
}
