package com.facebook.appevents.suggestedevents;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final Map<Integer, g> f = null;

    @NotNull
    private final WeakReference<Activity> a;

    @NotNull
    private final Handler b;

    @NotNull
    private final AtomicBoolean c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Activity r5) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            int r0 = r5.hashCode();
            Map r1 = g.b();
            Integer r2 = Integer.valueOf(r0);
            Object r3 = r1.get(r2);
            if (r3 != null) goto L5;
            r3 = new g(r5, null);
            r1.put(r2, r3);
        L5:
            g.c((g) r3);
        }

        @JvmStatic
        public final void b(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            int r3 = r2.hashCode();
            g r4 = (g) g.b().remove(Integer.valueOf(r3));
            if (r4 == null) goto L7;
            g.d(r4);
            return;
        }
    }

    static {
        d = new a(null);
        f = new HashMap();
    }

    private g(Activity r2) {
        this.a = new WeakReference(r2);
        this.b = new Handler(Looper.getMainLooper());
        this.c = new AtomicBoolean(false);
    }

    public /* synthetic */ g(Activity r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void a(g r0) {
        f(r0);
    }

    public static final /* synthetic */ Map b() {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return null;
    L10:
        return f;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
        return null;
    }

    public static final /* synthetic */ void c(g r1) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return;
    L10:
        r1.g();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
    }

    public static final /* synthetic */ void d(g r1) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return;
    L10:
        r1.h();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        Runnable r0 = new f(this);     // Catch: Throwable -> L10
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L8;
        r0.run();     // Catch: Throwable -> L10
        return;
    L8:
        this.b.post(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void f(g r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L32;
        return;
    L32:
        Intrinsics.checkNotNullParameter(r6, "this$0");     // Catch: Throwable -> L26
        com.facebook.appevents.internal.g r0 = com.facebook.appevents.internal.g.a;     // Catch: Exception -> L29 Throwable -> L26
        View r1 = com.facebook.appevents.internal.g.e(r6.a.get());     // Catch: Exception -> L29 Throwable -> L26
        Activity r7 = r6.a.get();     // Catch: Exception -> L29 Throwable -> L26
        if (r1 == null) goto L25;
        if (r7 == null) goto L43;
        Iterator<View> r2 = c.a(r1).iterator();     // Catch: Exception -> L29 Throwable -> L26
    L12:
        if (r2.hasNext() == false) goto L45;
        View r3 = r2.next();     // Catch: Exception -> L29 Throwable -> L26
        if (com.facebook.appevents.codeless.internal.b.g(r3) == true) goto L12;
        String r4 = c.d(r3);     // Catch: Exception -> L29 Throwable -> L26
        if (r4.length() <= 0) goto L19;
        boolean r5 = true;
    L20:
        if (r5 == false) goto L12;
        if (r4.length() > 300) goto L12;
        j.a r8 = j.f;     // Catch: Exception -> L29 Throwable -> L26
        String r9 = r7.getLocalClassName();     // Catch: Exception -> L29 Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r9, "activity.localClassName");     // Catch: Exception -> L29 Throwable -> L26
        r8.d(r3, r1, r9);     // Catch: Exception -> L29 Throwable -> L26
        goto L44
    L19:
        r5 = false;
        goto L20
    L45:
        return;
    L43:
        return;
    L25:
        return;
    L44:
        return;
    L26:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
    }

    private final void g() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (this.c.getAndSet(true) == false) goto L8;
        return;
    L8:
        com.facebook.appevents.internal.g r0 = com.facebook.appevents.internal.g.a;     // Catch: Throwable -> L15
        View r1 = com.facebook.appevents.internal.g.e(this.a.get());     // Catch: Throwable -> L15
        if (r1 != null) goto L11;
        return;
    L11:
        ViewTreeObserver r2 = r1.getViewTreeObserver();     // Catch: Throwable -> L15
        if (r2.isAlive() == false) goto L20;
        r2.addOnGlobalLayoutListener(this);     // Catch: Throwable -> L15
        e();     // Catch: Throwable -> L15
        return;
    }

    private final void h() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return;
    L19:
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (this.c.getAndSet(false) == true) goto L8;
        return;
    L8:
        com.facebook.appevents.internal.g r0 = com.facebook.appevents.internal.g.a;     // Catch: Throwable -> L16
        View r1 = com.facebook.appevents.internal.g.e(this.a.get());     // Catch: Throwable -> L16
        if (r1 != null) goto L11;
        return;
    L11:
        ViewTreeObserver r2 = r1.getViewTreeObserver();     // Catch: Throwable -> L16
        if (r2.isAlive() == true) goto L14;
        return;
    L14:
        r2.removeOnGlobalLayoutListener(this);     // Catch: Throwable -> L16
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        e();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
