package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public class zzkv {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    protected zzkv(String r2, Class r3, boolean r4) {
        this(r2, r3, r4, true);
    }

    private zzkv(String r1, Class r2, boolean r3, boolean r4) {
        zzms.zzb(r1);
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        System.identityHashCode(this);
        int r5 = 0;
    L4:
        if (r5 >= 5) goto L6;
        r5 = r5 + 1;
        goto L4
    }

    public static zzkv zza(String r2, Class r3) {
        return new zzkv(r2, r3, false, false);
    }

    public final String toString() {
        return getClass().getName() + "/" + this.zza + "[" + this.zzb.getName() + "]";
    }

    public final boolean zzb() {
        return this.zzc;
    }
}
