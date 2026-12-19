package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzayk extends BroadcastReceiver {
    final /* synthetic */ zzayl zza;

    zzayk(zzayl r1) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r1, Intent r2) {
        zzayl.zzc(this.zza);
    }
}
