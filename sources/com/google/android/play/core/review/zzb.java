package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzb implements Parcelable.Creator {
    zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        PendingIntent r0 = (PendingIntent) r3.readParcelable(ReviewInfo.class.getClassLoader());
        if (r3.readInt() == 0) goto L5;
        boolean r4 = true;
    L7:
        return new zza(r0, r4);
    L5:
        r4 = false;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new ReviewInfo[r1];
    }
}
