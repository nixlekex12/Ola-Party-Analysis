package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzfqa extends BroadcastReceiver {
    zzfqa() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r2, Intent r3) {
        if (r3.getAction() != "android.media.action.HDMI_AUDIO_PLUG") goto L11;
        int r4 = r3.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
        if (r4 != 0) goto L8;
        zzfqb.zzc(1);
        return;
    L8:
        if (r4 != 1) goto L12;
        zzfqb.zzc(2);
        return;
    L12:
        return;
    }
}
