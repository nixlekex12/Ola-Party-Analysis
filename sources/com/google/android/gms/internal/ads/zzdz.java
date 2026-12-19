package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public interface zzdz {
    public static final ByteBuffer zza = null;

    static {
        zza = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    }

    zzdx zza(zzdx r1) throws zzdy;

    ByteBuffer zzb();

    void zzc();

    void zzd();

    void zze(ByteBuffer r1);

    void zzf();

    boolean zzg();

    boolean zzh();
}
