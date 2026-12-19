package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
final class g {
    protected static final Class<?> a = null;
    protected static final Field b = null;
    protected static final Field c = null;
    protected static final Method d = null;
    protected static final Method e = null;
    protected static final Method f = null;
    private static final Handler g = null;

    class a implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ Object b;

        a(d r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.a;
            r0.a = this.b;
        }
    }

    class b implements Runnable {
        final /* synthetic */ Application a;
        final /* synthetic */ d b;

        b(Application r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.unregisterActivityLifecycleCallbacks(this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ Object b;

        c(Object r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Method r0 = g.d;     // Catch: Throwable -> L7 RuntimeException -> L9
            if (r0 == null) goto L5;
            r0.invoke(this.a, new Object[]{this.b, Boolean.FALSE, "AppCompat recreation"});     // Catch: Throwable -> L7 RuntimeException -> L9
        L19:
            return;
        L5:
            g.e.invoke(this.a, new Object[]{this.b, Boolean.FALSE});     // Catch: Throwable -> L7 RuntimeException -> L9
        L9:
            e = move-exception;
            if (e.getClass() == RuntimeException.class) goto L13;
            return;
        L13:
            if (e.getMessage() != null) goto L15;
            return;
        L15:
            if (e.getMessage().startsWith("Unable to stop") == false) goto L25;
            throw e;
        L25:
            return;
        L7:
            th = move-exception;
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {
        Object a;
        private Activity b;
        private final int c;
        private boolean d;
        private boolean f;
        private boolean g;

        d(@NonNull Activity r1) {
            this.b = r1;
            this.c = r1.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if (this.b != r2) goto L6;
            this.b = null;
            this.f = true;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r3) {
            if (this.f == true) goto L5;
            return;
        L5:
            if (this.g == false) goto L7;
            return;
        L7:
            if (this.d == false) goto L9;
            return;
        L9:
            if (g.h(this.a, this.c, r3) == false) goto L15;
            this.g = true;
            this.a = null;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r2) {
            if (this.b != r2) goto L6;
            this.d = true;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r1) {
        }
    }

    static {
        g = new Handler(Looper.getMainLooper());
        Class<?> r0 = a();
        a = r0;
        b = b();
        c = f();
        d = d(r0);
        e = c(r0);
        f = e(r0);
    }

    private static Class<?> a() {
        return Class.forName("android.app.ActivityThread");
    L4:
        return null;
    }

    private static Field b() {
        Field r0 = Activity.class.getDeclaredField("mMainThread");     // Catch: Throwable -> L4
        r0.setAccessible(true);     // Catch: Throwable -> L4
        return r0;
    L4:
        return null;
    }

    private static Method c(Class<?> r5) {
        if (r5 != null) goto L8;
        return null;
    L8:
        Method r6 = r5.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE});     // Catch: Throwable -> L7
        r6.setAccessible(true);     // Catch: Throwable -> L7
        return r6;
    L7:
        return null;
    }

    private static Method d(Class<?> r6) {
        if (r6 != null) goto L8;
        return null;
    L8:
        Method r7 = r6.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE, String.class});     // Catch: Throwable -> L7
        r7.setAccessible(true);     // Catch: Throwable -> L7
        return r7;
    L7:
        return null;
    }

    private static Method e(Class<?> r7) {
        if (g() == false) goto L8;
        if (r7 == null) goto L8;
        Class<?> r5 = Boolean.TYPE;     // Catch: Throwable -> L9
        Method r8 = r7.getDeclaredMethod("requestRelaunchActivity", new Class[]{IBinder.class, List.class, List.class, Integer.TYPE, r5, Configuration.class, Configuration.class, r5, r5});     // Catch: Throwable -> L9
        r8.setAccessible(true);     // Catch: Throwable -> L9
        return r8;
    L8:
        return null;
    }

    private static Field f() {
        Field r0 = Activity.class.getDeclaredField("mToken");     // Catch: Throwable -> L4
        r0.setAccessible(true);     // Catch: Throwable -> L4
        return r0;
    L4:
        return null;
    }

    private static boolean g() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 != 26) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 27) goto L8;
        return false;
    }

    protected static boolean h(Object r2, int r3, Activity r4) {
        Object r1 = c.get(r4);     // Catch: Throwable -> L12
        if (r1 == r2) goto L6;
    L11:
        return false;
    L6:
        if (r4.hashCode() != r3) goto L11;
        Object r5 = b.get(r4);     // Catch: Throwable -> L12
        g.postAtFrontOfQueue(new c(r5, r1));     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        Log.e("ActivityRecreator", "Exception while fetching field values", th);
        return false;
    }

    static boolean i(@NonNull Activity r10) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        r10.recreate();
        return true;
    L7:
        if (g() == false) goto L12;
        if (f != null) goto L12;
        return false;
    L12:
        if (e == null) goto L14;
    L33:
        Object r0 = c.get(r10);     // Catch: Throwable -> L32
        if (r0 != null) goto L19;
        return false;
    L19:
        Object r3 = b.get(r10);     // Catch: Throwable -> L32
        if (r3 != null) goto L22;
        return false;
    L22:
        Application r4 = r10.getApplication();     // Catch: Throwable -> L32
        d r5 = new d(r10);     // Catch: Throwable -> L32
        r4.registerActivityLifecycleCallbacks(r5);     // Catch: Throwable -> L32
        Handler r6 = g;     // Catch: Throwable -> L32
        r6.post(new a(r5, r0));     // Catch: Throwable -> L32
    L29:
        th = move-exception;
        g.post(new b(r4, r5));     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L24:
        if (g() == false) goto L26;
        Method r11 = f;     // Catch: Throwable -> L29
        Boolean r9 = Boolean.FALSE;     // Catch: Throwable -> L29
        r11.invoke(r3, new Object[]{r0, null, null, 0, r9, null, null, r9, r9});     // Catch: Throwable -> L29
    L27:
        r6.post(new b(r4, r5));     // Catch: Throwable -> L32
        return true;
    L26:
        r10.recreate();     // Catch: Throwable -> L29
    L32:
        return false;
    L14:
        if (d != null) goto L33;
        return false;
    }
}
