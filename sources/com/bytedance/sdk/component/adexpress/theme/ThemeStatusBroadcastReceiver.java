package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<pvs> pvs;

    public ThemeStatusBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.getIntExtra("theme_status_change", 0);
        WeakReference<pvs> r5 = this.pvs;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.get() == null) goto L12;
        this.pvs.get().pvs(r4);
        return;
    }

    public void pvs(pvs r2) {
        this.pvs = new WeakReference(r2);
    }
}
