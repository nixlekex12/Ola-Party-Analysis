package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiGetMessagesResponse extends VKApiModel {
    public static Parcelable.Creator<VKApiGetMessagesResponse> CREATOR;
    public int count;
    public VKList<VKApiMessage> items;

    static class a implements Parcelable.Creator<VKApiGetMessagesResponse> {
        a() {
        }

        public VKApiGetMessagesResponse a(Parcel r2) {
            return new VKApiGetMessagesResponse(r2);
        }

        public VKApiGetMessagesResponse[] b(int r1) {
            return new VKApiGetMessagesResponse[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiGetMessagesResponse createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiGetMessagesResponse[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiGetMessagesResponse() {
    }

    public VKApiGetMessagesResponse(Parcel r2) {
        this.count = r2.readInt();
        this.items = (VKList) r2.readParcelable(VKList.class.getClassLoader());
    }

    public VKApiGetMessagesResponse(JSONObject r1) {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiGetMessagesResponse parse(JSONObject r3) {
        JSONObject r4 = r3.optJSONObject("response");
        this.count = r4.optInt("count");
        this.items = new VKList(r4.optJSONArray("items"), VKApiMessage.class);
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.count);
        r2.writeParcelable(this.items, r3);
    }
}
