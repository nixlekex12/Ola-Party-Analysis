package com.google.android.play.core.splitinstall.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zze {
    private final ByteBuffer zza;
    private final long zzb;
    private final long zzc;
    private final long zzd;
    private final ByteBuffer zze;

    /* synthetic */ zze(ByteBuffer r1, long r2, long r4, long r6, ByteBuffer r8, zzd r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r8;
    }

    static /* bridge */ /* synthetic */ long zza(zze r2) {
        return r2.zzb;
    }

    static /* bridge */ /* synthetic */ long zzb(zze r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ long zzc(zze r2) {
        return r2.zzd;
    }

    static /* bridge */ /* synthetic */ ByteBuffer zzd(zze r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ ByteBuffer zze(zze r0) {
        return r0.zza;
    }
}
