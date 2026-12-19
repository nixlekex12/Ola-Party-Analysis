package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VkVideoArray extends VKList<VKApiVideo> {
    public static Parcelable.Creator<VkVideoArray> CREATOR;

    static class a implements Parcelable.Creator<VkVideoArray> {
        a() {
        }

        public VkVideoArray a(Parcel r2) {
            return new VkVideoArray(r2);
        }

        public VkVideoArray[] b(int r1) {
            return new VkVideoArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VkVideoArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VkVideoArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VkVideoArray() {
    }

    public VkVideoArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiVideo.class);
        return this;
    }
}
