package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjz extends zzgii {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final zzgjx zzd;

    /* synthetic */ zzgjz(int r1, int r2, int r3, zzgjx r4, zzgjy r5) {
        this.zza = r1;
        this.zzb = 12;
        this.zzc = 16;
        this.zzd = r4;
    }

    public static zzgjw zzc() {
        return new zzgjw(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgjz) == true) goto L5;
        return false;
    L5:
        zzgjz r5 = (zzgjz) r4;
        if (r5.zza == this.zza) goto L8;
    L11:
        return false;
    L8:
        if (r5.zzd != this.zzd) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgjz.class, Integer.valueOf(this.zza), 12, 16, this.zzd});
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", 12-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzd == zzgjx.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzgjx zzd() {
        return this.zzd;
    }
}
