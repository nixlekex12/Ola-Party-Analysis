package com.huawei.hms.push;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
class b implements Parcelable.Creator<RemoteMessage> {
    public b() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage createFromParcel(Parcel r2) {
        return new RemoteMessage(r2);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ RemoteMessage createFromParcel(Parcel r1) {
        return createFromParcel(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage[] newArray(int r1) {
        return new RemoteMessage[r1];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ RemoteMessage[] newArray(int r1) {
        return newArray(r1);
    }
}
