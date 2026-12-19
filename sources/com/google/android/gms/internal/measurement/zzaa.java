package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa {
    private String zza;
    private final long zzb;
    private final Map zzc;

    public zzaa(String r1, long r2, Map r4) {
        this.zza = r1;
        this.zzb = r2;
        HashMap r3 = new HashMap();
        this.zzc = r3;
        if (r4 == null) goto L6;
        r3.putAll(r4);
        return;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzb();
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof zzaa) == true) goto L8;
        return false;
    L8:
        zzaa r8 = (zzaa) r7;
        if (this.zzb == r8.zzb) goto L12;
        return false;
    L12:
        if (this.zza.equals(r8.zza) == true) goto L15;
        return false;
    L15:
        return this.zzc.equals(r8.zzc);
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode();
        long r1 = this.zzb;
        return (((r0 * 31) + ((int) (r1 ^ (r1 >>> 32)))) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.zza + "', timestamp=" + this.zzb + ", params=" + this.zzc.toString() + "}";
    }

    public final long zza() {
        return this.zzb;
    }

    public final zzaa zzb() {
        return new zzaa(this.zza, this.zzb, new HashMap(this.zzc));
    }

    public final Object zzc(String r2) {
        if (this.zzc.containsKey(r2) == true) goto L5;
        return null;
    L5:
        return this.zzc.get(r2);
    }

    public final String zzd() {
        return this.zza;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final void zzf(String r1) {
        this.zza = r1;
    }

    public final void zzg(String r2, Object r3) {
        if (r3 != null) goto L5;
        this.zzc.remove(r2);
        return;
    L5:
        this.zzc.put(r2, r3);
    }
}
