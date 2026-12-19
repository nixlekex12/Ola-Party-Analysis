package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzaj;
import com.google.android.gms.internal.play_billing.zzak;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzak<MessageType extends zzak<MessageType, BuilderType>, BuilderType extends zzaj<MessageType, BuilderType>> implements zzdf {
    protected int zza;

    public zzak() {
    }

    int zza(zzdp r1) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdf
    public final zzba zzb() {
        int r0 = zze();     // Catch: IOException -> L4
        zzba r1 = zzba.zzb;     // Catch: IOException -> L4
        byte[] r2 = new byte[r0];     // Catch: IOException -> L4
        zzbi r3 = zzbi.zzz(r2, 0, r0);     // Catch: IOException -> L4
        zzr(r3);     // Catch: IOException -> L4
        r3.zzA();     // Catch: IOException -> L4
        return new zzax(r2);
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }

    public final byte[] zzc() {
        int r0 = zze();     // Catch: IOException -> L4
        byte[] r1 = new byte[r0];     // Catch: IOException -> L4
        zzbi r2 = zzbi.zzz(r1, 0, r0);     // Catch: IOException -> L4
        zzr(r2);     // Catch: IOException -> L4
        r2.zzA();     // Catch: IOException -> L4
        return r1;
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
    }
}
