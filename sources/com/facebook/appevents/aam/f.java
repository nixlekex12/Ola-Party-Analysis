package com.facebook.appevents.aam;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.annotation.UiThread;
import com.facebook.appevents.c0;
import com.facebook.appevents.internal.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final Map<Integer, f> g = null;

    @NotNull
    private final Set<String> a;

    @NotNull
    private final Handler b;

    @NotNull
    private final WeakReference<Activity> c;

    @NotNull
    private final AtomicBoolean d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0, String r1, String r2) {
            return r0.c(r1, r2);
        }

        public static final /* synthetic */ void b(a r0, Map r1, String r2, String r3) {
            r0.d(r1, r2, r3);
        }

        private final String c(String r2, String r3) {
            if (Intrinsics.c("r2", r2) == true) goto L5;
            return r3;
        L5:
            return new Regex("[^\\d.]").replace(r3, "");
        }

        private final void d(Map<String, String> r6, String r7, String r8) {
            switch(r7.hashCode()) {
                case 3585: goto L23;
                case 3586: goto L19;
                case 3587: goto L16;
                case 3588: goto L6;
                default: goto L34;
            };
        L34:
            r6.put(r7, r8);
            return;
        L6:
            if (r7.equals("r6") == false) goto L34;
            if (h.U(r8, "-", false, 2, null) == false) goto L34;
            Object[] r9 = new Regex("-").split(r8, 0).toArray(new String[0]);
            if (r9 == null) goto L14;
            r8 = ((String[]) r9)[0];
            goto L34
        L14:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        L16:
            if (r7.equals("r5") == false) goto L34;
        L21:
            r8 = new Regex("[^a-z]+").replace(r8, "");
            goto L34
        L19:
            if (r7.equals("r4") == true) goto L21;
        L23:
            if (r7.equals("r3") == false) goto L34;
            if (h.P(r8, "m", false, 2, null) == false) goto L28;
        L33:
            r8 = "m";
            goto L34
        L28:
            if (h.P(r8, "b", false, 2, null) == true) goto L33;
            if (h.P(r8, "ge", false, 2, null) == true) goto L33;
            r8 = "f";
            goto L34
        }

        @JvmStatic
        @UiThread
        public final void e(@NotNull Activity r5) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            int r0 = r5.hashCode();
            Map r1 = f.b();
            Integer r2 = Integer.valueOf(r0);
            Object r3 = r1.get(r2);
            if (r3 != null) goto L5;
            r3 = new f(r5, null);
            r1.put(r2, r3);
        L5:
            f.c((f) r3);
        }
    }

    static {
        f = new a(null);
        g = new HashMap();
    }

    private f(Activity r3) {
        this.a = new LinkedHashSet();
        this.b = new Handler(Looper.getMainLooper());
        this.c = new WeakReference(r3);
        this.d = new AtomicBoolean(false);
    }

    public /* synthetic */ f(Activity r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void a(View r0, f r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ Map b() {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L10;
        return null;
    L10:
        return g;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
        return null;
    }

    public static final /* synthetic */ void c(f r1) {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L10;
        return;
    L10:
        r1.h();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
    }

    private final void d(final View r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        g(new e(r2, this));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void e(View r1, f r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L13;
        return;
    L13:
        Intrinsics.checkNotNullParameter(r1, "$view");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r2, "this$0");     // Catch: Throwable -> L10
        if ((r1 instanceof EditText) == true) goto L8;
        return;
    L8:
        r2.f(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
    }

    private final void f(View r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L48;
        return;
    L48:
        String r0 = ((EditText) r12).getText().toString();     // Catch: Throwable -> L45
        if (r0 == null) goto L44;
        String r1 = h.f1(r0).toString();     // Catch: Throwable -> L45
        if (r1 == null) goto L42;
        String r2 = r1.toLowerCase();     // Catch: Throwable -> L45
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L45
        if (r2.length() != 0) goto L12;
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        return;
    L15:
        if (this.a.contains(r2) == false) goto L17;
        return;
    L17:
        if (r2.length() > 100) goto L61;
        this.a.add(r2);     // Catch: Throwable -> L45
        HashMap r4 = new HashMap();     // Catch: Throwable -> L45
        List<String> r5 = c.b(r12);     // Catch: Throwable -> L45
        List<String> r6 = null;
        Iterator<d> r7 = d.d.c().iterator();     // Catch: Throwable -> L45
    L21:
        if (r7.hasNext() == false) goto L39;
        d r8 = r7.next();     // Catch: Throwable -> L45
        a r9 = f;     // Catch: Throwable -> L45
        String r10 = a.a(r9, r8.c(), r2);     // Catch: Throwable -> L45
        if (r8.d().length() <= 0) goto L25;
        boolean r11 = true;
    L26:
        if (r11 == false) goto L30;
        c r13 = c.a;     // Catch: Throwable -> L45
        if (c.f(r10, r8.d()) == false) goto L21;
    L30:
        c r14 = c.a;     // Catch: Throwable -> L45
        if (c.e(r5, r8.b()) == true) goto L32;
        if (r6 != null) goto L37;
        r6 = c.a(r12);     // Catch: Throwable -> L45
    L37:
        if (c.e(r6, r8.b()) == false) goto L21;
        String r15 = r8.c();     // Catch: Throwable -> L45
    L33:
        a.b(r9, r4, r15, r10);     // Catch: Throwable -> L45
        goto L21
    L32:
        r15 = r8.c();     // Catch: Throwable -> L45
        goto L33
    L25:
        r11 = false;
        goto L26
    L39:
        c0.b.f(r4);     // Catch: Throwable -> L45
        return;
    L61:
        return;
    L12:
        r3 = false;
        goto L13
    L42:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L45
    L44:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void g(Runnable r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L8;
        r3.run();     // Catch: Throwable -> L10
        return;
    L8:
        this.b.post(r3);     // Catch: Throwable -> L10
    }

    private final void h() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (this.d.getAndSet(true) == false) goto L8;
        return;
    L8:
        g r0 = g.a;     // Catch: Throwable -> L15
        View r1 = g.e(this.c.get());     // Catch: Throwable -> L15
        if (r1 != null) goto L11;
        return;
    L11:
        ViewTreeObserver r2 = r1.getViewTreeObserver();     // Catch: Throwable -> L15
        if (r2.isAlive() == false) goto L20;
        r2.addOnGlobalFocusChangeListener(this);     // Catch: Throwable -> L15
        return;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(@Nullable View r2, @Nullable View r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L14;
    L9:
        if (r3 == null) goto L16;
        d(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L16:
        return;
    L14:
        d(r2);     // Catch: Throwable -> L7
        goto L9
    }
}
