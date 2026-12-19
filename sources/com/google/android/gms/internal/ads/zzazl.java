package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazl extends zzazs {
    public zzazl(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "6JHAw9/xzu8LcH4q9f7Udi9sTntehS9dfukXhX8DEHhp54WYBhd6ZhWkqnOAMGmY", "bFK3lRg0oaTUwYDrSsMiLa/j4LG9nRlI5KKEyt63x08=", r11, r12, 51);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        zzatp r0 = this.zze;
        monitor-enter(r0);
        zzaxz r2 = new zzaxz((String) this.zzf.invoke(null, new Object[0]));     // Catch: Throwable -> L7
        this.zze.zzq(r2.zza.longValue());     // Catch: Throwable -> L7
        this.zze.zzr(r2.zzb.longValue());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
