package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzaaw implements zzcu {
    private final zzdr zza;

    public zzaaw(zzdr r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcu
    public final zzcv zza(Context r13, zzt r14, zzw r15, zzdt r16, Executor r17, List r18, long r19) throws zzdq {
        Constructor<?> r0 = Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(new Class[]{zzdr.class});     // Catch: Exception -> L8
        Object[] r1 = new Object[1];     // Catch: Exception -> L8
        r1[0] = this.zza;     // Catch: Exception -> L6
        return ((zzcu) r0.newInstance(r1)).zza(r13, r14, r15, r16, r17, r18, 0);
    L6:
        e = e;
    L11:
        if ((e instanceof zzdq) == false) goto L14;
        throw ((zzdq) e);
    L14:
        throw new zzdq(e, -9223372036854775807L);
    L8:
        e = e;
        goto L11
    }
}
