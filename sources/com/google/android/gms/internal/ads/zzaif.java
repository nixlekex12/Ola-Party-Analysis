package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class zzaif implements Parcelable.Creator {
    zzaif() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        ArrayList r0 = new ArrayList();
        r3.readList(r0, zzaii.class.getClassLoader());
        return new zzaij(r0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzaij[r1];
    }
}
