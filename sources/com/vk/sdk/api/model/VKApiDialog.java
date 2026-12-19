package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiDialog extends VKApiModel implements com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiDialog> CREATOR;
    public VKApiMessage message;
    public int unread;

    static class a implements Parcelable.Creator<VKApiDialog> {
        a() {
        }

        public VKApiDialog a(Parcel r2) {
            return new VKApiDialog(r2);
        }

        public VKApiDialog[] b(int r1) {
            return new VKApiDialog[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiDialog createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiDialog[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiDialog() {
    }

    public VKApiDialog(Parcel r2) {
        this.unread = r2.readInt();
        this.message = (VKApiMessage) r2.readParcelable(VKApiMessage.class.getClassLoader());
    }

    public VKApiDialog(JSONObject r1) throws JSONException {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.a
    public int getId() {
        return this.message.getId();
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiDialog parse(JSONObject r3) throws JSONException {
        this.unread = r3.optInt("unread");
        this.message = new VKApiMessage(r3.optJSONObject(CrashHianalyticsData.MESSAGE));
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.unread);
        r2.writeParcelable(this.message, r3);
    }
}
