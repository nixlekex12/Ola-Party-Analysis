package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f5 {

    @NotNull
    public final Map<View, c> a;

    @NotNull
    public final Map<View, c> b;

    @NotNull
    public final ef c;
    public final String d;

    @NotNull
    public final Handler e;

    @NotNull
    public final d f;
    public final long g;

    @Nullable
    public ef.c h;

    @NotNull
    public final b i;

    public static final class a implements ef.c {
        public final /* synthetic */ f5 a;

        public a(f5 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.ef.c
        public void a(@NotNull List<? extends View> r5, @NotNull List<? extends View> r6) {
            Intrinsics.checkNotNullParameter(r5, "visibleViews");
            Intrinsics.checkNotNullParameter(r6, "invisibleViews");
            Iterator<? extends View> r7 = r5.iterator();
        L4:
            if (r7.hasNext() == false) goto L16;
            View r0 = r7.next();
            c r1 = this.a.a.get(r0);
            if (r1 == null) goto L7;
            c r2 = this.a.b.get(r0);
            Object r3 = r1.a;
            if (r2 != null) goto L11;
            Object r4 = null;
        L13:
            if (Intrinsics.c(r3, r4) == true) goto L4;
            r1.d = SystemClock.uptimeMillis();
            this.a.b.put(r0, r1);
            goto L4
        L11:
            r4 = r2.a;
            goto L13
        L7:
            this.a.a(r0);
            goto L4
        L16:
            Iterator<? extends View> r8 = r6.iterator();
        L18:
            if (r8.hasNext() == false) goto L20;
            View r9 = r8.next();
            this.a.b.remove(r9);
            goto L18
        L20:
            f5 r10 = this.a;
            if (r10.e.hasMessages(0) == true) goto L34;
            r10.e.postDelayed(r10.f, r10.g);
            return;
        }
    }

    public interface b {
        void a(@Nullable View r1, @Nullable Object r2);
    }

    public static final class c {

        @NotNull
        public Object a;
        public int b;
        public int c;
        public long d;

        public c(@NotNull Object r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "mToken");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = Long.MAX_VALUE;
        }
    }

    public static final class d implements Runnable {

        @NotNull
        public final List<View> a;

        @NotNull
        public final WeakReference<f5> b;

        public d(@NotNull f5 r2) {
            Intrinsics.checkNotNullParameter(r2, "impressionTracker");
            this.a = new ArrayList();
            this.b = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            f5 r0 = this.b.get();
            if (r0 == null) goto L30;
            Iterator<Map.Entry<View, c>> r1 = r0.b.entrySet().iterator();
        L5:
            boolean r3 = true;
            if (r1.hasNext() == false) goto L13;
            Map.Entry<View, c> r2 = r1.next();
            View r5 = r2.getKey();
            c r4 = r2.getValue();
            long r6 = r4.d;
            if ((SystemClock.uptimeMillis() - r6) >= r4.c) goto L11;
            r3 = false;
        L11:
            if (r3 == false) goto L5;
            r0.i.a(r5, r4.a);
            this.a.add(r5);
            goto L5
        L13:
            Iterator<View> r7 = this.a.iterator();
        L15:
            if (r7.hasNext() == false) goto L17;
            r0.a(r7.next());
            goto L15
        L17:
            this.a.clear();
            if ((!r0.b.isEmpty()) == true) goto L20;
            return;
        L20:
            if (r0.e.hasMessages(0) == true) goto L32;
            r0.e.postDelayed(r0.f, r0.g);
            return;
        L32:
            return;
        }
    }

    public f5(@NotNull AdConfig.ViewabilityConfig r9, @NotNull ef r10, @NotNull b r11) {
        Intrinsics.checkNotNullParameter(r9, "viewabilityConfig");
        Intrinsics.checkNotNullParameter(r10, "visibilityTracker");
        Intrinsics.checkNotNullParameter(r11, "listener");
        this(new WeakHashMap(), new WeakHashMap(), r10, new Handler(Looper.getMainLooper()), r9, r11);
    }

    public f5(Map<View, c> r1, Map<View, c> r2, ef r3, Handler r4, AdConfig.ViewabilityConfig r5, b r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = f5.class.getSimpleName();
        this.g = r5.getImpressionPollIntervalMillis();
        a r7 = new a(this);
        this.h = r7;
        r3.a(r7);
        this.e = r4;
        this.f = new d(this);
        this.i = r6;
    }

    public final void a() {
        this.a.clear();
        this.b.clear();
        this.c.a();
        this.e.removeMessages(0);
        this.c.b();
        this.h = null;
    }

    public final void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.a.remove(r2);
        this.b.remove(r2);
        this.c.a(r2);
    }

    public final void a(@NotNull View r2, @NotNull Object r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "token");
        c r0 = this.a.get(r2);
        if (r0 != null) goto L5;
        Object r1 = null;
    L7:
        if (Intrinsics.c(r1, r3) == false) goto L9;
        return;
    L9:
        a(r2);
        c r6 = new c(r3, r4, r5);
        this.a.put(r2, r6);
        this.c.a(r2, r3, r6.b);
        return;
    L5:
        r1 = r0.a;
        goto L7
    }

    public final void b() {
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        this.c.a();
        this.e.removeCallbacksAndMessages(null);
        this.b.clear();
    }

    public final void c() {
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        Iterator<Map.Entry<View, c>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        Map.Entry<View, c> r1 = r0.next();
        View r2 = r1.getKey();
        c r3 = r1.getValue();
        this.c.a(r2, r3.a, r3.b);
        goto L4
    L7:
        if (this.e.hasMessages(0) == true) goto L10;
        this.e.postDelayed(this.f, this.g);
    L10:
        this.c.f();
    }
}
