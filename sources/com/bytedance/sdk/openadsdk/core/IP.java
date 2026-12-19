package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: loaded from: classes2.dex */
public class IP {
    private boolean icD;
    private final com.bytedance.sdk.openadsdk.utils.pvs pvs;

    private static class pvs {
        private static final IP pvs = null;

        static {
            pvs = new IP();
        }

        static /* synthetic */ IP pvs() {
            return pvs;
        }
    }

    public IP() {
        this.pvs = new com.bytedance.sdk.openadsdk.utils.pvs();
    }

    public static IP pvs() {
        return pvs.pvs();
    }

    public boolean Jd() {
        return this.pvs.pvs();
    }

    public com.bytedance.sdk.openadsdk.utils.pvs NB() {
        return this.pvs;
    }

    public void icD() {
        Context r0 = mnm.pvs();     // Catch: Throwable -> L11
        if ((r0 instanceof Application) == false) goto L6;
        ((Application) r0).registerActivityLifecycleCallbacks(this.pvs);     // Catch: Throwable -> L11
        this.icD = true;     // Catch: Throwable -> L11
        return;
    L6:
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.getApplicationContext() == null) goto L16;
        ((Application) r0.getApplicationContext()).registerActivityLifecycleCallbacks(this.pvs);     // Catch: Throwable -> L11
        this.icD = true;     // Catch: Throwable -> L11
        return;
    L16:
        return;
    L11:
        th = move-exception;
        ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
    }

    public boolean pvs(boolean r2) {
        return this.pvs.pvs(r2);
    }

    public boolean vG() {
        return this.icD;
    }
}
