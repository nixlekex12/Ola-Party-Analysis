package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxr {
    public static final zzxr zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzd = null;
    public final int zzc;
    private final zzgbc zze;
    private int zzf;

    static {
        zza = new zzxr(new zzde[0]);
        zzd = Integer.toString(0, 36);
        zzb = new zzxp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzxr(zzde... r6) {
        this.zze = zzgbc.zzl(r6);
        this.zzc = r6.length;
        int r7 = 0;
    L4:
        if (r7 >= this.zze.size()) goto L13;
        int r0 = r7 + 1;
        int r1 = r0;
    L7:
        if (r1 >= this.zze.size()) goto L12;
        if (((zzde) this.zze.get(r7)).equals(this.zze.get(r1)) == false) goto L11;
        zzfk.zzd("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        r7 = r0;
        goto L4
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzxr.class != r5.getClass()) goto L15;
        zzxr r6 = (zzxr) r5;
        if (this.zzc != r6.zzc) goto L15;
        if (this.zze.equals(r6.zze) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzf;
        if (r0 != 0) goto L6;
        int r1 = this.zze.hashCode();
        this.zzf = r1;
        return r1;
    L6:
        return r0;
    }

    public final int zza(zzde r2) {
        int r3 = this.zze.indexOf(r2);
        if (r3 < 0) goto L5;
        return r3;
    L5:
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzde zzb(int r2) {
        return (zzde) this.zze.get(r2);
    }

    public final zzgbc zzc() {
        zzfxu r0 = new zzxq();
        return zzgbc.zzk(zzgbs.zzb(this.zze, r0));
    }
}
