package com.facebook.appevents.iap;

import android.content.Context;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class h {

    @NotNull
    public static final b s = null;

    @NotNull
    private static final AtomicBoolean t = null;

    @Nullable
    private static h u;

    @NotNull
    private static final AtomicBoolean v = null;

    @NotNull
    private static final Map<String, JSONObject> w = null;

    @NotNull
    private static final Map<String, JSONObject> x = null;

    @NotNull
    private final Context a;

    @NotNull
    private final Object b;

    @NotNull
    private final Class<?> c;

    @NotNull
    private final Class<?> d;

    @NotNull
    private final Class<?> e;

    @NotNull
    private final Class<?> f;

    @NotNull
    private final Class<?> g;

    @NotNull
    private final Class<?> h;

    @NotNull
    private final Class<?> i;

    @NotNull
    private final Method j;

    @NotNull
    private final Method k;

    @NotNull
    private final Method l;

    @NotNull
    private final Method m;

    @NotNull
    private final Method n;

    @NotNull
    private final Method o;

    @NotNull
    private final Method p;

    @NotNull
    private final l q;

    @NotNull
    private final Set<String> r;

    @Metadata
    public static final class a implements InvocationHandler {
        public a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r3, @NotNull Method r4, @Nullable Object[] r5) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
            return null;
        L15:
            Intrinsics.checkNotNullParameter(r3, "proxy");     // Catch: Throwable -> L12
            Intrinsics.checkNotNullParameter(r4, "m");     // Catch: Throwable -> L12
            if (Intrinsics.c(r4.getName(), "onBillingSetupFinished") == false) goto L8;
            h.s.f().set(true);     // Catch: Throwable -> L12
        L11:
            return null;
        L8:
            String r6 = r4.getName();     // Catch: Throwable -> L12
            Intrinsics.checkNotNullExpressionValue(r6, "m.name");     // Catch: Throwable -> L12
            if (kotlin.text.h.y(r6, "onBillingServiceDisconnected", false, 2, null) == false) goto L11;
            h.s.f().set(false);     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        private final Object a(Context r11, Class<?> r12) {
            Class<?> r0 = m.a("com.android.billingclient.api.BillingClient$Builder");
            Class<?> r1 = m.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (r0 == null) goto L23;
            if (r1 == null) goto L27;
            Method r4 = m.d(r12, "newBuilder", new Class[]{Context.class});
            Method r5 = m.d(r0, "enablePendingPurchases", new Class[0]);
            Method r7 = m.d(r0, "setListener", new Class[]{r1});
            Method r8 = m.d(r0, "build", new Class[0]);
            if (r4 == null) goto L24;
            if (r5 == null) goto L25;
            if (r7 == null) goto L26;
            if (r8 == null) goto L28;
            Object r13 = m.e(r12, r4, null, new Object[]{r11});
            if (r13 != null) goto L15;
            return null;
        L15:
            Object r14 = m.e(r0, r7, r13, new Object[]{Proxy.newProxyInstance(r1.getClassLoader(), new Class[]{r1}, new d())});
            if (r14 != null) goto L18;
            return null;
        L18:
            Object r15 = m.e(r0, r5, r14, new Object[0]);
            if (r15 != null) goto L22;
            return null;
        L22:
            return m.e(r0, r8, r15, new Object[0]);
        L28:
            return null;
        L26:
            return null;
        L25:
            return null;
        L24:
            return null;
        L27:
            return null;
        L23:
            return null;
        }

        private final void b(Context r23) {
            l r19 = l.g.b();
            if (r19 != null) goto L5;
            return;
        L5:
            Class<?> r5 = m.a("com.android.billingclient.api.BillingClient");
            Class<?> r7 = m.a("com.android.billingclient.api.Purchase");
            Class<?> r6 = m.a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class<?> r8 = m.a("com.android.billingclient.api.SkuDetails");
            Class<?> r9 = m.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class<?> r10 = m.a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class<?> r11 = m.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (r5 == null) goto L35;
            if (r6 == null) goto L35;
            if (r7 == null) goto L35;
            if (r8 == null) goto L35;
            if (r10 == null) goto L35;
            if (r9 == null) goto L35;
            if (r11 == null) goto L35;
            Method r12 = m.d(r5, "queryPurchases", new Class[]{String.class});
            Method r13 = m.d(r6, "getPurchasesList", new Class[0]);
            Method r14 = m.d(r7, "getOriginalJson", new Class[0]);
            Method r15 = m.d(r8, "getOriginalJson", new Class[0]);
            Method r16 = m.d(r9, "getOriginalJson", new Class[0]);
            Method r1 = m.d(r5, "querySkuDetailsAsync", new Class[]{r19.e(), r10});
            Method r18 = m.d(r5, "queryPurchaseHistoryAsync", new Class[]{String.class, r11});
            if (r12 == null) goto L33;
            if (r13 == null) goto L33;
            if (r14 == null) goto L33;
            if (r15 == null) goto L33;
            if (r16 == null) goto L33;
            if (r1 == null) goto L33;
            if (r18 == null) goto L33;
            Object r4 = a(r23, r5);
            if (r4 != null) goto L26;
            return;
        L26:
            h.m(new h(r23, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r1, r18, r19, null));
            h r2 = h.g();
            if (r2 == null) goto L31;
            h.n(r2);
            return;
        L31:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
        L33:
            return;
        }

        @JvmStatic
        @Nullable
        public final synchronized h c(@NotNull Context r2) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Throwable -> L11
            if (h.f().get() == false) goto L8;
            h r3 = h.g();     // Catch: Throwable -> L11
            monitor-exit(this);
            return r3;
        L8:
            b(r2);     // Catch: Throwable -> L11
            h.f().set(true);     // Catch: Throwable -> L11
            h r4 = h.g();     // Catch: Throwable -> L11
            monitor-exit(this);
            return r4;
        L11:
            th = move-exception;
            throw th;
        }

        @NotNull
        public final Map<String, JSONObject> d() {
            return h.h();
        }

        @NotNull
        public final Map<String, JSONObject> e() {
            return h.k();
        }

        @NotNull
        public final AtomicBoolean f() {
            return h.l();
        }
    }

    @Metadata
    public final class c implements InvocationHandler {

        @NotNull
        private Runnable a;
        final /* synthetic */ h b;

        public c(@NotNull h r2, Runnable r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "runnable");
            this.b = r2;
            this.a = r3;
        }

        private final void a(List<?> r6) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
            return;
        L27:
            Iterator<?> r7 = r6.iterator();     // Catch: Throwable -> L21
        L7:
            if (r7.hasNext() == false) goto L19;
            Object r1 = r7.next();     // Catch: Throwable -> L21
            m r2 = m.a;     // Catch: Exception -> L24 Throwable -> L21
            Object r3 = m.e(h.i(this.b), h.c(this.b), r1, new Object[0]);     // Catch: Exception -> L24 Throwable -> L21
            if ((r3 instanceof String) == false) goto L12;
            String r4 = (String) r3;     // Catch: Exception -> L24 Throwable -> L21
        L13:
            if (r4 == null) goto L7;
            JSONObject r5 = new JSONObject(r4);     // Catch: Exception -> L24 Throwable -> L21
            r5.put("packageName", h.b(this.b).getPackageName());     // Catch: Exception -> L24 Throwable -> L21
            if (r5.has("productId") == false) goto L7;
            String r8 = r5.getString("productId");     // Catch: Exception -> L24 Throwable -> L21
            h.e(this.b).add(r8);     // Catch: Exception -> L24 Throwable -> L21
            Map<String, JSONObject> r9 = h.s.d();     // Catch: Exception -> L24 Throwable -> L21
            Intrinsics.checkNotNullExpressionValue(r8, "skuID");     // Catch: Exception -> L24 Throwable -> L21
            r9.put(r8, r5);     // Catch: Exception -> L24 Throwable -> L21
            goto L7
        L12:
            r4 = null;
            goto L13
        L19:
            this.a.run();     // Catch: Throwable -> L21
            return;
        L21:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r3, @NotNull Method r4, @Nullable Object[] r5) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return null;
        L18:
            Intrinsics.checkNotNullParameter(r3, "proxy");     // Catch: Throwable -> L15
            Intrinsics.checkNotNullParameter(r4, "method");     // Catch: Throwable -> L15
            if (Intrinsics.c(r4.getName(), "onPurchaseHistoryResponse") == false) goto L14;
            if (r5 != null) goto L9;
            Object r6 = null;
        L10:
            if (r6 == null) goto L14;
            if ((r6 instanceof List) == false) goto L14;
            a((List) r6);     // Catch: Throwable -> L15
            goto L14
        L9:
            r6 = r5[1];     // Catch: Throwable -> L15
        L14:
            return null;
        L15:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }
    }

    @Metadata
    public static final class d implements InvocationHandler {
        public d() {
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r2, @NotNull Method r3, @Nullable Object[] r4) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return null;
        L10:
            Intrinsics.checkNotNullParameter(r2, "proxy");     // Catch: Throwable -> L7
            Intrinsics.checkNotNullParameter(r3, "m");     // Catch: Throwable -> L7
            return null;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }
    }

    @Metadata
    public final class e implements InvocationHandler {

        @NotNull
        private Runnable a;
        final /* synthetic */ h b;

        public e(@NotNull h r2, Runnable r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "runnable");
            this.b = r2;
            this.a = r3;
        }

        public final void a(@NotNull List<?> r6) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L25;
            return;
        L25:
            Intrinsics.checkNotNullParameter(r6, "skuDetailsObjectList");     // Catch: Throwable -> L21
            Iterator<?> r7 = r6.iterator();     // Catch: Throwable -> L21
        L7:
            if (r7.hasNext() == false) goto L19;
            Object r1 = r7.next();     // Catch: Throwable -> L21
            m r2 = m.a;     // Catch: Exception -> L24 Throwable -> L21
            Object r3 = m.e(h.j(this.b), h.d(this.b), r1, new Object[0]);     // Catch: Exception -> L24 Throwable -> L21
            if ((r3 instanceof String) == false) goto L12;
            String r4 = (String) r3;     // Catch: Exception -> L24 Throwable -> L21
        L13:
            if (r4 == null) goto L7;
            JSONObject r5 = new JSONObject(r4);     // Catch: Exception -> L24 Throwable -> L21
            if (r5.has("productId") == false) goto L7;
            String r8 = r5.getString("productId");     // Catch: Exception -> L24 Throwable -> L21
            Map<String, JSONObject> r9 = h.s.e();     // Catch: Exception -> L24 Throwable -> L21
            Intrinsics.checkNotNullExpressionValue(r8, "skuID");     // Catch: Exception -> L24 Throwable -> L21
            r9.put(r8, r5);     // Catch: Exception -> L24 Throwable -> L21
            goto L7
        L12:
            r4 = null;
            goto L13
        L19:
            this.a.run();     // Catch: Throwable -> L21
            return;
        L21:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r3, @NotNull Method r4, @Nullable Object[] r5) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return null;
        L18:
            Intrinsics.checkNotNullParameter(r3, "proxy");     // Catch: Throwable -> L15
            Intrinsics.checkNotNullParameter(r4, "m");     // Catch: Throwable -> L15
            if (Intrinsics.c(r4.getName(), "onSkuDetailsResponse") == false) goto L14;
            if (r5 != null) goto L9;
            Object r6 = null;
        L10:
            if (r6 == null) goto L14;
            if ((r6 instanceof List) == false) goto L14;
            a((List) r6);     // Catch: Throwable -> L15
            goto L14
        L9:
            r6 = r5[1];     // Catch: Throwable -> L15
        L14:
            return null;
        L15:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }
    }

    static {
        s = new b(null);
        t = new AtomicBoolean(false);
        v = new AtomicBoolean(false);
        w = new ConcurrentHashMap();
        x = new ConcurrentHashMap();
    }

    private h(Context r3, Object r4, Class<?> r5, Class<?> r6, Class<?> r7, Class<?> r8, Class<?> r9, Class<?> r10, Class<?> r11, Method r12, Method r13, Method r14, Method r15, Method r16, Method r17, Method r18, l r19) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
        this.l = r14;
        this.m = r15;
        this.n = r16;
        this.o = r17;
        this.p = r18;
        this.q = r19;
        this.r = new CopyOnWriteArraySet();
    }

    public /* synthetic */ h(Context r1, Object r2, Class r3, Class r4, Class r5, Class r6, Class r7, Class r8, Class r9, Method r10, Method r11, Method r12, Method r13, Method r14, Method r15, Method r16, l r17, DefaultConstructorMarker r18) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public static /* synthetic */ void a(h r0, Runnable r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ Context b(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Method c(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.n;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Method d(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.m;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Set e(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.r;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ AtomicBoolean f() {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return t;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ h g() {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return u;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Map h() {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return w;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Class i(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.g;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Class j(h r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return r3.f;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ Map k() {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return x;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ AtomicBoolean l() {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        return v;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    public static final /* synthetic */ void m(h r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return;
    L10:
        u = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    public static final /* synthetic */ void n(h r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return;
    L10:
        r2.t();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    private static final void q(h r4, Runnable r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r4, "this$0");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "$queryPurchaseHistoryRunnable");     // Catch: Throwable -> L7
        r4.s("inapp", new ArrayList(r4.r), r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    private final void r(String r7, Runnable r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Object r9 = Proxy.newProxyInstance(this.i.getClassLoader(), new Class[]{this.i}, new c(this, r8));     // Catch: Throwable -> L7
        m r0 = m.a;     // Catch: Throwable -> L7
        m.e(this.c, this.p, this.b, new Object[]{r7, r9});     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void s(String r6, List<String> r7, Runnable r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Object r9 = Proxy.newProxyInstance(this.h.getClassLoader(), new Class[]{this.h}, new e(this, r8));     // Catch: Throwable -> L7
        Object r10 = this.q.d(r6, r7);     // Catch: Throwable -> L7
        m r11 = m.a;     // Catch: Throwable -> L7
        m.e(this.c, this.o, this.b, new Object[]{r10, r9});     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void t() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        Class<?> r0 = m.a("com.android.billingclient.api.BillingClientStateListener");     // Catch: Throwable -> L13
        if (r0 != null) goto L8;
        return;
    L8:
        Method r1 = m.d(this.c, "startConnection", new Class[]{r0});     // Catch: Throwable -> L13
        if (r1 != null) goto L11;
        return;
    L11:
        Object r2 = Proxy.newProxyInstance(r0.getClassLoader(), new Class[]{r0}, new a());     // Catch: Throwable -> L13
        m.e(this.c, r1, this.b, new Object[]{r2});     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void o(@NotNull String r10, @NotNull Runnable r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L32;
        return;
    L32:
        Intrinsics.checkNotNullParameter(r10, "skuType");     // Catch: Throwable -> L26
        Intrinsics.checkNotNullParameter(r11, "querySkuRunnable");     // Catch: Throwable -> L26
        m r1 = m.a;     // Catch: Throwable -> L26
        Object r2 = m.e(this.d, this.k, m.e(this.c, this.j, this.b, new Object[]{"inapp"}), new Object[0]);     // Catch: Throwable -> L26
        if ((r2 instanceof List) == false) goto L9;
        List r3 = (List) r2;     // Catch: Throwable -> L26
    L10:
        if (r3 != null) goto L30;
        return;
    L30:
        ArrayList r4 = new ArrayList();     // Catch: JSONException -> L29 Throwable -> L26
        Iterator r5 = r3.iterator();     // Catch: JSONException -> L29 Throwable -> L26
    L14:
        if (r5.hasNext() == false) goto L24;
        Object r6 = r5.next();     // Catch: JSONException -> L29 Throwable -> L26
        m r7 = m.a;     // Catch: JSONException -> L29 Throwable -> L26
        Object r8 = m.e(this.e, this.l, r6, new Object[0]);     // Catch: JSONException -> L29 Throwable -> L26
        if ((r8 instanceof String) == false) goto L18;
        String r9 = (String) r8;     // Catch: JSONException -> L29 Throwable -> L26
    L19:
        if (r9 == null) goto L14;
        JSONObject r12 = new JSONObject(r9);     // Catch: JSONException -> L29 Throwable -> L26
        if (r12.has("productId") == false) goto L14;
        String r13 = r12.getString("productId");     // Catch: JSONException -> L29 Throwable -> L26
        r4.add(r13);     // Catch: JSONException -> L29 Throwable -> L26
        Map<String, JSONObject> r14 = w;     // Catch: JSONException -> L29 Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r13, "skuID");     // Catch: JSONException -> L29 Throwable -> L26
        r14.put(r13, r12);     // Catch: JSONException -> L29 Throwable -> L26
        goto L14
    L18:
        r9 = null;
        goto L19
    L24:
        s(r10, r4, r11);     // Catch: JSONException -> L29 Throwable -> L26
        return;
    L41:
        return;
    L9:
        r3 = null;
    L26:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void p(@NotNull String r2, @NotNull final Runnable r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "skuType");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "queryPurchaseHistoryRunnable");     // Catch: Throwable -> L7
        r(r2, new g(this, r3));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
