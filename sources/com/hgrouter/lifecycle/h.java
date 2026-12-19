package com.hgrouter.lifecycle;

import android.app.Activity;
import android.app.Application;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements i {

    @JvmField
    @NotNull
    public final String TAG;
    private volatile boolean isOnAppCreateCalled;
    private volatile boolean isOnAppDestroyCalled;
    private volatile boolean isOnAppStartupCalled;
    private volatile boolean isOnAppStartupDelay10sCalled;
    private volatile boolean isOnAppStartupDelay1sCalled;
    private volatile boolean isOnAppStartupDelay3sCalled;
    private volatile boolean isOnAppStartupDelay5sCalled;
    private volatile boolean isOnBeforeMainActivityCreateCalled;
    private volatile boolean isOnMainActivityCreateCalled;

    public h() {
        this.TAG = name();
    }

    @Override // com.hgrouter.lifecycle.i
    public int getPriority() {
        return i.a.a(this);
    }

    public void onAppCreate(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "application");
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppCreateInner(@NotNull Application r3) {
        Intrinsics.checkNotNullParameter(r3, "application");
        if (this.isOnAppCreateCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppCreate has run", new Object[0]);
        return;
    L6:
        this.isOnAppCreateCalled = true;
        onAppCreate(r3);
    }

    public void onAppDestroy() {
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppDestroyInner() {
        if (this.isOnAppDestroyCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppDestroy has run", new Object[0]);
        return;
    L6:
        this.isOnAppDestroyCalled = true;
        onAppDestroy();
    }

    public void onAppStartup() {
    }

    public void onAppStartupDelay10s() {
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppStartupDelay10sInner() {
        if (this.isOnAppStartupDelay10sCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppStartupDelay10s has run", new Object[0]);
        return;
    L6:
        this.isOnAppStartupDelay10sCalled = true;
        onAppStartupDelay10s();
    }

    public void onAppStartupDelay1s() {
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppStartupDelay1sInner() {
        if (this.isOnAppStartupDelay1sCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppStartupDelay1s has run", new Object[0]);
        return;
    L6:
        this.isOnAppStartupDelay1sCalled = true;
        onAppStartupDelay1s();
    }

    public void onAppStartupDelay3s() {
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppStartupDelay3sInner() {
        if (this.isOnAppStartupDelay3sCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppStartupDelay3s has run", new Object[0]);
        return;
    L6:
        this.isOnAppStartupDelay3sCalled = true;
        onAppStartupDelay3s();
    }

    public void onAppStartupDelay5s() {
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppStartupDelay5sInner() {
        if (this.isOnAppStartupDelay5sCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppStartupDelay5s has run", new Object[0]);
        return;
    L6:
        this.isOnAppStartupDelay5sCalled = true;
        onAppStartupDelay5s();
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onAppStartupInner() {
        if (this.isOnAppStartupCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onAppStartup has run", new Object[0]);
        return;
    L6:
        this.isOnAppStartupCalled = true;
        onAppStartup();
    }

    public void onBeforeMainActivityCreate(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onBeforeMainActivityCreateInner(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        if (this.isOnBeforeMainActivityCreateCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onBeforeMainActivityCreate has run", new Object[0]);
        return;
    L6:
        this.isOnBeforeMainActivityCreateCalled = true;
        onBeforeMainActivityCreate(r3);
    }

    @Override // com.hgrouter.lifecycle.i
    public void onForegroundChanged(boolean r1) {
    }

    public void onMainActivityCreate(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // com.hgrouter.lifecycle.i
    public final void onMainActivityCreateInner(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        if (this.isOnMainActivityCreateCalled == false) goto L6;
        com.yy.base.a.q(this.TAG, name() + " onMainActivityCreate has run", new Object[0]);
        return;
    L6:
        this.isOnMainActivityCreateCalled = true;
        onMainActivityCreate(r3);
    }
}
