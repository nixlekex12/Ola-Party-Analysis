package com.google.android.gms.internal.ads;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcl {
    public static final zzcl zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zze = null;
    private static final String zzf = null;
    public final float zzc;
    public final float zzd;
    private final int zzg;

    static {
        zza = new zzcl(1.0f, 1.0f);
        zze = Integer.toString(0, 36);
        zzf = Integer.toString(1, 36);
        zzb = new zzck();
    }

    public zzcl(@FloatRange float r5, @FloatRange float r6) {
        boolean r0 = true;
        if (r5 <= 0.0f) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzd(r3);
        if (r6 > 0.0f) goto L10;
        r0 = false;
    L10:
        zzeq.zzd(r0);
        this.zzc = r5;
        this.zzd = r6;
        this.zzg = Math.round(r5 * 1000.0f);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzcl.class != r5.getClass()) goto L15;
        zzcl r6 = (zzcl) r5;
        if (this.zzc != r6.zzc) goto L15;
        if (this.zzd != r6.zzd) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = Float.floatToRawIntBits(this.zzc) + 527;
        return (r0 * 31) + Float.floatToRawIntBits(this.zzd);
    }

    public final String toString() {
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{Float.valueOf(this.zzc), Float.valueOf(this.zzd)});
    }

    public final long zza(long r3) {
        return r3 * ((long) this.zzg);
    }
}
