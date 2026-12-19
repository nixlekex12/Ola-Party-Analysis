package com.yy.base.startup;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.base.utils.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class a implements Application.ActivityLifecycleCallbacks {
    private boolean a;
    private boolean b;
    private Activity c;
    private int d;
    private int f;
    private List<Activity> g;

    /* JADX INFO: renamed from: com.yy.base.startup.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0820a {
    }

    private static class b {
        private static final a a = null;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    private a() {
        this.g = new ArrayList();
    }

    /* synthetic */ a(C0820a r1) {
        this();
    }

    private void b() {
        if (g.e() == true) goto L5;
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        return;
    L8:
        throw new UnsupportedOperationException("only support main thread!");
    }

    public static a g() {
        return b.a();
    }

    private boolean l(Activity r2) {
        return TextUtils.equals(r2.getClass().getName(), "com.yy.hiyo.MainActivity");
    }

    public boolean a(Activity r2) {
        if (this.b == true) goto L5;
    L7:
        return false;
    L5:
        if (l(r2) == false) goto L7;
        return true;
    }

    public Activity c() {
        b();
        if (this.g.isEmpty() == false) goto L6;
        return null;
    L6:
        List<Activity> r0 = this.g;
        return r0.get(r0.size() - 1);
    }

    public void d(Activity r2) {
        b();
        List<Activity> r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L12;
        if (r2 == null) goto L11;
        this.g.remove(r2);
        r2.finish();
        return;
    L11:
        return;
    }

    public void e() {
        b();
        List<Activity> r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return;
    L8:
        if (this.a == true) goto L21;
        List<Activity> r1 = this.g;
        Activity r2 = r1.get(r1.size() - 1);
        if (TextUtils.equals(r2.getClass().getName(), "com.yy.hiyo.MainActivity") == false) goto L11;
        this.a = true;
        goto L8
    L11:
        d(r2);
        goto L8
    }

    @Nullable
    public Activity f() {
        Iterator<Activity> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Activity r1 = r0.next();
        if (l(r1) == false) goto L4;
        return r1;
    L8:
        return null;
    }

    public Activity h() {
        return this.c;
    }

    public Activity i() {
        b();
        int r0 = this.g.size() - 1;
        if (r0 >= 0) goto L7;
        return null;
    L7:
        return this.g.get(r0);
    }

    public void j(Application r1) {
        r1.registerActivityLifecycleCallbacks(this);
    }

    public boolean k() {
        if (this.d <= this.f) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
        if (a(r1) == true) goto L9;
        this.g.add(r1);
        if (l(r1) == false) goto L7;
        this.c = r1;
        this.a = true;
        this.b = true;
        return;
    L7:
        this.a = false;
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r2) {
        this.g.remove(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r1) {
        this.f++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r1) {
        this.d++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r1) {
    }
}
