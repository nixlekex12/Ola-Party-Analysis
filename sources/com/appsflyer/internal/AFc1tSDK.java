package com.appsflyer.internal;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public class AFc1tSDK implements AFc1uSDK, AFc1vSDK, AFd1vSDK {
    private final AFb1uSDK AFInAppEventParameterName;
    private final AFe1pSDK AFInAppEventType;
    private final AFe1vSDK AFKeystoreWrapper;
    private final AFe1uSDK AFLogger;

    @Nullable
    private AFd1aSDK afDebugLog;

    @Nullable
    private AFf1wSDK afErrorLog;
    private final AFc1nSDK afInfoLog;
    private final AFd1xSDK afRDLog;
    private final Object valueOf;
    private final AFb1dSDK values;

    public AFc1tSDK() {
    }

    public AFc1tSDK(AFe1vSDK r2, AFb1dSDK r3, AFe1pSDK r4, AFb1uSDK r5, AFc1nSDK r6, AFe1uSDK r7, AFd1xSDK r8) {
        this.valueOf = new Object();
        this.AFKeystoreWrapper = r2;
        this.values = r3;
        this.AFInAppEventType = r4;
        this.AFInAppEventParameterName = r5;
        this.afInfoLog = r6;
        this.AFLogger = r7;
        this.afRDLog = r8;
        r8.AFKeystoreWrapper.add(this);
    }

    private void valueOf(AFd1aSDK r2, AFe1zSDK r3) {
        Object r0 = this.valueOf;
        monitor-enter(r0);
        this.afDebugLog = r2;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r3 == null) goto L14;
        r3.onRemoteConfigUpdateFinished(r2);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Nullable
    public AFf1wSDK AFInAppEventParameterName() {
        Object r0 = this.valueOf;
        monitor-enter(r0);
        AFf1wSDK r1 = this.afErrorLog;     // Catch: Throwable -> L7
        this.afErrorLog = null;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public void AFInAppEventParameterName(AFd1wSDK<?> r3) {
        if ((r3 instanceof AFd1bSDK) == false) goto L12;
        AFd1bSDK r4 = (AFd1bSDK) r3;
        Object r1 = this.valueOf;
        monitor-enter(r1);
        this.afErrorLog = null;     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        valueOf(AFd1aSDK.AFKeystoreWrapper, r4.afInfoLog);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void AFInAppEventParameterName(AFe1zSDK r11) {
        AFd1bSDK r9 = new AFd1bSDK(this.AFKeystoreWrapper, this.values, this.AFInAppEventType, this.AFInAppEventParameterName, this.afInfoLog, this.AFLogger, "v1", r11);
        AFd1xSDK r12 = this.afRDLog;
        r12.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r12, r9));
    }

    @Nullable
    public AFf1zSDK valueOf() {
        return this.AFInAppEventParameterName.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public void valueOf(AFd1wSDK<?> r1) {
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public void valueOf(AFd1wSDK<?> r3, AFc1bSDK r4) {
        if ((r3 instanceof AFd1bSDK) == false) goto L21;
        AFd1bSDK r5 = (AFd1bSDK) r3;
        AFd1aSDK r6 = r5.afRDLog;
        if (r6 != null) goto L8;
        AFLogger.afWarnLog("CFG: update RC returned null result, something went wrong!");
        r6 = AFd1aSDK.AFKeystoreWrapper;
    L8:
        if (r6 == AFd1aSDK.valueOf) goto L17;
        AFf1wSDK r0 = r5.afDebugLog;
        Object r1 = this.valueOf;
        monitor-enter(r1);
        this.afErrorLog = r0;     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L17:
        valueOf(r6, r5.afInfoLog);
        return;
    }
}
