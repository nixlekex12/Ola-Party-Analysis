package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiGetDialogResponse extends VKApiModel {
    public static Parcelable.Creator<VKApiGetDialogResponse> CREATOR;
    public int count;
    public VKList<VKApiDialog> items;
    public int unread_dialogs;

    static class a implements Parcelable.Creator<VKApiGetDialogResponse> {
        a() {
        }

        public VKApiGetDialogResponse a(Parcel r2) {
            return new VKApiGetDialogResponse(r2);
        }

        public VKApiGetDialogResponse[] b(int r1) {
            return new VKApiGetDialogResponse[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiGetDialogResponse createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiGetDialogResponse[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiGetDialogResponse() {
    }

    public VKApiGetDialogResponse(Parcel r2) {
        this.count = r2.readInt();
        this.unread_dialogs = r2.readInt();
        this.items = (VKList) r2.readParcelable(VKList.class.getClassLoader());
    }

    public VKApiGetDialogResponse(JSONObject r1) {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiGetDialogResponse parse(JSONObject r3) {
        JSONObject r4 = r3.optJSONObject("response");
        this.count = r4.optInt("count");
        this.unread_dialogs = r4.optInt("unread_dialogs");
        this.items = new VKList(r4.optJSONArray("items"), VKApiDialog.class);
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.count);
        r2.writeInt(this.unread_dialogs);
        r2.writeParcelable(this.items, r3);
    }
}
