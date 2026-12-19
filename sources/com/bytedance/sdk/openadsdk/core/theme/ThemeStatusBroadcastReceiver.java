package com.bytedance.sdk.openadsdk.core.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<Object> pvs;

    public ThemeStatusBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.getIntExtra("theme_status_change", 0);
        WeakReference<Object> r4 = this.pvs;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.get() == null) goto L12;
        this.pvs.get();
        return;
    }
}
