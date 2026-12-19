package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapo {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private String zze;

    public zzapo(int r4, int r5, int r6) {
        if (r4 == Integer.MIN_VALUE) goto L5;
        String r7 = r4 + "/";
    L6:
        this.zza = r7;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = Integer.MIN_VALUE;
        this.zze = "";
        return;
    L5:
        r7 = "";
        goto L6
    }

    private final void zzd() {
        if (this.zzd == Integer.MIN_VALUE) goto L6;
        return;
    L6:
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    public final int zza() {
        zzd();
        return this.zzd;
    }

    public final String zzb() {
        zzd();
        return this.zze;
    }

    public final void zzc() {
        int r0 = this.zzd;
        if (r0 != Integer.MIN_VALUE) goto L5;
        int r1 = this.zzb;
    L6:
        this.zzd = r1;
        this.zze = this.zza + r1;
        return;
    L5:
        r1 = r0 + this.zzc;
        goto L6
    }
}
