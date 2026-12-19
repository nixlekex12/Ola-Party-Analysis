package com.yy.base.activity;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import com.yy.base.f;
import com.yy.base.h;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ActivityLifecycleImpl implements Application.ActivityLifecycleCallbacks {
    private boolean a;
    private boolean b;
    private Activity c;
    private int d;
    private int f;
    private String g;
    private boolean h;
    private List<e> i;
    private List<c> j;
    private List<d> k;
    private List<Activity> l;

    public static final enum Lifecycle extends Enum<Lifecycle> {
        private static final /* synthetic */ Lifecycle[] $VALUES = null;
        public static final Lifecycle CREATE = null;
        public static final Lifecycle DESTROY = null;
        public static final Lifecycle PAUSE = null;
        public static final Lifecycle RESUME = null;
        public static final Lifecycle START = null;
        public static final Lifecycle STOP = null;

        static {
            Lifecycle r0 = new Lifecycle("CREATE", 0);
            CREATE = r0;
            Lifecycle r1 = new Lifecycle("START", 1);
            START = r1;
            Lifecycle r3 = new Lifecycle("RESUME", 2);
            RESUME = r3;
            Lifecycle r5 = new Lifecycle("PAUSE", 3);
            PAUSE = r5;
            Lifecycle r7 = new Lifecycle("STOP", 4);
            STOP = r7;
            Lifecycle r9 = new Lifecycle("DESTROY", 5);
            DESTROY = r9;
            $VALUES = new Lifecycle[]{r0, r1, r3, r5, r7, r9};
        }

        private Lifecycle(String r1, int r2) {
            super(r1, r2);
        }

        public static Lifecycle valueOf(String r1) {
            return (Lifecycle) Enum.valueOf(Lifecycle.class, r1);
        }

        public static Lifecycle[] values() {
            return (Lifecycle[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ Object b;
        final /* synthetic */ ActivityLifecycleImpl c;

        a(ActivityLifecycleImpl r1, Activity r2, Object r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Window r0 = this.a.getWindow();     // Catch: Exception -> L6
            if (r0 == null) goto L9;
            r0.setSoftInputMode(((Integer) this.b).intValue());     // Catch: Exception -> L6
            return;
        L9:
            return;
        }
    }

    private static class b {
        private static final ActivityLifecycleImpl a = null;

        static {
            a = new ActivityLifecycleImpl(null);
        }

        static /* bridge */ /* synthetic */ ActivityLifecycleImpl a() {
            return a;
        }
    }

    @Deprecated
    public interface c {
        void onActivityPaused(Activity r1);

        void onActivityResumed(Activity r1);
    }

    public interface d {
        void a(Activity r1, Lifecycle r2);
    }

    public interface e {
        void a();

        void b();

        void c();
    }

    private ActivityLifecycleImpl() {
        this.l = new ArrayList();
    }

    /* synthetic */ ActivityLifecycleImpl(com.yy.base.activity.a r1) {
        this();
    }

    private void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("only support main thread!");
    }

    private Object e() {
        Object r0 = f();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return g();
    }

    private Object f() {
        Field r1 = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");     // Catch: Exception -> L5
        r1.setAccessible(true);     // Catch: Exception -> L5
        return r1.get(null);
    L5:
        e = move-exception;
        Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticField: " + e.getMessage());
        return null;
    }

    private Object g() {
        return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
    L5:
        e = move-exception;
        Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e.getMessage());
        return null;
    }

    public static ActivityLifecycleImpl i() {
        return b.a();
    }

    private void n() {
        List<e> r0 = this.i;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.f != 0) goto L11;
        Iterator<e> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L13;
        r1.next().a();
        goto L9
    L13:
        return;
    }

    private void o() {
        List<e> r0 = this.i;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.d > 0) goto L8;
        this.h = false;
        Iterator<e> r1 = r0.iterator();
    L16:
        if (r1.hasNext() == false) goto L21;
        r1.next().c();
        goto L16
    L21:
        return;
    L8:
        if (this.h == false) goto L10;
        return;
    L10:
        this.h = true;
        Iterator<e> r2 = r0.iterator();
    L12:
        if (r2.hasNext() == false) goto L18;
        r2.next().b();
        goto L12
    }

    private void p(Activity r4, boolean r5) {
        if (r5 == false) goto L5;
        Window r6 = r4.getWindow();     // Catch: Exception -> L10
        int r7 = r6.getAttributes().softInputMode;     // Catch: Exception -> L10
        r6.getDecorView().setTag(-123, Integer.valueOf(r7));     // Catch: Exception -> L10
        r6.setSoftInputMode(3);     // Catch: Exception -> L10
    L11:
        return;
    L5:
        Object r8 = r4.getWindow().getDecorView().getTag(-123);     // Catch: Exception -> L10
        if ((r8 instanceof Integer) == true) goto L8;
        return;
    L8:
        f.h(100, new a(this, r4, r8));     // Catch: Exception -> L10
    }

    public void a(e r2) {
        if (this.i != null) goto L6;
        this.i = new ArrayList();
    L6:
        if (this.i.contains(r2) == true) goto L9;
        this.i.add(r2);
        return;
    }

    public boolean b(Activity r2) {
        if (this.b == true) goto L5;
    L7:
        return false;
    L5:
        if (m(r2) == false) goto L7;
        return true;
    }

    public Activity d() {
        c();
        if (this.l.isEmpty() == false) goto L6;
        return null;
    L6:
        List<Activity> r0 = this.l;
        return r0.get(r0.size() - 1);
    }

    public Application h() {
        Class<?> r1 = Class.forName("android.app.ActivityThread");     // Catch: Exception -> L11
        Object r2 = e();     // Catch: Exception -> L11
        if (r2 != null) goto L6;
        return null;
    L6:
        Object r3 = r1.getMethod("getApplication", new Class[0]).invoke(r2, new Object[0]);     // Catch: Exception -> L11
        if (r3 != null) goto L9;
        return null;
    L9:
        return (Application) r3;
    L11:
        e = move-exception;
        com.yy.base.a.d("CommonActivityLifecycleImpl", e);
        return null;
    }

    public Activity j() {
        return this.c;
    }

    public String k() {
        return this.g;
    }

    public void l(Application r1) {
        r1.registerActivityLifecycleCallbacks(this);
    }

    public boolean m(Activity r2) {
        if (TextUtils.isEmpty(this.g) == false) goto L7;
        return false;
    L7:
        return TextUtils.equals(r2.getClass().getName(), this.g);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
        if (b(r3) == true) goto L8;
        this.l.add(r3);
        if (m(r3) == false) goto L7;
        this.c = r3;
        this.a = true;
        this.b = true;
        goto L8
    L7:
        this.a = false;
    L8:
        this.f++;
        com.yy.base.a.b("CommonActivityLifecycleImpl", "activityList:size:" + this.l.size(), new Object[0]);
        List<d> r5 = this.k;
        if (r5 == null) goto L14;
        Iterator<d> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        r6.next().a(r3, Lifecycle.CREATE);
        goto L12
    L16:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r4) {
        this.l.remove(r4);
        this.f--;
        n();
        h.a(r4);
        com.yy.base.a.b("CommonActivityLifecycleImpl", "activityList:size:" + this.l.size(), new Object[0]);
        List<d> r0 = this.k;
        if (r0 == null) goto L8;
        Iterator<d> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().a(r4, Lifecycle.DESTROY);
        goto L6
    L10:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r4) {
        List<c> r0 = this.j;
        if (r0 == null) goto L8;
        Iterator<c> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().onActivityPaused(r4);
    L8:
        List<d> r2 = this.k;
        if (r2 == null) goto L14;
        Iterator<d> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L17;
        r3.next().a(r4, Lifecycle.PAUSE);
        goto L12
    L17:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r4) {
        List<c> r0 = this.j;
        if (r0 == null) goto L8;
        Iterator<c> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().onActivityResumed(r4);
    L8:
        List<d> r2 = this.k;
        if (r2 == null) goto L14;
        Iterator<d> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        r3.next().a(r4, Lifecycle.RESUME);
    L14:
        p(r4, false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r4) {
        this.d++;
        o();
        List<d> r0 = this.k;
        if (r0 == null) goto L8;
        Iterator<d> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().a(r4, Lifecycle.START);
        goto L6
    L10:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r4) {
        this.d--;
        o();
        p(r4, true);
        List<d> r0 = this.k;
        if (r0 == null) goto L8;
        Iterator<d> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().a(r4, Lifecycle.STOP);
        goto L6
    L10:
        return;
    }

    public void q(c r2) {
        if (this.j != null) goto L6;
        this.j = new ArrayList();
    L6:
        if (this.j.contains(r2) == true) goto L9;
        this.j.add(r2);
        return;
    }

    public void r(d r2) {
        if (this.k != null) goto L6;
        this.k = new ArrayList();
    L6:
        if (this.k.contains(r2) == true) goto L9;
        this.k.add(r2);
        return;
    }

    public void s(String r1) {
        this.g = r1;
    }

    public void t(Application r1) {
        r1.unregisterActivityLifecycleCallbacks(this);
    }
}
