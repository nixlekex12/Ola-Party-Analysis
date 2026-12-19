package com.vungle.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RingerModeReceiver extends BroadcastReceiver {

    @Nullable
    private com.vungle.ads.internal.ui.e webClient;

    public RingerModeReceiver() {
    }

    @Nullable
    public final com.vungle.ads.internal.ui.e getWebClient() {
        return this.webClient;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context r4, @Nullable Intent r5) {
        if (r5 != null) goto L29;
        String r0 = null;
    L9:
        if (Intrinsics.c(r0, "android.media.RINGER_MODE_CHANGED") == false) goto L30;
        int r6 = r5.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);     // Catch: Exception -> L5
        o.Companion.d("RingerModeReceiver", "receive ringermode: " + r6);     // Catch: Exception -> L5
        if (r6 == 0) goto L22;
        if (r6 != 1) goto L14;
        com.vungle.ads.internal.ui.e r7 = this.webClient;     // Catch: Exception -> L5
        if (r7 == null) goto L34;
    L21:
        r7.notifySilentModeChange(true);     // Catch: Exception -> L5
        return;
    L34:
        return;
    L14:
        if (r6 != 2) goto L31;
        com.vungle.ads.internal.ui.e r8 = this.webClient;     // Catch: Exception -> L5
        if (r8 == null) goto L32;
        r8.notifySilentModeChange(false);     // Catch: Exception -> L5
        return;
    L32:
        return;
    L31:
        return;
    L22:
        r7 = this.webClient;     // Catch: Exception -> L5
        if (r7 != null) goto L21;
        return;
    L30:
        return;
    L29:
        r0 = r5.getAction();     // Catch: Exception -> L5
    L5:
        e = move-exception;
        String r9 = e.getLocalizedMessage();
        if (r9 == null) goto L37;
        o.Companion.e("RingerModeReceiver", r9);
        return;
    }

    public final void setWebClient(@Nullable com.vungle.ads.internal.ui.e r1) {
        this.webClient = r1;
    }
}
