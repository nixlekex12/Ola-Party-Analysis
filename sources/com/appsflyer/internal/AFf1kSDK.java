package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1kSDK {
    private final List<AFf1pSDK> AFKeystoreWrapper;

    public AFf1kSDK() {
        this.AFKeystoreWrapper = new ArrayList();
    }

    @NonNull
    public final synchronized AFf1pSDK[] AFInAppEventParameterName() {
        monitor-enter(this);
        AFf1pSDK[] r0 = (AFf1pSDK[]) this.AFKeystoreWrapper.toArray(new AFf1pSDK[0]);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void valueOf(Context r4, Runnable r5, AFb1bSDK r6) {
        Intent r0 = new Intent("com.appsflyer.referrer.INSTALL_PROVIDER");
        List<ResolveInfo> r7 = r4.getPackageManager().queryIntentContentProviders(r0, 0);
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == true) goto L26;
        ArrayList r1 = new ArrayList();
        Iterator<ResolveInfo> r8 = r7.iterator();
    L9:
        if (r8.hasNext() == false) goto L15;
        ProviderInfo r2 = r8.next().providerInfo;
        if (r2 != null) goto L12;
        AFLogger.afWarnLog("[Preinstall]: com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
        goto L9
    L12:
        r1.add(new AFf1mSDK(r2, r5, r6));
        goto L9
    L15:
        if (r1.isEmpty() == true) goto L25;
        this.AFKeystoreWrapper.addAll(r1);
        StringBuilder r9 = new StringBuilder("[Preinstall]: Detected ");
        r9.append(r1.size());
        r9.append(" valid preinstall provider(s)");
        AFLogger.afDebugLog(r9.toString());
        return;
    L25:
        return;
    }

    public final synchronized void valueOf(AFf1pSDK r2) {
        monitor-enter(this);
        this.AFKeystoreWrapper.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
