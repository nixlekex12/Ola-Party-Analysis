package com.duowan.sword.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a implements Application.ActivityLifecycleCallbacks {

    @NotNull
    private final f a;
    private int b;

    public a(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "foregroundManager");
        this.a = r2;
    }

    private final boolean a() {
        if (this.b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if (this.a.h() != r2) goto L6;
        this.a.m(null);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this.a.m(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if (a() == true) goto L5;
        this.a.j(r2);
        this.b = 0;
    L5:
        this.b++;
        this.a.l(a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this.b--;
        if (a() == true) goto L5;
        this.a.i(r2);
        this.b = 0;
    L5:
        this.a.l(a());
    }
}
