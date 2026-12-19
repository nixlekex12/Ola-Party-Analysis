package com.hgrouter.lifecycle;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.MainThread;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface i {

    public static final class a {
        public static int a(@NotNull i r0) {
            return 50;
        }
    }

    int getPriority();

    @NotNull
    String name();

    @MainThread
    void onAppCreateInner(@NotNull Application r1);

    @MainThread
    void onAppDestroyInner();

    @MainThread
    void onAppStartupDelay10sInner();

    @MainThread
    void onAppStartupDelay1sInner();

    @MainThread
    void onAppStartupDelay3sInner();

    @MainThread
    void onAppStartupDelay5sInner();

    @MainThread
    void onAppStartupInner();

    @MainThread
    void onBeforeMainActivityCreateInner(@NotNull Activity r1);

    @MainThread
    void onForegroundChanged(boolean r1);

    @MainThread
    void onMainActivityCreateInner(@NotNull Activity r1);
}
