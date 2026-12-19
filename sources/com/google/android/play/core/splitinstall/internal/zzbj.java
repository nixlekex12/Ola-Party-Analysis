package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class zzbj {
    private final Object zza;
    private final Field zzb;
    private final Class zzc;

    zzbj(Object r1, Field r2, Class r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final Object zzc() {
        return this.zzc.cast(this.zzb.get(this.zza));
    L4:
        e = move-exception;
        throw new zzbl(String.format("Failed to get value of field %s of type %s on object of type %s", new Object[]{this.zzb.getName(), this.zza.getClass().getName(), this.zzc.getName()}), e);
    }

    protected final Field zzd() {
        return this.zzb;
    }

    public final void zze(Object r5) {
        this.zzb.set(this.zza, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new zzbl(String.format("Failed to set value of field %s of type %s on object of type %s", new Object[]{this.zzb.getName(), this.zza.getClass().getName(), this.zzc.getName()}), e);
    }
}
