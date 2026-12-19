package com.yy.hiyo.wallet.base.privilege;

import com.yy.hiyo.wallet.base.p;
import com.yy.hiyo.wallet.base.privilege.service.CheckHadService;
import com.yy.hiyo.wallet.base.privilege.service.f;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements p {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final HashMap<String, e<?>> b = null;

    @NotNull
    private static final HashMap<Class<?>, String> c = null;
    private static int d;
    private static Object[] f;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.privilege.a$a, reason: collision with other inner class name */
    public static final class C2458a extends e<CheckHadService> {
        C2458a() {
        }

        @Override // com.yy.hiyo.wallet.base.privilege.a.e
        public /* bridge */ /* synthetic */ CheckHadService a() {
            return c();
        }

        @NotNull
        public CheckHadService c() {
            return new CheckHadService();
        }
    }

    public static final class b extends e<com.yy.hiyo.wallet.base.privilege.service.a> {
        b() {
        }

        @Override // com.yy.hiyo.wallet.base.privilege.a.e
        public /* bridge */ /* synthetic */ com.yy.hiyo.wallet.base.privilege.service.a a() {
            return c();
        }

        @NotNull
        public com.yy.hiyo.wallet.base.privilege.service.a c() {
            return new com.yy.hiyo.wallet.base.privilege.service.a();
        }
    }

    public static final class c extends e<f> {
        c() {
        }

        @Override // com.yy.hiyo.wallet.base.privilege.a.e
        public /* bridge */ /* synthetic */ f a() {
            return c();
        }

        @NotNull
        public f c() {
            return new f();
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static abstract class e<T> {
        private int a;

        public e() {
            this.a = a.c();
            a.d(a.c() + 1);
        }

        public abstract T a();

        @Nullable
        public final T b() {
            Object[] r0 = a.b();
            Object[] r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("serviceCache");
            r0 = null;
        L5:
            monitor-enter(r0);
            int r2 = this.a;     // Catch: Throwable -> L25
            Object[] r3 = a.b();     // Catch: Throwable -> L25
            if (r3 != null) goto L10;
            Intrinsics.x("serviceCache");     // Catch: Throwable -> L25
            r3 = null;
        L10:
            if (r2 < r3.length) goto L13;
            monitor-exit(r0);
            return null;
        L13:
            Object[] r4 = a.b();     // Catch: Throwable -> L25
            if (r4 != null) goto L16;
            Intrinsics.x("serviceCache");     // Catch: Throwable -> L25
            r4 = null;
        L16:
            T r5 = (T) r4[this.a];
            if (r5 != null) goto L23;
            r5 = a();     // Catch: Throwable -> L25
            Object[] r6 = a.b();     // Catch: Throwable -> L25
            if (r6 != null) goto L21;
            Intrinsics.x("serviceCache");     // Catch: Throwable -> L25
        L22:
            r1[this.a] = r5;     // Catch: Throwable -> L25
            goto L23
        L21:
            r1 = r6;
        L23:
            monitor-exit(r0);
            return r5;
        L25:
            th = move-exception;
            throw th;
        }
    }

    static {
        a = new d(null);
        b = new HashMap();
        c = new HashMap();
    }

    public a() {
        h("CheckHadService", CheckHadService.class, new C2458a());
        h("ChatBubbleService", com.yy.hiyo.wallet.base.privilege.service.a.class, new b());
        h("NobleColorService", f.class, new c());
        f = new Object[d];
    }

    public static final /* synthetic */ Object[] b() {
        return f;
    }

    public static final /* synthetic */ int c() {
        return d;
    }

    public static final /* synthetic */ void d(int r0) {
        d = r0;
    }

    private final <T> String f(Class<T> r2) {
        return c.get(r2);
    }

    private final <T> void h(String r2, Class<T> r3, e<T> r4) {
        c.put(r3, r2);
        b.put(r2, r4);
    }

    @Override // com.yy.hiyo.wallet.base.p
    @Nullable
    public <T extends p.a> T U(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        String r3 = f(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return (T) e(r3);
    }

    @Nullable
    public <T extends p.a> T e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        e<?> r3 = b.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return (T) r3.b();
    }
}
