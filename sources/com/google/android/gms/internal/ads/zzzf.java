package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzf {
    public final zzde zza;
    public final int[] zzb;

    public zzzf(zzde r3, int[] r4, int r5) {
        if (r4.length != 0) goto L5;
        zzfk.zzd("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
    L5:
        this.zza = r3;
        this.zzb = r4;
    }
}
