package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazh extends zzazs {
    public zzazh(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "0njjbCFUq6vJ1UgnErUI7KEtLgZLN7V9IJ5yZ3QtzXmjMaTjzKInpeDNakYTgh0P", "C8NIMy/t/HZjKrbJt0Xe/Cv+czK1jvEhHHQsIVfXSJE=", r11, r12, 73);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        boolean r0 = ((Boolean) this.zzf.invoke(null, new Object[]{this.zzb.zzb()})).booleanValue();     // Catch: InvocationTargetException -> L8
        zzatp r1 = this.zze;     // Catch: InvocationTargetException -> L8
        if (r0 == false) goto L5;
        zzavc r2 = zzavc.zzb;     // Catch: InvocationTargetException -> L8
    L6:
        r1.zzI(r2);     // Catch: InvocationTargetException -> L8
        return;
    L5:
        r2 = zzavc.zza;     // Catch: InvocationTargetException -> L8
    L8:
        this.zze.zzI(zzavc.zzc);
    }
}
