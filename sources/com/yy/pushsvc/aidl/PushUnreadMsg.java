package com.yy.pushsvc.aidl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes10.dex */
public class PushUnreadMsg implements Parcelable {
    public static final Parcelable.Creator<PushUnreadMsg> CREATOR = null;
    public String jsonString;
    public String type;

    static {
        CREATOR = new AnonymousClass1();
    }

    public PushUnreadMsg(Parcel r2) {
        this.type = r2.readString();
        this.jsonString = r2.readString();
    }

    public PushUnreadMsg(String r1, String r2) {
        this.type = r1;
        this.jsonString = r2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel r2) {
        this.type = r2.readString();
        this.jsonString = r2.readString();
    }

    public String toString() {
        return "PushUnreadMsg{type='" + this.type + "', jsonString='" + this.jsonString + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.type);
        r1.writeString(this.jsonString);
    }
}
