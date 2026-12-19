package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu implements Parcelable.Creator<TileOverlayOptions> {
    public zzu() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TileOverlayOptions createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        IBinder r6 = null;
        boolean r7 = false;
        float r8 = 0.0f;
        boolean r9 = true;
        float r10 = 0.0f;
    L4:
        if (r12.dataPosition() >= r0) goto L21;
        int r1 = SafeParcelReader.readHeader(r12);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 2) goto L8;
        r6 = SafeParcelReader.readIBinder(r12, r1);
        goto L4
    L8:
        if (r2 != 3) goto L10;
        r7 = SafeParcelReader.readBoolean(r12, r1);
        goto L4
    L10:
        if (r2 != 4) goto L12;
        r8 = SafeParcelReader.readFloat(r12, r1);
        goto L4
    L12:
        if (r2 != 5) goto L14;
        r9 = SafeParcelReader.readBoolean(r12, r1);
        goto L4
    L14:
        if (r2 != 6) goto L15;
        r10 = SafeParcelReader.readFloat(r12, r1);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r12, r1);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r12, r0);
        return new TileOverlayOptions(r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TileOverlayOptions[] newArray(int r1) {
        return new TileOverlayOptions[r1];
    }
}
