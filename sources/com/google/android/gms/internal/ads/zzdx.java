package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdx {
    public static final zzdx zza = null;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    static {
        zza = new zzdx(-1, -1, -1);
    }

    public zzdx(int r1, int r2, int r3) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        if (zzgd.zzK(r3) == false) goto L5;
        int r4 = zzgd.zzm(r3, r2);
    L6:
        this.zze = r4;
        return;
    L5:
        r4 = -1;
        goto L6
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzdx) == true) goto L8;
        return false;
    L8:
        zzdx r6 = (zzdx) r5;
        if (this.zzb == r6.zzb) goto L11;
    L15:
        return false;
    L11:
        if (this.zzc != r6.zzc) goto L15;
        if (this.zzd != r6.zzd) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.zzb + ", channelCount=" + this.zzc + ", encoding=" + this.zzd + "]";
    }
}
