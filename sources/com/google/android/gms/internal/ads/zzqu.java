package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqu extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzan zzc;

    public zzqu(int r3, zzan r4, boolean r5) {
        super("AudioTrack write failed: " + r3);
        this.zzb = r5;
        this.zza = r3;
        this.zzc = r4;
    }
}
