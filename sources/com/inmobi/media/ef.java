package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ef {
    public static final ScheduledExecutorService m = null;

    @NotNull
    public final Map<View, d> a;

    @NotNull
    public final a b;

    @NotNull
    public final Handler c;
    public final byte d;

    @Nullable
    public final l5 e;
    public final int f;

    @NotNull
    public final ArrayList<View> g;
    public long h;

    @NotNull
    public AtomicBoolean i;

    @Nullable
    public c j;

    @NotNull
    public final kotlin.j k;
    public boolean l;

    public interface a {
        boolean a(@NotNull View r1, @NotNull View r2, int r3);

        boolean a(@Nullable View r1, @Nullable View r2, int r3, @Nullable Object r4);
    }

    public static final class b implements Runnable {

        @NotNull
        public final AtomicBoolean a;

        @Nullable
        public final l5 b;

        @NotNull
        public final List<View> c;

        @NotNull
        public final List<View> d;

        @NotNull
        public final WeakReference<ef> e;

        public b(@NotNull ef r2, @NotNull AtomicBoolean r3, @Nullable l5 r4) {
            Intrinsics.checkNotNullParameter(r2, "visibilityTracker");
            Intrinsics.checkNotNullParameter(r3, "isPaused");
            this.a = r3;
            this.b = r4;
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.e = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            l5 r0 = this.b;
            if (r0 == null) goto L7;
            r0.a("VisibilityTracker", "VisibilityRunnable run");
        L7:
            if (this.a.get() == false) goto L13;
            l5 r1 = this.b;
            if (r1 == null) goto L72;
            r1.a("VisibilityTracker", "runnable is pause");
            return;
        L72:
            return;
        L13:
            ef r2 = this.e.get();
            if (r2 == null) goto L54;
            r2.l = false;
            Iterator<Map.Entry<View, d>> r3 = r2.a.entrySet().iterator();
        L17:
            if (r3.hasNext() == false) goto L54;
            Map.Entry<View, d> r4 = r3.next();
            View r5 = r4.getKey();
            d r6 = r4.getValue();
            int r7 = r6.a;
            View r8 = r6.c;
            Object r9 = r6.d;
            byte r10 = r2.d;
            boolean r11 = true;
            if (r10 != 1) goto L32;
            l5 r12 = this.b;
            if (r12 == null) goto L24;
            r12.c("VisibilityTracker", "viewability type VIEWABLE");
        L24:
            a r13 = r2.b;
            if (r13.a(r8, r5, r7, r9) == true) goto L27;
        L29:
            List<View> r14 = this.d;
        L30:
            r14.add(r5);
            goto L17
        L27:
            if (r13.a(r5, r5, r7) == false) goto L29;
        L28:
            r14 = this.c;
            goto L30
        L32:
            if (r10 != 2) goto L45;
            l5 r15 = this.b;
            if (r15 == null) goto L37;
            r15.c("VisibilityTracker", "viewability type PIXEL");
        L37:
            b5.a r16 = (b5.a) r2.b;
            boolean r17 = r16.a(r8, r5, r7, r9);
            boolean r18 = r16.a(r5, r5, r7);
            boolean r19 = r16.a(r5);
            if (r17 == false) goto L42;
            if (r18 == false) goto L42;
            if (r19 == false) goto L42;
        L43:
            if (r11 == false) goto L29;
        L42:
            r11 = false;
            goto L43
        L45:
            l5 r20 = this.b;
            if (r20 == null) goto L49;
            r20.c("VisibilityTracker", "Viewability type - else");
        L49:
            a r21 = r2.b;
            if (r21.a(r8, r5, r7, r9) == false) goto L29;
            if (r21.a(r5, r5, r7) == false) goto L29;
        L54:
            if (r2 != null) goto L56;
            c r22 = null;
        L57:
            l5 r23 = this.b;
            if (r23 == null) goto L61;
            r23.c("VisibilityTracker", "visibility callback - visible size - " + this.c.size() + " - invisible size - " + this.d.size());
        L61:
            if (r22 == null) goto L64;
            r22.a(this.c, this.d);
        L64:
            this.c.clear();
            this.d.clear();
            if (r2 == null) goto L73;
            r2.d();
            return;
        L73:
            return;
        L56:
            r22 = r2.j;
            goto L57
        }
    }

    public interface c {
        void a(@NotNull List<? extends View> r1, @NotNull List<? extends View> r2);
    }

    public static final class d {
        public int a;
        public long b;

        @Nullable
        public View c;

        @Nullable
        public Object d;

        public d() {
        }
    }

    public static final class e extends Lambda implements Function0<b> {
        public final /* synthetic */ ef a;

        public e(ef r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public b invoke() {
            ef r1 = this.a;
            return new b(r1, r1.i, r1.e);
        }
    }

    static {
        m = com.yy.base.taskexecutor.hook.a.k(new q5("VisibilityTracker-Executor", true), "\u200bcom.inmobi.media.ef", "com.inmobi.media.ef#<clinit>");
    }

    public ef(@NotNull a r8, byte r9, @Nullable l5 r10) {
        Intrinsics.checkNotNullParameter(r8, "visibilityChecker");
        this(new WeakHashMap(10), r8, new Handler(Looper.getMainLooper()), r9, r10);
    }

    public ef(Map<View, d> r1, a r2, Handler r3, byte r4, l5 r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = 50;
        this.g = new ArrayList(50);
        this.i = new AtomicBoolean(true);
        this.k = kotlin.k.b(new e(this));
    }

    public static final void a(ef r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.e;
        if (r0 == null) goto L6;
        r0.a("VisibilityTracker", "posting visibility runnable");
    L6:
        r3.c.post((b) r3.k.getValue());
    }

    public final void a() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        r0.a("VisibilityTracker", "clear");
    L6:
        this.a.clear();
        this.c.removeMessages(0);
        this.l = false;
    }

    public final void a(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "view");
        l5 r0 = this.e;
        if (r0 == null) goto L7;
        r0.a("VisibilityTracker", "removed view from tracker");
    L7:
        if (this.a.remove(r5) == null) goto L12;
        this.h--;
        if (this.a.isEmpty() == false) goto L13;
        e();
        return;
    L13:
        return;
    }

    public final void a(@NotNull View r9, @Nullable Object r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "view");
        Intrinsics.checkNotNullParameter(r9, "rootView");
        Intrinsics.checkNotNullParameter(r9, "view");
        l5 r1 = this.e;
        if (r1 == null) goto L6;
        r1.a("VisibilityTracker", Intrinsics.o("add view to tracker - minPercent - ", Integer.valueOf(r11)));
    L6:
        d r2 = this.a.get(r9);
        if (r2 != null) goto L9;
        r2 = new d();
        this.a.put(r9, r2);
        this.h++;
    L9:
        r2.a = r11;
        long r3 = this.h;
        r2.b = r3;
        r2.c = r9;
        r2.d = r10;
        long r12 = this.f;
        if ((r3 % r12) != 0) goto L23;
        long r4 = r3 - r12;
        Iterator<Map.Entry<View, d>> r13 = this.a.entrySet().iterator();
    L13:
        if (r13.hasNext() == false) goto L17;
        Map.Entry<View, d> r14 = r13.next();
        View r15 = r14.getKey();
        if (r14.getValue().b >= r4) goto L13;
        this.g.add(r15);
        goto L13
    L17:
        Iterator<View> r16 = this.g.iterator();
    L19:
        if (r16.hasNext() == false) goto L21;
        View r17 = r16.next();
        Intrinsics.checkNotNullExpressionValue(r17, "view");
        a(r17);
        goto L19
    L21:
        this.g.clear();
    L23:
        if (this.a.size() != 1) goto L32;
        f();
        return;
    }

    public final void a(@Nullable c r1) {
        this.j = r1;
    }

    public void b() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        r0.a("VisibilityTracker", "destroy");
    L6:
        a();
        this.j = null;
        this.i.set(true);
    }

    public abstract int c();

    public abstract void d();

    public void e() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        r0.a("VisibilityTracker", "pause");
    L6:
        ((b) this.k.getValue()).run();
        this.c.removeCallbacksAndMessages(null);
        this.l = false;
        this.i.set(true);
    }

    public void f() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        r0.a("VisibilityTracker", "resume");
    L6:
        this.i.set(false);
        g();
    }

    public final void g() {
        l5 r0 = this.e;
        if (r0 == null) goto L7;
        r0.a("VisibilityTracker", "schedule visibility check");
    L7:
        if (this.l == false) goto L9;
        return;
    L9:
        if (this.i.get() == true) goto L14;
        this.l = true;
        m.schedule(new hg(this), c(), TimeUnit.MILLISECONDS);
        return;
    }
}
