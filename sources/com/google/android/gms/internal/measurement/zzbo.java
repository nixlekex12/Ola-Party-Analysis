package com.google.android.gms.internal.measurement;

import android.os.BadParcelableException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo {
    private static final ClassLoader zza = null;

    static {
        zza = zzbo.class.getClassLoader();
    }

    private zzbo() {
    }

    public static Parcelable zza(Parcel r1, Parcelable.Creator r2) {
        if (r1.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r2.createFromParcel(r1);
    }

    public static HashMap zzb(Parcel r1) {
        return r1.readHashMap(zza);
    }

    public static void zzc(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L5;
        return;
    L5:
        StringBuilder r1 = new StringBuilder(56);
        r1.append("Parcel data not fully consumed, unread size: ");
        r1.append(r4);
        throw new BadParcelableException(r1.toString());
    }

    public static void zzd(Parcel r0, boolean r1) {
        r0.writeInt(r1 ? 1 : 0);
    }

    public static void zze(Parcel r2, Parcelable r3) {
        if (r3 != null) goto L6;
        r2.writeInt(0);
        return;
    L6:
        r2.writeInt(1);
        r3.writeToParcel(r2, 0);
    }

    public static void zzf(Parcel r0, IInterface r1) {
        if (r1 != null) goto L6;
        IBinder r2 = null;
    L4:
        r0.writeStrongBinder(r2);
        return;
    L6:
        r2 = r1.asBinder();
        goto L4
    }

    public static boolean zzg(Parcel r0) {
        if (r0.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
