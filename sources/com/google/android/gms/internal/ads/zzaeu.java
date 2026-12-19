package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaeu {
    public static final zzaeu zza = null;
    public final long zzb;
    public final long zzc;

    static {
        zza = new zzaeu(0, 0);
    }

    public zzaeu(long r1, long r3) {
        this.zzb = r1;
        this.zzc = r3;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzaeu.class != r8.getClass()) goto L15;
        zzaeu r9 = (zzaeu) r8;
        if (this.zzb != r9.zzb) goto L15;
        if (this.zzc != r9.zzc) goto L15;
        return true;
    }

    public final int hashCode() {
        int r1 = (int) this.zzb;
        return (r1 * 31) + ((int) this.zzc);
    }

    public final String toString() {
        return "[timeUs=" + this.zzb + ", position=" + this.zzc + "]";
    }
}
