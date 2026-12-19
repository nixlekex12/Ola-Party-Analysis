package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes10.dex */
final class q extends BroadcastReceiver {
    private final ProxyChangeListener a;

    q(ProxyChangeListener r1) {
        this.a = r1;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if (r3.getAction().equals("android.intent.action.PROXY_CHANGE") == false) goto L6;
        this.a.n(r3);
        return;
    }
}
