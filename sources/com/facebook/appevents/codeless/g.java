package com.facebook.appevents.codeless;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.UiThread;
import com.facebook.FacebookException;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.PathComponent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.k0;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g {

    @NotNull
    public static final a f = null;
    private static final String g = null;

    @Nullable
    private static g h;

    @NotNull
    private final Handler a;

    @NotNull
    private final Set<Activity> b;

    @NotNull
    private final Set<c> c;

    @NotNull
    private HashSet<String> d;

    @NotNull
    private final HashMap<Integer, HashSet<String>> e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized g a() {
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (g.b() != null) goto L6;
            g.d(new g(null));     // Catch: Throwable -> L12
        L6:
            g r0 = g.b();     // Catch: Throwable -> L12
            if (r0 == null) goto L11;
            monitor-exit(this);
            return r0;
        L11:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");     // Catch: Throwable -> L12
        }

        @JvmStatic
        @UiThread
        @NotNull
        public final Bundle b(@Nullable EventBinding r15, @NotNull View r16, @NotNull View r17) {
            Intrinsics.checkNotNullParameter(r16, "rootView");
            Intrinsics.checkNotNullParameter(r17, "hostView");
            Bundle r0 = new Bundle();
            if (r15 != null) goto L5;
            return r0;
        L5:
            List<com.facebook.appevents.codeless.internal.a> r1 = r15.c();
            if (r1 == null) goto L37;
            Iterator<com.facebook.appevents.codeless.internal.a> r10 = r1.iterator();
        L9:
            if (r10.hasNext() == false) goto L37;
            com.facebook.appevents.codeless.internal.a r11 = r10.next();
            if (r11.d() == null) goto L20;
            if (r11.d().length() <= 0) goto L15;
            boolean r2 = true;
        L16:
            if (r2 == false) goto L20;
            String r3 = r11.a();
            String r4 = r11.d();
        L18:
            r0.putString(r3, r4);
            goto L9
        L15:
            r2 = false;
        L20:
            if (r11.b().size() <= 0) goto L9;
            if (Intrinsics.c(r11.c(), "relative") == false) goto L24;
            c.a r5 = c.g;
            List<PathComponent> r6 = r11.b();
            int r7 = 0;
            int r8 = -1;
            String r9 = r17.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(r9, "hostView.javaClass.simpleName");
            View r12 = r17;
        L25:
            Iterator<b> r13 = r5.a(r15, r12, r6, r7, r8, r9).iterator();
        L27:
            if (r13.hasNext() == false) goto L9;
            b r14 = r13.next();
            if (r14.a() == null) goto L27;
            com.facebook.appevents.codeless.internal.d r18 = com.facebook.appevents.codeless.internal.d.a;
            r4 = com.facebook.appevents.codeless.internal.d.k(r14.a());
            if (r4.length() <= 0) goto L34;
            boolean r19 = true;
        L35:
            if (r19 == false) goto L27;
            r3 = r11.a();
            goto L18
        L34:
            r19 = false;
            goto L35
        L24:
            r5 = c.g;
            r6 = r11.b();
            r7 = 0;
            r8 = -1;
            r9 = r16.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(r9, "rootView.javaClass.simpleName");
            r12 = r16;
        L37:
            return r0;
        }
    }

    @Metadata
    public static final class b {

        @Nullable
        private final WeakReference<View> a;

        @NotNull
        private final String b;

        public b(@NotNull View r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "viewMapKey");
            this.a = new WeakReference(r2);
            this.b = r3;
        }

        @Nullable
        public final View a() {
            WeakReference<View> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.get();
        }

        @NotNull
        public final String b() {
            return this.b;
        }
    }

    @Metadata
    @UiThread
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        @NotNull
        public static final a g = null;

        @NotNull
        private final WeakReference<View> a;

        @Nullable
        private List<EventBinding> b;

        @NotNull
        private final Handler c;

        @NotNull
        private final HashSet<String> d;

        @NotNull
        private final String f;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            private final List<View> b(ViewGroup r6) {
                ArrayList r0 = new ArrayList();
                int r1 = r6.getChildCount();
                if (r1 <= 0) goto L11;
                int r2 = 0;
            L5:
                int r3 = r2 + 1;
                View r4 = r6.getChildAt(r2);
                if (r4.getVisibility() != 0) goto L8;
                Intrinsics.checkNotNullExpressionValue(r4, "child");
                r0.add(r4);
            L8:
                if (r3 >= r1) goto L11;
                r2 = r3;
            L11:
                return r0;
            }

            private final boolean c(View r9, PathComponent r10, int r11) {
                if (r10.e() == (-1)) goto L8;
                if (r11 == r10.e()) goto L8;
                return false;
            L8:
                if (Intrinsics.c(r9.getClass().getCanonicalName(), r10.a()) == true) goto L17;
                if (new Regex(".*android\\..*").matches(r10.a()) == false) goto L15;
                List r12 = kotlin.text.h.J0(r10.a(), new String[]{"."}, false, 0, 6, null);
                if ((!r12.isEmpty()) == false) goto L15;
                if (Intrinsics.c(r9.getClass().getSimpleName(), (String) r12.get(r12.size() - 1)) == true) goto L17;
            L15:
                return false;
            L17:
                if ((r10.f() & PathComponent.MatchBitmaskType.ID.getValue()) <= 0) goto L22;
                if (r10.d() == r9.getId()) goto L22;
                return false;
            L22:
                if ((r10.f() & PathComponent.MatchBitmaskType.TEXT.getValue()) <= 0) goto L29;
                String r13 = r10.h();
                String r3 = com.facebook.appevents.codeless.internal.d.k(r9);
                String r4 = z0.k(z0.I0(r3), "");
                if (Intrinsics.c(r13, r3) == true) goto L29;
                if (Intrinsics.c(r13, r4) == true) goto L29;
                return false;
            L29:
                if ((r10.f() & PathComponent.MatchBitmaskType.DESCRIPTION.getValue()) <= 0) goto L40;
                String r14 = r10.b();
                if (r9.getContentDescription() != null) goto L33;
                String r5 = "";
            L34:
                String r6 = z0.k(z0.I0(r5), "");
                if (Intrinsics.c(r14, r5) == true) goto L40;
                if (Intrinsics.c(r14, r6) == true) goto L40;
                return false;
            L33:
                r5 = r9.getContentDescription().toString();
            L40:
                if ((r10.f() & PathComponent.MatchBitmaskType.HINT.getValue()) <= 0) goto L47;
                String r15 = r10.c();
                String r7 = com.facebook.appevents.codeless.internal.d.i(r9);
                String r8 = z0.k(z0.I0(r7), "");
                if (Intrinsics.c(r15, r7) == true) goto L47;
                if (Intrinsics.c(r15, r8) == true) goto L47;
                return false;
            L47:
                if ((r10.f() & PathComponent.MatchBitmaskType.TAG.getValue()) <= 0) goto L57;
                String r16 = r10.g();
                if (r9.getTag() != null) goto L51;
                String r17 = "";
            L52:
                String r18 = z0.k(z0.I0(r17), "");
                if (Intrinsics.c(r16, r17) == true) goto L57;
                if (Intrinsics.c(r16, r18) == true) goto L57;
                return false;
            L51:
                r17 = r9.getTag().toString();
            L57:
                return true;
            }

            @JvmStatic
            @NotNull
            public final List<b> a(@Nullable EventBinding r10, @Nullable View r11, @NotNull List<PathComponent> r12, int r13, int r14, @NotNull String r15) {
                Intrinsics.checkNotNullParameter(r12, "path");
                Intrinsics.checkNotNullParameter(r15, "mapKey");
                String r16 = r15 + '.' + r14;
                ArrayList r0 = new ArrayList();
                if (r11 != null) goto L6;
                return r0;
            L6:
                if (r13 < r12.size()) goto L9;
                b r17 = new b(r11, r16);
            L8:
                r0.add(r17);
            L32:
                if ((r11 instanceof ViewGroup) == false) goto L40;
                List<View> r18 = b((ViewGroup) r11);
                int r19 = r18.size();
                if (r19 <= 0) goto L40;
                int r6 = 0;
            L36:
                int r8 = r6 + 1;
                r0.addAll(a(r10, r18.get(r6), r12, r13 + 1, r6, r16));
                if (r8 >= r19) goto L40;
                r6 = r8;
            L40:
                return r0;
            L9:
                PathComponent r1 = r12.get(r13);
                if (Intrinsics.c(r1.a(), "..") == false) goto L22;
                ViewParent r110 = r11.getParent();
                if ((r110 instanceof ViewGroup) == false) goto L20;
                List<View> r111 = b((ViewGroup) r110);
                int r112 = r111.size();
                if (r112 <= 0) goto L20;
                int r7 = 0;
            L16:
                int r9 = r7 + 1;
                r0.addAll(a(r10, r111.get(r7), r12, r13 + 1, r7, r16));
                if (r9 >= r112) goto L20;
                r7 = r9;
            L20:
                return r0;
            L22:
                if (Intrinsics.c(r1.a(), ".") == false) goto L26;
                r0.add(new b(r11, r16));
                return r0;
            L26:
                if (c(r11, r1, r14) == true) goto L29;
                return r0;
            L29:
                if (r13 != (r12.size() - 1)) goto L32;
                r17 = new b(r11, r16);
                goto L8
            }
        }

        static {
            g = new a(null);
        }

        public c(@Nullable View r2, @NotNull Handler r3, @NotNull HashSet<String> r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r3, "handler");
            Intrinsics.checkNotNullParameter(r4, "listenerSet");
            Intrinsics.checkNotNullParameter(r5, "activityName");
            this.a = new WeakReference(r2);
            this.c = r3;
            this.d = r4;
            this.f = r5;
            r3.postDelayed(this, 200);
        }

        private final void a(b r7, View r8, EventBinding r9) {
            if (r9 != null) goto L26;
            return;
        L26:
            View r0 = r7.a();     // Catch: Exception -> L23
            if (r0 != null) goto L7;
            return;
        L7:
            View r1 = com.facebook.appevents.codeless.internal.d.a(r0);     // Catch: Exception -> L23
            if (r1 != null) goto L10;
        L13:
            String r2 = r0.getClass().getName();     // Catch: Exception -> L23
            Intrinsics.checkNotNullExpressionValue(r2, "view.javaClass.name");     // Catch: Exception -> L23
            if (kotlin.text.h.P(r2, "com.facebook.react", false, 2, null) == false) goto L17;
            return;
        L17:
            if ((r0 instanceof AdapterView) == true) goto L20;
            b(r7, r8, r9);     // Catch: Exception -> L23
            return;
        L20:
            if ((r0 instanceof ListView) == false) goto L28;
            c(r7, r8, r9);     // Catch: Exception -> L23
            return;
        L28:
            return;
        L10:
            if (com.facebook.appevents.codeless.internal.d.a.p(r0, r1) == false) goto L13;
            d(r7, r8, r9);     // Catch: Exception -> L23
            return;
        L23:
            e = move-exception;
            z0 r10 = z0.a;
            z0.k0(g.c(), e);
        }

        private final void b(b r4, View r5, EventBinding r6) {
            View r0 = r4.a();
            if (r0 != null) goto L5;
            return;
        L5:
            String r7 = r4.b();
            View.OnClickListener r1 = com.facebook.appevents.codeless.internal.d.g(r0);
            if ((r1 instanceof com.facebook.appevents.codeless.b.a) == false) goto L13;
            if (r1 == null) goto L12;
            if (((com.facebook.appevents.codeless.b.a) r1).a() == false) goto L13;
            boolean r2 = true;
        L15:
            if (this.d.contains(r7) == true) goto L19;
            if (r2 == true) goto L20;
            r0.setOnClickListener(com.facebook.appevents.codeless.b.b(r6, r5, r0));
            this.d.add(r7);
            return;
        L20:
            return;
        L19:
            return;
        L12:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
        L13:
            r2 = false;
            goto L15
        }

        private final void c(b r4, View r5, EventBinding r6) {
            AdapterView r0 = (AdapterView) r4.a();
            if (r0 != null) goto L5;
            return;
        L5:
            String r7 = r4.b();
            AdapterView.OnItemClickListener r1 = r0.getOnItemClickListener();
            if ((r1 instanceof com.facebook.appevents.codeless.b.C0315b) == false) goto L13;
            if (r1 == null) goto L12;
            if (((com.facebook.appevents.codeless.b.C0315b) r1).a() == false) goto L13;
            boolean r2 = true;
        L15:
            if (this.d.contains(r7) == true) goto L19;
            if (r2 == true) goto L20;
            r0.setOnItemClickListener(com.facebook.appevents.codeless.b.c(r6, r5, r0));
            this.d.add(r7);
            return;
        L20:
            return;
        L19:
            return;
        L12:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
        L13:
            r2 = false;
            goto L15
        }

        private final void d(b r4, View r5, EventBinding r6) {
            View r0 = r4.a();
            if (r0 != null) goto L5;
            return;
        L5:
            String r7 = r4.b();
            View.OnTouchListener r1 = com.facebook.appevents.codeless.internal.d.h(r0);
            if ((r1 instanceof h.a) == false) goto L13;
            if (r1 == null) goto L12;
            if (((h.a) r1).a() == false) goto L13;
            boolean r2 = true;
        L15:
            if (this.d.contains(r7) == true) goto L19;
            if (r2 == true) goto L20;
            r0.setOnTouchListener(h.a(r6, r5, r0));
            this.d.add(r7);
            return;
        L20:
            return;
        L19:
            return;
        L12:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
        L13:
            r2 = false;
            goto L15
        }

        private final void e(EventBinding r9, View r10) {
            if (r9 == null) goto L23;
            if (r10 == null) goto L25;
            String r0 = r9.a();
            if (r0 != null) goto L8;
        L11:
            boolean r1 = true;
        L12:
            if (r1 == false) goto L14;
        L16:
            List<PathComponent> r4 = r9.d();
            if (r4.size() <= 25) goto L19;
            return;
        L19:
            Iterator<b> r2 = g.a(r9, r10, r4, 0, -1, this.f).iterator();
        L21:
            if (r2.hasNext() == false) goto L26;
            a(r2.next(), r10, r9);
            goto L21
        L26:
            return;
        L14:
            if (Intrinsics.c(r9.a(), this.f) == true) goto L16;
            return;
        L8:
            if (r0.length() == 0) goto L11;
            r1 = false;
            goto L12
        L25:
            return;
        }

        private final void f() {
            List<EventBinding> r0 = this.b;
            if (r0 != null) goto L6;
            return;
        L6:
            if (this.a.get() == null) goto L13;
            int r1 = 0;
            int r2 = r0.size() - 1;
            if (r2 < 0) goto L15;
        L9:
            int r3 = r1 + 1;
            e(r0.get(r1), this.a.get());
            if (r3 > r2) goto L17;
            r1 = r3;
            goto L9
        L17:
            return;
        L15:
            return;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            f();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L29;
            return;
        L29:
        L26:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L30;
            return;
        L30:
            t r0 = FetchedAppSettingsManager.f(w.m());     // Catch: Throwable -> L23
            if (r0 != null) goto L11;
            return;
        L11:
            if (r0.c() == false) goto L33;
            List<EventBinding> r1 = EventBinding.j.b(r0.f());     // Catch: Throwable -> L23
            this.b = r1;     // Catch: Throwable -> L23
            if (r1 == null) goto L34;
            View r2 = this.a.get();     // Catch: Throwable -> L23
            if (r2 != null) goto L18;
            return;
        L18:
            ViewTreeObserver r3 = r2.getViewTreeObserver();     // Catch: Throwable -> L23
            if (r3.isAlive() == false) goto L21;
            r3.addOnGlobalLayoutListener(this);     // Catch: Throwable -> L23
            r3.addOnScrollChangedListener(this);     // Catch: Throwable -> L23
        L21:
            f();     // Catch: Throwable -> L23
            return;
        L34:
            return;
        L33:
            return;
        L23:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L26
        }
    }

    static {
        f = new a(null);
        g = g.class.getCanonicalName();
    }

    private g() {
        this.a = new Handler(Looper.getMainLooper());
        Set<Activity> r0 = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(r0, "newSetFromMap(WeakHashMap())");
        this.b = r0;
        this.c = new LinkedHashSet();
        this.d = new HashSet();
        this.e = new HashMap();
    }

    public /* synthetic */ g(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void a(g r0) {
        j(r0);
    }

    public static final /* synthetic */ g b() {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return null;
    L10:
        return h;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
        return null;
    }

    public static final /* synthetic */ String c() {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return null;
    L10:
        return g;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
        return null;
    }

    public static final /* synthetic */ void d(g r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return;
    L10:
        h = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
    }

    private final void g() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        Iterator<Activity> r0 = this.b.iterator();     // Catch: Throwable -> L13
    L7:
        if (r0.hasNext() == false) goto L12;
        Activity r1 = r0.next();     // Catch: Throwable -> L13
        if (r1 == null) goto L7;
        View r2 = com.facebook.appevents.internal.g.e(r1);     // Catch: Throwable -> L13
        String r3 = r1.getClass().getSimpleName();     // Catch: Throwable -> L13
        Handler r4 = this.a;     // Catch: Throwable -> L13
        HashSet<String> r5 = this.d;     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r3, "activityName");     // Catch: Throwable -> L13
        c r6 = new c(r2, r4, r5, r3);     // Catch: Throwable -> L13
        this.c.add(r6);     // Catch: Throwable -> L13
        goto L7
    L12:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void i() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L8;
        g();     // Catch: Throwable -> L10
        return;
    L8:
        this.a.post(new f(this));     // Catch: Throwable -> L10
    }

    private static final void j(g r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "this$0");     // Catch: Throwable -> L7
        r2.g();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
    }

    @UiThread
    public final void e(@NotNull Activity r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return;
    L21:
        Intrinsics.checkNotNullParameter(r3, "activity");     // Catch: Throwable -> L18
        if (k0.b() == false) goto L9;
        return;
    L9:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L17;
        this.b.add(r3);     // Catch: Throwable -> L18
        this.d.clear();     // Catch: Throwable -> L18
        HashSet<String> r4 = this.e.get(Integer.valueOf(r3.hashCode()));     // Catch: Throwable -> L18
        if (r4 == null) goto L14;
        this.d = r4;     // Catch: Throwable -> L18
    L14:
        i();     // Catch: Throwable -> L18
        return;
    L17:
        throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @UiThread
    public final void f(@NotNull Activity r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "activity");     // Catch: Throwable -> L7
        this.e.remove(Integer.valueOf(r2.hashCode()));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @UiThread
    public final void h(@NotNull Activity r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r3, "activity");     // Catch: Throwable -> L14
        if (k0.b() == false) goto L9;
        return;
    L9:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L13;
        this.b.remove(r3);     // Catch: Throwable -> L14
        this.c.clear();     // Catch: Throwable -> L14
        this.e.put(Integer.valueOf(r3.hashCode()), (HashSet) this.d.clone());     // Catch: Throwable -> L14
        this.d.clear();     // Catch: Throwable -> L14
        return;
    L13:
        throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
