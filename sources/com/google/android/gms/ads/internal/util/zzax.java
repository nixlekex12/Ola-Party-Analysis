package com.google.android.gms.ads.internal.util;

import android.app.AlertDialog;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzax implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ boolean zzd;

    zzax(zzay r1, Context r2, String r3, boolean r4, boolean r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r0 = zzt.zzK(this.zza);
        r0.setMessage(this.zzb);
        if (this.zzc == false) goto L5;
        String r1 = "Error";
    L6:
        r0.setTitle(r1);
        if (this.zzd == false) goto L9;
        r0.setNeutralButton("Dismiss", null);
    L10:
        r0.create().show();
        return;
    L9:
        r0.setPositiveButton("Learn More", new zzaw(this));
        r0.setNegativeButton("Dismiss", null);
        goto L10
    L5:
        r1 = "Info";
        goto L6
    }
}
