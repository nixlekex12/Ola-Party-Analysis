package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class zzc {
    private static final ClassLoader zzd = null;

    static {
        zzd = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static void writeBoolean(Parcel r0, boolean r1) {
        r0.writeInt(r1 ? 1 : 0);
    }

    public static <T extends Parcelable> T zza(Parcel r1, Parcelable.Creator<T> r2) {
        if (r1.readInt() != 0) goto L7;
        return null;
    L7:
        return r2.createFromParcel(r1);
    }

    public static void zza(Parcel r0, IInterface r1) {
        if (r1 != null) goto L6;
        IBinder r2 = null;
    L4:
        r0.writeStrongBinder(r2);
        return;
    L6:
        r2 = r1.asBinder();
        goto L4
    }

    public static void zza(Parcel r2, Parcelable r3) {
        if (r3 != null) goto L6;
        r2.writeInt(0);
        return;
    L6:
        r2.writeInt(1);
        r3.writeToParcel(r2, 0);
    }

    public static boolean zza(Parcel r0) {
        if (r0.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static ArrayList zzb(Parcel r1) {
        return r1.readArrayList(zzd);
    }

    public static void zzb(Parcel r1, Parcelable r2) {
        if (r2 != null) goto L5;
        r1.writeInt(0);
        return;
    L5:
        r1.writeInt(1);
        r2.writeToParcel(r1, 1);
    }
}
