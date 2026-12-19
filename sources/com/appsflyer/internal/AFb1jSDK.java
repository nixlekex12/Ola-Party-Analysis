package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1jSDK implements AFb1iSDK {

    @Nullable
    private AFb1hSDK AFInAppEventParameterName;

    @NotNull
    private final Executor AFKeystoreWrapper;

    @NotNull
    private final AFb1sSDK values;

    public AFb1jSDK(@NotNull Executor r2, @NotNull AFb1sSDK r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        this.AFKeystoreWrapper = r2;
        this.values = r3;
    }

    @Override // com.appsflyer.internal.AFb1iSDK
    public final boolean AFInAppEventParameterName() {
        if (this.AFInAppEventParameterName == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.appsflyer.internal.AFb1iSDK
    public final void AFInAppEventType(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        AFb1hSDK r0 = this.AFInAppEventParameterName;
        if (r0 == null) goto L8;
        AFb1iSDK.AFa1xSDK r1 = r0.AFInAppEventType;
        if (r1 == null) goto L9;
        r1.AFInAppEventType(r2);
        return;
    L9:
        return;
    }

    @Override // com.appsflyer.internal.AFb1iSDK
    public final void valueOf(@NotNull Context r5, @NotNull AFb1iSDK.AFa1xSDK r6) {
        Intrinsics.checkNotNullParameter(r5, "");
        Intrinsics.checkNotNullParameter(r6, "");
        Intrinsics.checkNotNullParameter(r5, "");
        if (this.AFInAppEventParameterName == null) goto L9;
        Context r0 = r5.getApplicationContext();
        if (r0 == null) goto L8;
        ((Application) r0).unregisterActivityLifecycleCallbacks(this.AFInAppEventParameterName);
        goto L9
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    L9:
        this.AFInAppEventParameterName = null;
        AFb1hSDK r1 = new AFb1hSDK(this.AFKeystoreWrapper, this.values, r6);
        this.AFInAppEventParameterName = r1;
        if ((r5 instanceof Activity) == false) goto L12;
        r1.onActivityResumed((Activity) r5);
    L12:
        Context r7 = r5.getApplicationContext();
        if (r7 == null) goto L17;
        ((Application) r7).registerActivityLifecycleCallbacks(this.AFInAppEventParameterName);
        return;
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }
}
