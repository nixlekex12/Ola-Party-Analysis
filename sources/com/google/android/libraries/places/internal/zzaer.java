package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzaeq;
import com.google.android.libraries.places.internal.zzaer;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaer<MessageType extends zzaer<MessageType, BuilderType>, BuilderType extends zzaeq<MessageType, BuilderType>> implements zzahh {
    protected int zza;

    public zzaer() {
    }

    int zzr(zzahs r1) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahh
    public final zzafe zzs() {
        int r0 = zzv();     // Catch: IOException -> L4
        zzafe r1 = zzafe.zzb;     // Catch: IOException -> L4
        byte[] r2 = new byte[r0];     // Catch: IOException -> L4
        zzafm r3 = zzafm.zzz(r2, 0, r0);     // Catch: IOException -> L4
        zzK(r3);     // Catch: IOException -> L4
        r3.zzA();     // Catch: IOException -> L4
        return new zzafb(r2);
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }
}
