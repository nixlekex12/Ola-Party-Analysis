package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaw implements Parcelable.Creator {
    public zzaw() {
    }

    static void zza(zzav r4, Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, r4.zza, false);
        SafeParcelWriter.writeParcelable(r5, 3, r4.zzb, r6, false);
        SafeParcelWriter.writeString(r5, 4, r4.zzc, false);
        SafeParcelWriter.writeLong(r5, 5, r4.zzd);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r0 = SafeParcelReader.validateObjectHeader(r11);
        String r5 = null;
        zzat r6 = null;
        String r7 = null;
        long r8 = 0;
    L4:
        if (r11.dataPosition() >= r0) goto L18;
        int r1 = SafeParcelReader.readHeader(r11);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 2) goto L8;
        r5 = SafeParcelReader.createString(r11, r1);
        goto L4
    L8:
        if (r2 != 3) goto L10;
        r6 = (zzat) SafeParcelReader.createParcelable(r11, r1, zzat.CREATOR);
        goto L4
    L10:
        if (r2 != 4) goto L12;
        r7 = SafeParcelReader.createString(r11, r1);
        goto L4
    L12:
        if (r2 != 5) goto L13;
        r8 = SafeParcelReader.readLong(r11, r1);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r11, r1);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r11, r0);
        return new zzav(r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzav[r1];
    }
}
