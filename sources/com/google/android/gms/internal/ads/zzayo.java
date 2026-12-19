package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayo extends zzazs {
    private final Activity zzi;
    private final View zzj;

    public zzayo(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, View r14, Activity r15) {
        super(r8, "GC4CZUnPsyUcm5NrWw7C8gSktjb/gtBCDrSKBLlqImuOnQy7zHyo6XlIzkH3EMVH", "Kx8fghNUQq+sA+EfmK6qh0KjuKvw753ECuaCFV8szVM=", r11, r12, 62);
        this.zzj = r14;
        this.zzi = r15;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzj != null) goto L5;
        return;
    L5:
        boolean r0 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcC)).booleanValue();
        Object[] r1 = (Object[]) this.zzf.invoke(null, new Object[]{this.zzj, this.zzi, Boolean.valueOf(r0)});
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzc(((Long) r1[0]).longValue());     // Catch: Throwable -> L12
        this.zze.zze(((Long) r1[1]).longValue());     // Catch: Throwable -> L12
        if (r0 == false) goto L10;
        this.zze.zzd((String) r1[2]);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r2);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
