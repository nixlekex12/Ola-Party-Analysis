package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtk {
    public static final zzgtk zza = null;
    private final Map zzb;

    static {
        zza = new zzgti().zza();
    }

    /* synthetic */ zzgtk(Map r1, zzgtj r2) {
        this.zzb = r1;
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof zzgtk) == true) goto L7;
        return false;
    L7:
        return this.zzb.equals(((zzgtk) r2).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final Map zza() {
        return this.zzb;
    }
}
