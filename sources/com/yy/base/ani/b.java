package com.yy.base.ani;

import android.animation.Animator;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static com.yy.base.ani.c a;
    private static ArrayList<d> b;
    private static Animator.AnimatorListener c;
    private static Animator.AnimatorPauseListener d;

    class a implements Runnable {
        final /* synthetic */ Animator a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.base.memoryrecycle.views.g c;

        a(Animator r1, String r2, com.yy.base.memoryrecycle.views.g r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = b.c(this.a);
            if (r0 != null) goto L5;
            r0 = b.f(this.a, this.b);
        L5:
            if (r0 == null) goto L8;
            r0.n(this.c);
            r0.m(this.b);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.base.ani.b$b, reason: collision with other inner class name */
    class C0798b implements Animator.AnimatorListener {
        C0798b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationCancel(r2);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationEnd(r2);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationRepeat(r2);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationStart(r2);
            return;
        }
    }

    class c implements Animator.AnimatorPauseListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationPause(r2);
            return;
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (b.a() == null) goto L9;
            b.a().onAnimationResume(r2);
            return;
        }
    }

    static {
        b = new ArrayList(100);
        c = new C0798b();
        d = new c();
    }

    static /* bridge */ /* synthetic */ com.yy.base.ani.c a() {
        return a;
    }

    static void b(Animator r1, com.yy.base.memoryrecycle.views.g r2, String r3) {
        if (r1 == null) goto L15;
        if (r2 != null) goto L8;
        if (p1.E(r3) == false) goto L8;
        return;
    L8:
        if (a != null) goto L10;
        return;
    L10:
        a r0 = new a(r1, r3, r2);
        if (u.O() == true) goto L13;
        u.W(r0);
        return;
    L13:
        r0.run();
        return;
    }

    @Nullable
    public static d c(Animator r4) {
        ArrayList<d> r0 = b;
        monitor-enter(r0);
        int r1 = b.size() - 1;     // Catch: Throwable -> L14
    L5:
        if (r1 < 0) goto L11;
        d r2 = b.get(r1);     // Catch: Throwable -> L14
        if (r2.a.get() == r4) goto L8;
        r1 = r1 - 1;     // Catch: Throwable -> L14
        goto L5
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Nullable
    public static Object d(Animator r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ArrayList<Animator.AnimatorListener> r4 = r3.getListeners();
        if (r4 != null) goto L8;
    L17:
        return null;
    L8:
        if (r4.size() <= 0) goto L17;
        Iterator<Animator.AnimatorListener> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L17;
        Animator.AnimatorListener r1 = r5.next();
        if (r1 == c) goto L11;
        if (r1 == d) goto L11;
        return r1;
    }

    @Nullable
    static d e(Animator r1) {
        return f(r1, "");
    }

    @Nullable
    static d f(Animator r6, String r7) {
        if (com.yy.base.g.f == false) goto L8;
        Object[] r2 = new Object[3];
        boolean r4 = false;
        r2[0] = com.yy.base.ani.a.a(r6);
        if (a == null) goto L7;
        r4 = true;
    L7:
        r2[1] = Boolean.valueOf(r4);
        r2[2] = r7;
        m.l("AnimatorManager", "onAnimationCreate:%s, %b, %s", r2);
    L8:
        ArrayList r8 = null;
        if (r6 != null) goto L11;
    L38:
        return null;
    L11:
        if (a == null) goto L38;
        ArrayList<d> r0 = b;
        monitor-enter(r0);
    L35:
        th = move-exception;
        throw th;
    L16:
        if (b.size() <= 100) goto L29;
        Iterator<d> r1 = b.iterator();     // Catch: Throwable -> L35
    L19:
        if (r1.hasNext() == false) goto L27;
        d r3 = r1.next();     // Catch: Throwable -> L35
        WeakReference<Animator> r5 = r3.a;     // Catch: Throwable -> L35
        if (r5 == null) goto L24;
        if (r5.get() != null) goto L19;
    L24:
        if (r8 != null) goto L26;
        r8 = new ArrayList();     // Catch: Throwable -> L35
    L26:
        r8.add(r3);     // Catch: Throwable -> L35
        goto L19
    L27:
        if (r8 == null) goto L29;
        b.removeAll(r8);     // Catch: Throwable -> L35
    L29:
        d r9 = a.a(r6);     // Catch: Throwable -> L35
        b.add(r9);     // Catch: Throwable -> L35
        monitor-exit(r0);     // Catch: Throwable -> L35
        r6.addListener(c);
        r6.addPauseListener(d);
        com.yy.base.ani.c r10 = a;
        if (r10 == null) goto L34;
        r10.b(r6);
    L34:
        return r9;
    }

    public static void g(com.yy.base.ani.c r0) {
        a = r0;
    }
}
