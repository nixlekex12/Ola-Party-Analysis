package com.google.android.gms.internal.base;

import android.os.BadParcelableException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zac {
    private static final ClassLoader zaa = null;

    static {
        zaa = zac.class.getClassLoader();
    }

    private zac() {
    }

    public static Parcelable zaa(Parcel r1, Parcelable.Creator r2) {
        if (r1.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r2.createFromParcel(r1);
    }

    public static void zab(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r4);
    }

    public static void zac(Parcel r0, boolean r1) {
        r0.writeInt(r1 ? 1 : 0);
    }

    public static void zad(Parcel r2, Parcelable r3) {
        if (r3 != null) goto L6;
        r2.writeInt(0);
        return;
    L6:
        r2.writeInt(1);
        r3.writeToParcel(r2, 0);
    }

    public static void zae(Parcel r0, IInterface r1) {
        if (r1 != null) goto L6;
        IBinder r2 = null;
    L4:
        r0.writeStrongBinder(r2);
        return;
    L6:
        r2 = r1.asBinder();
        goto L4
    }
}
