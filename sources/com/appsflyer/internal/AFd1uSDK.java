package com.appsflyer.internal;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1uSDK extends TimerTask {
    private final Thread AFInAppEventParameterName;

    public AFd1uSDK(Thread r1) {
        this.AFInAppEventParameterName = r1;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.AFInAppEventParameterName.interrupt();
    }
}
