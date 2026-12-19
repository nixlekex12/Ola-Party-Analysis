package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKDocsArray extends VKList<VKApiDocument> {
    public static Parcelable.Creator<VKDocsArray> CREATOR;

    static class a implements Parcelable.Creator<VKDocsArray> {
        a() {
        }

        public VKDocsArray a(Parcel r2) {
            return new VKDocsArray(r2);
        }

        public VKDocsArray[] b(int r1) {
            return new VKDocsArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKDocsArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKDocsArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKDocsArray() {
    }

    public VKDocsArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiDocument.class);
        return this;
    }
}
