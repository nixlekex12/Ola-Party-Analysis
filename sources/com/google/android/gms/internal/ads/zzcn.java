package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcn {
    private final zzaf zza;

    public zzcn() {
        this.zza = new zzaf();
    }

    public final zzcn zza(int r2) {
        this.zza.zza(r2);
        return this;
    }

    public final zzcn zzb(zzcp r4) {
        zzah r5 = zzcp.zza(r4);
        int r0 = 0;
    L4:
        if (r0 >= r5.zzb()) goto L6;
        this.zza.zza(r5.zza(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        return this;
    }

    public final zzcn zzc(int... r4) {
        int r0 = 0;
    L4:
        if (r0 >= 20) goto L6;
        this.zza.zza(r4[r0]);
        r0 = r0 + 1;
        goto L4
    L6:
        return this;
    }

    public final zzcn zzd(int r1, boolean r2) {
        if (r2 == false) goto L4;
        this.zza.zza(r1);
    L4:
        return this;
    }

    public final zzcp zze() {
        return new zzcp(this.zza.zzb(), null);
    }
}
