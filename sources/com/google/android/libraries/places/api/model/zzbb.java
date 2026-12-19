package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbb implements Parcelable.Creator {
    zzbb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r5) {
        String r2 = null;
        if (r5.readInt() != 0) goto L5;
        String r1 = r5.readString();
    L7:
        if (r5.readInt() != 0) goto L10;
        r2 = r5.readString();
    L10:
        return new zzbc(r1, r2);
    L5:
        r1 = null;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbc[r1];
    }
}
