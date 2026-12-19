package com.tencent.tcr.sdk.plugin.manager;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Observable;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Observable {
    public static final /* synthetic */ int e = 0;
    public volatile WeakReference<Activity> a;
    public final Application.ActivityLifecycleCallbacks b;
    public volatile Application c;
    public volatile boolean d;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.manager.a$a, reason: collision with other inner class name */
    public class C0624a implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ a a;

        public C0624a(a r1) {
            this.a = r1;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity r2, @Nullable Bundle r3) {
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityCreated:" + r2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity r3) {
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityDestroyed:" + r3);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity r3) {
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityPaused:" + r3);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity r3) {
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityResumed:" + r3);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity r2, @NonNull Bundle r3) {
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivitySaveInstanceState:" + r2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity r4) {
            a r0 = this.a;
            if (r0.a != null) goto L5;
            Activity r1 = null;
        L6:
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityStarted() monitoredActivity=" + r1 + " activity=" + r4);
            if (r1 != r4) goto L10;
            com.tencent.component.utils.d.g("ActivityMonitor", "mIsForeground=true");
            this.a.d = true;
            a.a(this.a);
            this.a.notifyObservers(0);
            g.e.a.a("foreground_chg", 0L);
            return;
        L10:
            return;
        L5:
            r1 = r0.a.get();
            goto L6
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity r4) {
            a r0 = this.a;
            if (r0.a != null) goto L5;
            Activity r1 = null;
        L6:
            com.tencent.component.utils.d.a("ActivityMonitor", "onActivityStopped() monitoredActivity=" + r1 + " activity=" + r4);
            if (r1 != r4) goto L10;
            com.tencent.component.utils.d.g("ActivityMonitor", "mIsForeground=false");
            this.a.d = false;
            a.b(this.a);
            this.a.notifyObservers(1);
            g.e.a.a("foreground_chg", 1L);
            return;
        L10:
            return;
        L5:
            r1 = r0.a.get();
            goto L6
        }
    }

    public static final class b {
        public static final a a = null;

        static {
            a = new a();
        }
    }

    public a() {
        this.b = new C0624a(this);
        this.d = true;
    }

    public static /* synthetic */ void a(a r0) {
        r0.setChanged();
    }

    public static /* synthetic */ void b(a r0) {
        r0.setChanged();
    }
}
