package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfa {
    private long zza;

    public zzcfa() {
    }

    public final long zza(ByteBuffer r9) {
        long r0 = this.zza;
        if (r0 <= 0) goto L21;
        return r0;
    L21:
        ByteBuffer r10 = r9.duplicate();     // Catch: Throwable -> L20
        r10.flip();     // Catch: Throwable -> L20
        Iterator r11 = new zzasp(new zzcez(r10), zzcfc.zzb).zze().iterator();     // Catch: Throwable -> L20
    L6:
        zzasu r1 = null;
        if (r11.hasNext() == false) goto L11;
        zzasr r2 = (zzasr) r11.next();     // Catch: Throwable -> L20
        if ((r2 instanceof zzast) == false) goto L6;
        zzast r3 = (zzast) r2;     // Catch: Throwable -> L20
    L12:
        Iterator r12 = r3.zze().iterator();     // Catch: Throwable -> L20
    L14:
        if (r12.hasNext() == false) goto L18;
        zzasr r4 = (zzasr) r12.next();     // Catch: Throwable -> L20
        if ((r4 instanceof zzasu) == false) goto L14;
        r1 = (zzasu) r4;     // Catch: Throwable -> L20
    L18:
        long r5 = (r1.zzd() * 1000) / r1.zze();     // Catch: Throwable -> L20
        this.zza = r5;     // Catch: Throwable -> L20
        return r5;
    L11:
        r3 = null;
    L20:
        return 0;
    }
}
