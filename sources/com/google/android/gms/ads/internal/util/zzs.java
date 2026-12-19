package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class zzs extends BroadcastReceiver {
    final /* synthetic */ zzt zza;

    /* synthetic */ zzs(zzt r1, zzr r2) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r2, Intent r3) {
        if ("android.intent.action.USER_PRESENT".equals(r3.getAction()) == false) goto L8;
        zzt r4 = this.zza;
        boolean r5 = true;
    L5:
        zzt.zze(r4, r5);
        return;
    L8:
        if ("android.intent.action.SCREEN_OFF".equals(r3.getAction()) == false) goto L10;
        r4 = this.zza;
        r5 = false;
        goto L5
    }
}
