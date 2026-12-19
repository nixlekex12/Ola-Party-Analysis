package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class y extends Fragment {
    private a a;

    interface a {
        void onCreate();

        void onResume();

        void onStart();
    }

    @RequiresApi
    static class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        static void registerIn(Activity r1) {
            x.a(r1, new b());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity r1, @Nullable Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@NonNull Activity r1, @Nullable Bundle r2) {
            y.a(r1, Lifecycle.Event.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(@NonNull Activity r2) {
            y.a(r2, Lifecycle.Event.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@NonNull Activity r2) {
            y.a(r2, Lifecycle.Event.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(@NonNull Activity r2) {
            y.a(r2, Lifecycle.Event.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(@NonNull Activity r2) {
            y.a(r2, Lifecycle.Event.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(@NonNull Activity r2) {
            y.a(r2, Lifecycle.Event.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity r1, @NonNull Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity r1) {
        }
    }

    public y() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void a(@NonNull Activity r1, @NonNull Lifecycle.Event r2) {
        if ((r1 instanceof p) == false) goto L7;
        ((p) r1).getLifecycle().h(r2);
        return;
    L7:
        if ((r1 instanceof n) == false) goto L12;
        Lifecycle r3 = ((n) r1).getLifecycle();
        if ((r3 instanceof o) == false) goto L13;
        ((o) r3).h(r2);
        return;
    L13:
        return;
    }

    private void b(@NonNull Lifecycle.Event r3) {
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        a(getActivity(), r3);
        return;
    }

    private void c(a r1) {
        if (r1 == null) goto L5;
        r1.onCreate();
        return;
    }

    private void d(a r1) {
        if (r1 == null) goto L5;
        r1.onResume();
        return;
    }

    private void e(a r1) {
        if (r1 == null) goto L5;
        r1.onStart();
        return;
    }

    static y f(Activity r1) {
        return (y) r1.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
    }

    public static void g(Activity r3) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        b.registerIn(r3);
    L5:
        FragmentManager r4 = r3.getFragmentManager();
        if (r4.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") != null) goto L9;
        r4.beginTransaction().add(new y(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
        r4.executePendingTransactions();
        return;
    }

    void h(a r1) {
        this.a = r1;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle r1) {
        super.onActivityCreated(r1);
        c(this.a);
        b(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        b(Lifecycle.Event.ON_DESTROY);
        this.a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        b(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        d(this.a);
        b(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        e(this.a);
        b(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        b(Lifecycle.Event.ON_STOP);
    }
}
