package com.hiyo.webviewx;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final C0518b n = null;

    @NotNull
    private final Context a;

    @NotNull
    private final i b;

    @NotNull
    private final g c;
    private final boolean d;

    @NotNull
    private final h e;

    @NotNull
    private final f f;
    private final boolean g;
    private final long h;

    @NotNull
    private final String i;

    @NotNull
    private final j j;

    @NotNull
    private final Executor k;
    private final boolean l;
    private final boolean m;

    @Metadata
    public static final class a {

        @NotNull
        private final Context a;

        @NotNull
        private i b;

        @Nullable
        private g c;
        private boolean d;

        @NotNull
        private h e;

        @NotNull
        private f f;
        private boolean g;
        private long h;

        @NotNull
        private String i;

        @NotNull
        private j j;

        @NotNull
        private Executor k;
        private boolean l;
        private boolean m;

        public a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            this.a = r3;
            this.b = new e();
            this.e = h.j.a().b();
            this.f = new c();
            this.g = true;
            this.h = -1;
            this.i = "";
            this.j = j.d.a().a();
            this.k = new d();
        }

        @NotNull
        public final b a() {
            Context r2 = this.a;
            i r3 = this.b;
            g r4 = this.c;
            if (r4 == null) goto L7;
            return new b(r2, r3, r4, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, null);
        L7:
            throw new NullPointerException("http client is null");
        }

        @NotNull
        public final a b(boolean r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a c(boolean r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final a d(boolean r1) {
            this.l = r1;
            return this;
        }

        @NotNull
        public final a e(boolean r1) {
            this.m = r1;
            return this;
        }

        @NotNull
        public final a f(@NotNull f r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.f = r2;
            return this;
        }

        @NotNull
        public final a g(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a h(@NotNull h r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.e = r2;
            return this;
        }

        @NotNull
        public final a i(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a j(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.i = r2;
            return this;
        }

        @NotNull
        public final a k(long r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final a l(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.j = r2;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.hiyo.webviewx.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0518b {
        private C0518b() {
        }

        public /* synthetic */ C0518b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new a(r2);
        }
    }

    @Metadata
    private static final class c implements f {
        public c() {
        }

        @Override // com.hiyo.webviewx.b.f
        public void a(@NotNull String r2, @NotNull Map<String, String> r3) {
            Intrinsics.checkNotNullParameter(r2, "act");
            Intrinsics.checkNotNullParameter(r3, "properties");
        }
    }

    @Metadata
    private static final class d implements Executor {
        private final ExecutorService a;

        public d() {
            this.a = com.yy.base.taskexecutor.hook.a.i(new com.hiyo.webviewx.c(), "\u200bcom.hiyo.webviewx.WebViewXConfig$DefaultExecutor", "com.hiyo.webviewx.WebViewXConfig$DefaultExecutor#<init>");
        }

        public static /* synthetic */ Thread a(Runnable r0) {
            return b(r0);
        }

        private static final Thread b(Runnable r3) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r3, "\u200bcom.hiyo.webviewx.WebViewXConfig$DefaultExecutor", "com.hiyo.webviewx.WebViewXConfig$DefaultExecutor#executor$lambda-1");
            r0.setName(com.yy.base.taskexecutor.hook.f.f("webviewx_default", "\u200bcom.hiyo.webviewx.WebViewXConfig$DefaultExecutor"));
            return r0;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@Nullable Runnable r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            this.a.execute(r2);
        }
    }

    @Metadata
    public static final class e implements i {
        public e() {
        }

        @Override // com.hiyo.webviewx.b.i
        public void a(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Log.w(r2, r3, r4);
        }

        @Override // com.hiyo.webviewx.b.i
        public void debug(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.hiyo.webviewx.b.i
        public void info(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Log.i(r2, r3);
        }
    }

    @Metadata
    public interface f {
        void a(@NotNull String r1, @NotNull Map<String, String> r2);
    }

    @Metadata
    public interface g {

        @Metadata
        public static final class a {

            @NotNull
            public static final C0520b h = null;

            @NotNull
            private final String a;

            @NotNull
            private final String b;

            @NotNull
            private final Map<String, String> c;

            @Nullable
            private final String d;
            private final boolean e;

            @NotNull
            private final String f;
            private final long g;

            /* JADX INFO: renamed from: com.hiyo.webviewx.b$g$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C0519a {

                @NotNull
                private final String a;

                @NotNull
                private String b;

                @NotNull
                private Map<String, String> c;

                @Nullable
                private String d;
                private boolean e;

                @NotNull
                private String f;
                private long g;

                public C0519a(@NotNull String r3) {
                    Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
                    this.a = r3;
                    this.b = "get";
                    this.c = j0.h();
                    this.e = true;
                    this.f = "";
                    this.g = -1;
                }

                @NotNull
                public final a a() {
                    String r1 = this.a;
                    String r2 = this.b;
                    String r4 = this.d;
                    return new a(r1, r2, this.c, r4, this.e, this.f, this.g, null);
                }

                @NotNull
                public final C0519a b(boolean r1) {
                    this.e = r1;
                    return this;
                }

                @NotNull
                public final C0519a c(@NotNull Map<String, String> r2) {
                    Intrinsics.checkNotNullParameter(r2, "value");
                    this.c = r2;
                    return this;
                }

                @NotNull
                public final C0519a d(@NotNull String r2, @Nullable String r3) {
                    Intrinsics.checkNotNullParameter(r2, "methodValue");
                    this.b = r2;
                    this.d = r3;
                    return this;
                }

                @NotNull
                public final C0519a e(@NotNull String r2) {
                    Intrinsics.checkNotNullParameter(r2, "value");
                    this.f = r2;
                    return this;
                }

                @NotNull
                public final C0519a f(long r1) {
                    this.g = r1;
                    return this;
                }
            }

            /* JADX INFO: renamed from: com.hiyo.webviewx.b$g$a$b, reason: collision with other inner class name */
            @Metadata
            public static final class C0520b {
                private C0520b() {
                }

                public /* synthetic */ C0520b(DefaultConstructorMarker r1) {
                    this();
                }

                @NotNull
                public final C0519a a(@NotNull String r2) {
                    Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
                    return new C0519a(r2);
                }
            }

            static {
                h = new C0520b(null);
            }

            private a(String r1, String r2, Map<String, String> r3, String r4, boolean r5, String r6, long r7) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            public /* synthetic */ a(String r1, String r2, Map r3, String r4, boolean r5, String r6, long r7, DefaultConstructorMarker r9) {
                this(r1, r2, r3, r4, r5, r6, r7);
            }

            @Nullable
            public final String a() {
                return this.d;
            }

            public final boolean b() {
                return this.e;
            }

            @NotNull
            public final Map<String, String> c() {
                return this.c;
            }

            @NotNull
            public final String d() {
                return this.b;
            }

            @NotNull
            public final String e() {
                return this.f;
            }

            public final long f() {
                return this.g;
            }

            @NotNull
            public final String g() {
                return this.a;
            }
        }

        /* JADX INFO: renamed from: com.hiyo.webviewx.b$g$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0521b {

            @NotNull
            public static final C0522b g = null;
            private final int a;

            @NotNull
            private final String b;

            @NotNull
            private final Map<String, String> c;

            @Nullable
            private final c d;
            private final boolean e;
            private final boolean f;

            /* JADX INFO: renamed from: com.hiyo.webviewx.b$g$b$a */
            @Metadata
            public static final class a {
                private final int a;

                @NotNull
                private Map<String, String> b;

                @Nullable
                private c c;

                @NotNull
                private String d;
                private boolean e;

                public a(int r1) {
                    this.a = r1;
                    this.b = j0.h();
                    this.d = "";
                }

                @NotNull
                public final a a(@NotNull c r2) {
                    Intrinsics.checkNotNullParameter(r2, "value");
                    this.c = r2;
                    return this;
                }

                @NotNull
                public final C0521b b() {
                    return new C0521b(this.a, this.d, this.b, this.c, this.e, null);
                }

                @NotNull
                public final a c(@NotNull Map<String, String> r2) {
                    Intrinsics.checkNotNullParameter(r2, "value");
                    this.b = r2;
                    return this;
                }

                @NotNull
                public final a d(boolean r1) {
                    this.e = r1;
                    return this;
                }
            }

            /* JADX INFO: renamed from: com.hiyo.webviewx.b$g$b$b, reason: collision with other inner class name */
            @Metadata
            public static final class C0522b {
                private C0522b() {
                }

                public /* synthetic */ C0522b(DefaultConstructorMarker r1) {
                    this();
                }

                @NotNull
                public final a a(int r2) {
                    return new a(r2);
                }
            }

            static {
                g = new C0522b(null);
            }

            private C0521b(int r1, String r2, Map<String, String> r3, c r4, boolean r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                boolean r6 = false;
                if (200 <= r1) goto L5;
            L7:
                this.f = r6;
                return;
            L5:
                if (r1 >= 300) goto L7;
                r6 = true;
                goto L7
            }

            public /* synthetic */ C0521b(int r1, String r2, Map r3, c r4, boolean r5, DefaultConstructorMarker r6) {
                this(r1, r2, r3, r4, r5);
            }

            @Nullable
            public final c a() {
                return this.d;
            }

            public final int b() {
                return this.a;
            }

            @NotNull
            public final Map<String, String> c() {
                return this.c;
            }

            @NotNull
            public final String d() {
                return this.b;
            }

            public final boolean e() {
                return this.e;
            }

            public final boolean f() {
                return this.f;
            }
        }

        @Metadata
        public interface c extends Closeable {
            @NotNull
            String T();

            @Nullable
            InputStream byteStream();

            @NotNull
            String encoding();

            @NotNull
            String string();
        }

        @NotNull
        C0521b a(@NotNull a r1) throws Exception;
    }

    @Metadata
    public static final class h {

        @NotNull
        public static final C0523b j = null;
        private final boolean a;
        private final boolean b;
        private final int c;

        @NotNull
        private final List<String> d;

        @NotNull
        private final List<String> e;
        private final boolean f;

        @NotNull
        private final List<String> g;

        @NotNull
        private final List<String> h;
        private final boolean i;

        @Metadata
        public static final class a {
            private boolean a;
            private boolean b;
            private int c;

            @NotNull
            private List<String> d;

            @NotNull
            private List<String> e;
            private boolean f;

            @NotNull
            private List<String> g;

            @NotNull
            private List<String> h;
            private boolean i;

            public a() {
                this.b = true;
                this.c = 10;
                this.d = r.m();
                this.e = r.m();
                this.f = true;
                this.g = r.m();
                this.h = r.m();
            }

            @NotNull
            public final a a(@NotNull List<String> r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.e = r2;
                return this;
            }

            @NotNull
            public final h b() {
                return new h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, null);
            }

            @NotNull
            public final a c(boolean r2) {
                if (r2 == true) goto L4;
            L6:
                boolean r3 = false;
            L7:
                this.a = r3;
                return this;
            L4:
                if (Build.VERSION.SDK_INT < 23) goto L6;
                r3 = true;
                goto L7
            }

            @NotNull
            public final a d(boolean r1) {
                this.i = r1;
                return this;
            }

            @NotNull
            public final a e(boolean r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final a f(int r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final a g(boolean r1) {
                this.f = r1;
                return this;
            }

            @NotNull
            public final a h(@NotNull List<String> r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.h = r2;
                return this;
            }

            @NotNull
            public final a i(@NotNull List<String> r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.g = r2;
                return this;
            }

            @NotNull
            public final a j(@NotNull List<String> r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.d = r2;
                return this;
            }
        }

        /* JADX INFO: renamed from: com.hiyo.webviewx.b$h$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0523b {
            private C0523b() {
            }

            public /* synthetic */ C0523b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final a a() {
                return new a();
            }
        }

        static {
            j = new C0523b(null);
        }

        private h(boolean r1, boolean r2, int r3, List<String> r4, List<String> r5, boolean r6, List<String> r7, List<String> r8, boolean r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        public /* synthetic */ h(boolean r1, boolean r2, int r3, List r4, List r5, boolean r6, List r7, List r8, boolean r9, DefaultConstructorMarker r10) {
            this(r1, r2, r3, r4, r5, r6, r7, r8, r9);
        }

        @NotNull
        public final List<String> a() {
            return this.e;
        }

        public final boolean b() {
            return this.a;
        }

        public final boolean c() {
            return this.i;
        }

        public final boolean d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public final boolean f() {
            return this.f;
        }

        @NotNull
        public final List<String> g() {
            return this.h;
        }

        @NotNull
        public final List<String> h() {
            return this.g;
        }

        @NotNull
        public final List<String> i() {
            return this.d;
        }
    }

    @Metadata
    public interface i {

        @Metadata
        public static final class a {
            public static /* synthetic */ void a(i r0, String r1, String r2, Throwable r3, int r4, Object r5) {
                if (r5 != null) goto L9;
                if ((r4 & 4) == 0) goto L6;
                r3 = null;
            L6:
                r0.a(r1, r2, r3);
                return;
            L9:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
            }
        }

        void a(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3);

        void debug(@NotNull String r1, @NotNull String r2);

        void info(@NotNull String r1, @NotNull String r2);
    }

    @Metadata
    public static final class j {

        @NotNull
        public static final C0524b d = null;
        private final boolean a;
        private final int b;
        private final int c;

        @Metadata
        public static final class a {
            private boolean a;
            private int b;
            private int c;

            public a() {
                this.b = 1;
                this.c = Integer.MAX_VALUE;
            }

            @NotNull
            public final j a() {
                return new j(this.a, this.b, this.c, null);
            }

            @NotNull
            public final a b(boolean r1) {
                this.a = r1;
                return this;
            }

            @NotNull
            public final a c(int r1) {
                if (r1 <= 0) goto L4;
                this.c = r1;
            L4:
                return this;
            }
        }

        /* JADX INFO: renamed from: com.hiyo.webviewx.b$j$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0524b {
            private C0524b() {
            }

            public /* synthetic */ C0524b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final a a() {
                return new a();
            }
        }

        static {
            d = new C0524b(null);
        }

        private j(boolean r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ j(boolean r1, int r2, int r3, DefaultConstructorMarker r4) {
            this(r1, r2, r3);
        }

        public final boolean a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }
    }

    static {
        n = new C0518b(null);
    }

    private b(Context r1, i r2, g r3, boolean r4, h r5, f r6, boolean r7, long r8, String r10, j r11, Executor r12, boolean r13, boolean r14) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
    }

    public /* synthetic */ b(Context r1, i r2, g r3, boolean r4, h r5, f r6, boolean r7, long r8, String r10, j r11, Executor r12, boolean r13, boolean r14, DefaultConstructorMarker r15) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14);
    }

    @NotNull
    public final Context a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.g;
    }

    public final boolean d() {
        return this.l;
    }

    public final boolean e() {
        return this.m;
    }

    @NotNull
    public final f f() {
        return this.f;
    }

    @NotNull
    public final g g() {
        return this.c;
    }

    @NotNull
    public final h h() {
        return this.e;
    }

    @NotNull
    public final i i() {
        return this.b;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    public final long k() {
        return this.h;
    }

    @NotNull
    public final j l() {
        return this.j;
    }
}
