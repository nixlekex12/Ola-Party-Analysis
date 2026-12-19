package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzahy implements Parcelable.Creator {
    zzahy() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel r4) {
        String r1 = r4.readString();
        r1.getClass();
        String r2 = r4.readString();
        String[] r5 = r4.createStringArray();
        r5.getClass();
        return new zzahz(r1, r2, zzgbc.zzl(r5));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzahz[r1];
    }
}
