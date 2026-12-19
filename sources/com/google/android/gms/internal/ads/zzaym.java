package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: loaded from: classes3.dex */
final class zzaym implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzayn zza;

    zzaym(zzayn r1) {
        this.zza = r1;
    }

    public final void onOpActiveChanged(String r5, int r6, String r7, boolean r8) {
        zzayn r9 = this.zza;
        long r10 = System.currentTimeMillis();
        if (r8 == false) goto L8;
        zzayn.zzg(r9, r10);
        zzayn r11 = this.zza;
        boolean r12 = true;
    L5:
        zzayn.zzf(r11, r12);
        return;
    L8:
        if (zzayn.zza(r9) <= 0) goto L12;
        zzayn r13 = this.zza;
        if (r10 < zzayn.zza(r13)) goto L12;
        zzayn.zze(r13, r10 - zzayn.zza(r13));
    L12:
        r11 = this.zza;
        r12 = false;
        goto L5
    }
}
