package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class k {
    private static AtomicBoolean a;

    @VisibleForTesting
    static class a extends f {
        a() {
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
            y.g(r1);
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r1) {
        }
    }

    static {
        a = new AtomicBoolean(false);
    }

    static void a(Context r2) {
        if (a.getAndSet(true) == false) goto L5;
        return;
    L5:
        ((Application) r2.getApplicationContext()).registerActivityLifecycleCallbacks(new a());
    }
}
