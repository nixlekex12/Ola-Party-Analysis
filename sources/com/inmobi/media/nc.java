package com.inmobi.media;

import androidx.annotation.WorkerThread;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class nc {

    @NotNull
    public static final nc a = null;

    @NotNull
    public static final kotlin.j b = null;

    @NotNull
    public static final kotlin.j c = null;

    @NotNull
    public static final kotlin.j d = null;

    @NotNull
    public static final kotlin.j e = null;

    @NotNull
    public static final kotlin.j f = null;

    @NotNull
    public static final kotlin.j g = null;

    @NotNull
    public static final kotlin.j h = null;

    public static final class a extends Lambda implements Function0<d0> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public d0 invoke() {
            return new d0();
        }
    }

    public static final class b extends Lambda implements Function0<a1> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public a1 invoke() {
            return new a1();
        }
    }

    public static final class c extends Lambda implements Function0<l2> {
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public l2 invoke() {
            return new l2();
        }
    }

    public static final class d extends Lambda implements Function0<b3> {
        public static final d a = null;

        static {
            a = new d();
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public b3 invoke() {
            return new b3();
        }
    }

    public static final class e extends Lambda implements Function0<v5> {
        public static final e a = null;

        static {
            a = new e();
        }

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public v5 invoke() {
            return new v5();
        }
    }

    public static final class f extends Lambda implements Function0<h7> {
        public static final f a = null;

        static {
            a = new f();
        }

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public h7 invoke() {
            return new h7();
        }
    }

    public static final class g extends Lambda implements Function0<kd> {
        public static final g a = null;

        static {
            a = new g();
        }

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public kd invoke() {
            return new kd();
        }
    }

    static {
        a = new nc();
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.SYNCHRONIZED;
        b = kotlin.k.a(r0, a.a);
        c = kotlin.k.a(r0, b.a);
        d = kotlin.k.a(r0, c.a);
        e = kotlin.k.a(r0, d.a);
        f = kotlin.k.a(r0, e.a);
        g = kotlin.k.a(r0, g.a);
        h = kotlin.k.a(r0, f.a);
    }

    public nc() {
    }

    @WorkerThread
    @NotNull
    public final a1 a() {
        return (a1) c.getValue();
    }

    @WorkerThread
    @NotNull
    public final l2 b() {
        return (l2) d.getValue();
    }

    @WorkerThread
    @NotNull
    public final b3 c() {
        return (b3) e.getValue();
    }

    @WorkerThread
    @NotNull
    public final v5 d() {
        return (v5) f.getValue();
    }

    @WorkerThread
    @NotNull
    public final h7 e() {
        return (h7) h.getValue();
    }

    @WorkerThread
    @NotNull
    public final kd f() {
        return (kd) g.getValue();
    }
}
