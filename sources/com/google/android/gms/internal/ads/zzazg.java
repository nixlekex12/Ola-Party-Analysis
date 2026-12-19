package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazg extends zzazs {
    public zzazg(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "WfvM4SeNDVyFarUKUVpVTE2MRQkjnaN4GpgwC5lMrmyQkCennlTSSkgCAZvzOVXK", "Kq6mcF8LH4HqXGyg5/DR3VvLtDExNTPXoCRIPhkdOGM=", r11, r12, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        boolean r0 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcI)).booleanValue();
        zzaxk r1 = new zzaxk((String) this.zzf.invoke(null, new Object[]{this.zzb.zzb(), Boolean.valueOf(r0)}));
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzk(r1.zza);     // Catch: Throwable -> L7
        this.zze.zzH(r1.zzb);     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
