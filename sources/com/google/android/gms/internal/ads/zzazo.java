package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazo extends zzazs {
    public zzazo(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "5HcA415u1KU8m2yVlDZBhQQK+0IFNRmmWPxuAq0DnfPzSdJ/uWlnYMD1kKfkH6cZ", "u7Ufq5yuXkEXg69T8jpWuOOX55Q9g2DSVI1gtbNUvY8=", r11, r12, 48);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzaa(zzavc.zzc);
        boolean r0 = ((Boolean) this.zzf.invoke(null, new Object[]{this.zzb.zzb()})).booleanValue();
        zzatp r1 = this.zze;
        monitor-enter(r1);
        if (r0 == false) goto L7;
        zzatp r2 = this.zze;     // Catch: Throwable -> L10
        zzavc r3 = zzavc.zzb;     // Catch: Throwable -> L10
    L6:
        r2.zzaa(r3);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L7:
        r2 = this.zze;     // Catch: Throwable -> L10
        r3 = zzavc.zza;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
