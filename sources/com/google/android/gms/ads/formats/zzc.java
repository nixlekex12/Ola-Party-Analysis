package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc implements Parcelable.Creator {
    public zzc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r7) {
        int r0 = SafeParcelReader.validateObjectHeader(r7);
        IBinder r1 = null;
        boolean r2 = false;
    L4:
        if (r7.dataPosition() >= r0) goto L12;
        int r3 = SafeParcelReader.readHeader(r7);
        int r4 = SafeParcelReader.getFieldId(r3);
        if (r4 != 1) goto L8;
        r2 = SafeParcelReader.readBoolean(r7, r3);
        goto L4
    L8:
        if (r4 != 2) goto L9;
        r1 = SafeParcelReader.readIBinder(r7, r3);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r7, r3);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r7, r0);
        return new AdManagerAdViewOptions(r2, r1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AdManagerAdViewOptions[r1];
    }
}
