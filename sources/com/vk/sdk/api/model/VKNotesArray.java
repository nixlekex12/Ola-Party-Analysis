package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKNotesArray extends VKList<VKApiNote> {
    public static Parcelable.Creator<VKNotesArray> CREATOR;

    static class a implements Parcelable.Creator<VKNotesArray> {
        a() {
        }

        public VKNotesArray a(Parcel r2) {
            return new VKNotesArray(r2);
        }

        public VKNotesArray[] b(int r1) {
            return new VKNotesArray[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKNotesArray createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKNotesArray[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKNotesArray() {
    }

    public VKNotesArray(Parcel r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiNote.class);
        return this;
    }
}
