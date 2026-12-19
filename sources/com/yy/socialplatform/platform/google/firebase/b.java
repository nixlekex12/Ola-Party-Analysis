package com.yy.socialplatform.platform.google.firebase;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private FirebaseAnalytics a;
    private volatile Boolean b;
    private List<C2699b> c;
    private c d;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ b b;

        a(b r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(this);
        L24:
            th = move-exception;
            throw th;
        L4:
            if (b.b(this.b) == null) goto L9;
            m.w("FireBaseManager", "init execute ignore, has init before", new Object[0]);     // Catch: Throwable -> L24
            monitor-exit(this);     // Catch: Throwable -> L24
            return;
        L9:
            if (p1.k("official", com.yy.base.utils.a.d(g.b)) == true) goto L27;
            b.c(this.b, Boolean.FALSE);     // Catch: Throwable -> L24
            b.g(this.b);     // Catch: Throwable -> L24
            m.l("FireBaseManager", "can not initFireBase, is not official ", new Object[0]);     // Catch: Throwable -> L24
            b r0 = this.b;     // Catch: Throwable -> L24
        L12:
            b.h(r0);     // Catch: Throwable -> L24
            monitor-exit(this);     // Catch: Throwable -> L24
            return;
        L27:
            b.d(this.b, FirebaseAnalytics.getInstance(this.a));     // Catch: Throwable -> L14 Exception -> L16
            b.c(this.b, Boolean.TRUE);     // Catch: Throwable -> L14 Exception -> L16
            b.e(this.b);     // Catch: Throwable -> L14 Exception -> L16
            b.f(this.b);     // Catch: Throwable -> L14 Exception -> L16
            m.l("FireBaseManager", "initFireBase success", new Object[0]);     // Catch: Throwable -> L14 Exception -> L16
            r0 = this.b;     // Catch: Throwable -> L24
            goto L12
        L16:
            e = move-exception;
            b.c(this.b, Boolean.FALSE);     // Catch: Throwable -> L14
            b.g(this.b);     // Catch: Throwable -> L14
            m.c("FireBaseManager", "initFireBase Exception", e, new Object[0]);     // Catch: Throwable -> L14
            r0 = this.b;     // Catch: Throwable -> L24
            goto L12
        L14:
            th = move-exception;
            b.h(this.b);     // Catch: Throwable -> L24
            throw th;     // Catch: Throwable -> L24
        }
    }

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.google.firebase.b$b, reason: collision with other inner class name */
    private static class C2699b {
        private String a;
        private Bundle b;

        C2699b(String r1, Bundle r2) {
            this.a = r1;
            this.b = r2;
        }

        public String a() {
            return this.a;
        }

        public Bundle b() {
            return this.b;
        }
    }

    public interface c {
        void a();
    }

    private static class d {
        public static b a;

        static {
            a = new b();
        }
    }

    public b() {
    }

    public static /* synthetic */ void a(Task r0) {
        n(r0);
    }

    static /* synthetic */ Boolean b(b r0) {
        return r0.b;
    }

    static /* synthetic */ Boolean c(b r0, Boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ FirebaseAnalytics d(b r0, FirebaseAnalytics r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void e(b r0) {
        r0.o();
    }

    static /* synthetic */ void f(b r0) {
        r0.k();
    }

    static /* synthetic */ void g(b r0) {
        r0.j();
    }

    static /* synthetic */ void h(b r0) {
        r0.i();
    }

    private void i() {
        c r0 = this.d;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private void j() {
        if (r.f(this.c) == true) goto L6;
        this.c.clear();
        return;
    }

    private void k() {
        if (this.a != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(d1.o("key_firebase_app_install_id")) == false) goto L9;
        this.a.getAppInstanceId().addOnCompleteListener(new com.yy.socialplatform.platform.google.firebase.a());
        return;
    }

    public static b l() {
        return d.a;
    }

    private static /* synthetic */ void n(Task r3) {
        String r4 = (String) r3.getResult();
        m.l("FireBaseManager", "fetchAppInstallId appId: %s", new Object[]{r4});
        d1.y("key_firebase_app_install_id", r4);
    }

    private void o() {
        if (r.f(this.c) == true) goto L11;
        Iterator<C2699b> r0 = this.c.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        C2699b r1 = r0.next();
        p(r1.a(), r1.b());
        goto L6
    L8:
        this.c.clear();
        return;
    }

    @SuppressLint({"MissingPermission"})
    public synchronized void m(Context r3, c r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.b == null) goto L8;
        m.w("FireBaseManager", "init ignore, has init before", new Object[0]);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        this.d = r4;     // Catch: Throwable -> L14
        if (d1.g("key_firebase_switch", true) == false) goto L11;
        u.r(new a(this, r3), 5000);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L11:
        m.w("FireBaseManager", "init ignore, switch not open", new Object[0]);     // Catch: Throwable -> L14
        i();     // Catch: Throwable -> L14
        goto L12
    }

    public synchronized void p(String r3, Bundle r4) {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (this.b != null) goto L6;
    L21:
        m.w("FireBaseManager", "trackEvent: " + r3 + " ignore, init: " + this.b, new Object[0]);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L6:
        if (this.b.booleanValue() == false) goto L21;
        if (p1.E(r3) == true) goto L21;
        FirebaseAnalytics r0 = this.a;     // Catch: Throwable -> L24
        if (r0 == null) goto L13;
        r0.logEvent(r3, r4);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L13:
        if (this.c != null) goto L15;
        this.c = new CopyOnWriteArrayList();     // Catch: Throwable -> L24
    L15:
        this.c.add(new C2699b(r3, r4));     // Catch: Throwable -> L24
        monitor-exit(this);
    }
}
