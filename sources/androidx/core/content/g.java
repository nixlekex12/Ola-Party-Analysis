package androidx.core.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ Intent a(Context r0, BroadcastReceiver r1, IntentFilter r2, String r3, Handler r4, int r5) {
        return r0.registerReceiver(r1, r2, r3, r4, r5);
    }
}
