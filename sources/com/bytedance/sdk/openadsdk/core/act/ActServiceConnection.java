package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.i;

/* JADX INFO: loaded from: classes2.dex */
public class ActServiceConnection extends i {
    private icD mConnectionCallback;

    public ActServiceConnection(icD r1) {
        this.mConnectionCallback = r1;
    }

    @Override // androidx.browser.customtabs.i
    public void onCustomTabsServiceConnected(@NonNull ComponentName r1, @NonNull d r2) {
        icD r3 = this.mConnectionCallback;
        if (r3 == null) goto L6;
        r3.pvs(r2);
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r1) {
        icD r2 = this.mConnectionCallback;
        if (r2 == null) goto L6;
        r2.pvs();
        return;
    }
}
