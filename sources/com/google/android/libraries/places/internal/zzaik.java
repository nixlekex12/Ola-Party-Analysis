package com.google.android.libraries.places.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaik {
    private static final zzaik zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzaik(0, new int[0], new Object[0], false);
    }

    private zzaik() {
        this(0, new int[8], new Object[8], true);
    }

    private zzaik(int r1, int[] r2, Object[] r3, boolean r4) {
        this.zze = -1;
        this.zzc = r2;
        this.zzd = r3;
        this.zzf = r4;
    }

    public static zzaik zzc() {
        return zza;
    }

    static zzaik zze(zzaik r3, zzaik r4) {
        int r0 = r3.zzb;
        int r1 = r4.zzb;
        int[] r2 = Arrays.copyOf(r3.zzc, 0);
        System.arraycopy(r4.zzc, 0, r2, 0, 0);
        Object[] r5 = Arrays.copyOf(r3.zzd, 0);
        System.arraycopy(r4.zzd, 0, r5, 0, 0);
        return new zzaik(0, r2, r5, true);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if ((r4 instanceof zzaik) == true) goto L11;
        return false;
    L11:
        zzaik r5 = (zzaik) r4;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public final int zza() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L6;
        this.zze = 0;
        return 0;
    L6:
        return r0;
    }

    public final int zzb() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L6;
        this.zze = 0;
        return 0;
    L6:
        return r0;
    }

    final zzaik zzd(zzaik r4) {
        if (r4.equals(zza) == false) goto L5;
        return this;
    L5:
        if (this.zzf == false) goto L9;
        int[] r0 = this.zzc;
        int r1 = r0.length;
        System.arraycopy(r4.zzc, 0, r0, 0, 0);
        System.arraycopy(r4.zzd, 0, this.zzd, 0, 0);
        this.zzb = 0;
        return this;
    L9:
        throw new UnsupportedOperationException();
    }

    public final void zzf() {
        this.zzf = false;
    }

    final void zzg(StringBuilder r1, int r2) {
    }
}
