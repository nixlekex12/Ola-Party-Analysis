package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {
    private pvs pvs;

    public interface pvs {
        void icD();

        void pvs();
    }

    public HomeWatcherReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r6, Intent r7) {
        if (r7 != null) goto L25;
        return;
    L25:
        String r2 = r7.getAction();     // Catch: Throwable -> L23
        Log.i("HomeReceiver", "onReceive: action: ".concat(String.valueOf(r2)));     // Catch: Throwable -> L23
        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(r2) == false) goto L26;
        String r8 = r7.getStringExtra("reason");     // Catch: Throwable -> L23
        Log.i("HomeReceiver", "reason: ".concat(String.valueOf(r8)));     // Catch: Throwable -> L23
        if ("homekey".equals(r8) == false) goto L14;
        Log.i("HomeReceiver", "homekey");     // Catch: Throwable -> L23
        pvs r9 = this.pvs;     // Catch: Throwable -> L23
        if (r9 == null) goto L27;
        r9.pvs();     // Catch: Throwable -> L23
        return;
    L27:
        return;
    L14:
        if ("recentapps".equals(r8) == false) goto L20;
        Log.i("HomeReceiver", "long press home key or activity switch");     // Catch: Throwable -> L23
        pvs r10 = this.pvs;     // Catch: Throwable -> L23
        if (r10 == null) goto L28;
        r10.icD();     // Catch: Throwable -> L23
        return;
    L28:
        return;
    L20:
        if ("assist".equals(r8) == false) goto L29;
        Log.i("HomeReceiver", "assist");     // Catch: Throwable -> L23
        return;
    L29:
        return;
    L26:
        return;
    L23:
        Ju.pvs("HomeReceiver", "ACTION_CLOSE_SYSTEM_DIALOGS throw");
    }

    public void pvs(pvs r1) {
        this.pvs = r1;
    }
}
