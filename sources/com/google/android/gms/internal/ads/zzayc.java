package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes3.dex */
final class zzayc implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzaye zzb;

    zzayc(zzaye r1, int r2, boolean r3) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r0 = this.zza;
        zzaye r1 = this.zzb;
        if (r0 > 0) goto L27;
    L29:
        PackageInfo r2 = r1.zza.getPackageManager().getPackageInfo(r1.zza.getPackageName(), 0);     // Catch: Throwable -> L8
        Context r3 = r1.zza;     // Catch: Throwable -> L8
        zzaus r4 = zzfrm.zza(r3, r3.getPackageName(), Integer.toString(r2.versionCode));     // Catch: Throwable -> L8
    L9:
        zzaye.zzm(this.zzb, r4);
        if (this.zza >= 4) goto L31;
        if (r4 != null) goto L14;
    L24:
        this.zzb.zzo(this.zza + 1, true);
        return;
    L14:
        if (r4.zzar() == false) goto L24;
        if (r4.zzi().equals("0000000000000000000000000000000000000000000000000000000000000000") == true) goto L24;
        if (r4.zzas() == false) goto L24;
        if (r4.zzg().zze() == false) goto L24;
        if (r4.zzg().zza() == (-2)) goto L24;
        return;
    L31:
        return;
    L8:
        r4 = null;
        goto L9
    L27:
        Thread.sleep(r0 * 1000);     // Catch: InterruptedException -> L26
        goto L29
    }
}
