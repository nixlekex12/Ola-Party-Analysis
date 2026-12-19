package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayq extends zzazs {
    public zzayq(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "d7YRusR2mxxBt1bBYjK2gXVvJl/MfqFw2IiZZVeFOFqksQBErGXLOKgf56kYtWpK", "q4VBjxb/Ij/RcUKEcmQK+TpC64QFNLpq6sfIawaWN1g=", r11, r12, 49);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzf(zzavc.zzc);
        boolean r0 = ((Boolean) this.zzf.invoke(null, new Object[]{this.zzb.zzb()})).booleanValue();     // Catch: InvocationTargetException -> L9
        zzatp r1 = this.zze;     // Catch: InvocationTargetException -> L9
        if (r0 == false) goto L6;
        zzavc r2 = zzavc.zzb;     // Catch: InvocationTargetException -> L9
    L7:
        r1.zzf(r2);     // Catch: InvocationTargetException -> L9
        return;
    L6:
        r2 = zzavc.zza;     // Catch: InvocationTargetException -> L9
    L9:
        e = move-exception;
        if ((e.getTargetException() instanceof Settings.SettingNotFoundException) == false) goto L13;
        return;
    L13:
        throw e;
    }
}
