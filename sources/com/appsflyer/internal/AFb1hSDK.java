package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class AFb1hSDK implements Application.ActivityLifecycleCallbacks {

    @NotNull
    private final AFb1sSDK AFInAppEventParameterName;

    @NotNull
    final AFb1iSDK.AFa1xSDK AFInAppEventType;
    private boolean AFKeystoreWrapper;

    @NotNull
    private final Executor valueOf;
    boolean values;

    public static final class AFa1wSDK extends TimerTask {
        private /* synthetic */ Context AFInAppEventParameterName;
        private /* synthetic */ AFb1hSDK AFInAppEventType;

        AFa1wSDK(AFb1hSDK r1, Context r2) {
            this.AFInAppEventType = r1;
            this.AFInAppEventParameterName = r2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            if (AFb1hSDK.AFInAppEventParameterName(this.AFInAppEventType) == true) goto L5;
            return;
        L5:
            if (AFb1hSDK.valueOf(this.AFInAppEventType) == false) goto L15;
            AFb1hSDK r0 = this.AFInAppEventType;
            r0.values = false;
            r0.AFInAppEventType.AFInAppEventType(this.AFInAppEventParameterName);     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            AFLogger.afErrorLog("Listener threw exception! ", e);
            return;
        }
    }

    public AFb1hSDK(@NotNull Executor r2, @NotNull AFb1sSDK r3, @NotNull AFb1iSDK.AFa1xSDK r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        this.valueOf = r2;
        this.AFInAppEventParameterName = r3;
        this.AFInAppEventType = r4;
    }

    private static final void AFInAppEventParameterName(AFb1hSDK r1, Activity r2) {
        Intrinsics.checkNotNullParameter(r1, "");
        Intrinsics.checkNotNullParameter(r2, "");
        AFb1sSDK r3 = r1.AFInAppEventParameterName;
        Intent r4 = r2.getIntent();
        if (r4 != null) goto L5;
    L7:
        Uri r5 = null;
    L8:
        if (r5 != null) goto L10;
        return;
    L10:
        if (r4 == AFb1sSDK.AFInAppEventType) goto L14;
        AFb1sSDK.AFInAppEventType = r4;
        return;
    L14:
        return;
    L5:
        if ("android.intent.action.VIEW".equals(r4.getAction()) == false) goto L7;
        r5 = r4.getData();
        goto L8
    }

    public static final /* synthetic */ boolean AFInAppEventParameterName(AFb1hSDK r0) {
        return r0.values;
    }

    private static final void AFInAppEventType(AFb1hSDK r2, Activity r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        if (r2.values == false) goto L10;
    L8:
        r2.AFKeystoreWrapper = false;
        r2.values = true;
        return;
    L10:
        r2.AFInAppEventType.AFInAppEventParameterName(r3);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        AFLogger.afErrorLog("Listener thrown an exception: ", e, true);
        goto L8
    }

    public static /* synthetic */ void a(AFb1hSDK r0, Activity r1) {
        AFInAppEventParameterName(r0, r1);
    }

    public static /* synthetic */ void b(AFb1hSDK r0, Activity r1) {
        valueOf(r0, r1);
    }

    public static /* synthetic */ void c(AFb1hSDK r0, Activity r1) {
        AFInAppEventType(r0, r1);
    }

    private static final void valueOf(AFb1hSDK r3, Activity r4) {
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        r3.AFKeystoreWrapper = true;
        Context r5 = r4.getApplicationContext();
        com.yy.base.taskexecutor.hook.h r0 = new com.yy.base.taskexecutor.hook.h("\u200bcom.appsflyer.internal.AFb1hSDK", "com.appsflyer.internal.AFb1hSDK#valueOf");     // Catch: Throwable -> L5
        AFa1wSDK r1 = new AFa1wSDK(r3, r5);     // Catch: Throwable -> L5
        AFb1iSDK.AFa1vSDK r6 = AFb1iSDK.AFa1vSDK;     // Catch: Throwable -> L5
        r0.schedule(r1, AFb1iSDK.AFa1vSDK.valueOf());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        AFLogger.afErrorLog("Background task failed with a throwable: ", th);
    }

    public static final /* synthetic */ boolean valueOf(AFb1hSDK r0) {
        return r0.AFKeystoreWrapper;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull final Activity r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.valueOf.execute(new g(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull final Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "");
        this.valueOf.execute(new h(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull final Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "");
        this.valueOf.execute(new i(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "");
    }
}
