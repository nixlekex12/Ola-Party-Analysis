package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VkAudioArray extends VKList<VKApiAudio> {
    public static Parcelable.Creator<VkAudioArray> CREATOR;

    static class a implements Parcelable.Creator<VkAudioArray> {
        a() {
        }

        public VkAudioArray a(Parcel r2) {
            return new VkAudioArray(r2);
        }

        public VkAudioArray[] b(int r1) {
            return new VkAudioArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VkAudioArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VkAudioArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VkAudioArray() {
    }

    public VkAudioArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiAudio.class);
        return this;
    }
}
