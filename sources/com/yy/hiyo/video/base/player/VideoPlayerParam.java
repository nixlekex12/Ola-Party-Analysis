package com.yy.hiyo.video.base.player;

import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoPlayerParam {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final j<String> g = null;

    @NotNull
    private final String a;
    private final int b;

    @Nullable
    private String c;
    private int d;
    private boolean e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0) {
            return r0.b();
        }

        private final String b() {
            return (String) VideoPlayerParam.a().getValue();
        }
    }

    public static final class b {

        @NotNull
        public static final a a = null;
        private static final int b = 0;
        private static final int c = 0;
        private static final int d = 0;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            public final int a() {
                return b.a();
            }

            public final int b() {
                return b.b();
            }

            public final int c() {
                return b.c();
            }
        }

        static {
            a = new a(null);
            c = 1;
            d = 2;
        }

        public static final /* synthetic */ int a() {
            return d;
        }

        public static final /* synthetic */ int b() {
            return c;
        }

        public static final /* synthetic */ int c() {
            return b;
        }
    }

    public static final class c {

        @NotNull
        public static final a a = null;
        private static final int b = 0;
        private static final int c = 0;
        private static final int d = 0;
        private static final int e = 0;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            public final int a() {
                return c.a();
            }

            public final int b() {
                return c.b();
            }

            public final int c() {
                return c.c();
            }
        }

        static {
            a = new a(null);
            c = 1;
            d = 2;
            e = 100;
        }

        public static final /* synthetic */ int a() {
            return d;
        }

        public static final /* synthetic */ int b() {
            return b;
        }

        public static final /* synthetic */ int c() {
            return e;
        }
    }

    static {
        f = new a(null);
        g = k.b(VideoPlayerParam$Companion$DEFAULT_DIR$2.INSTANCE);
    }

    public VideoPlayerParam(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "uri");
        this.a = r2;
        this.b = r3;
        this.d = b.a.c();
    }

    public static final /* synthetic */ j a() {
        return g;
    }

    @NotNull
    public final String b() {
        String r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        String r2 = a.a(f);
        Intrinsics.checkNotNullExpressionValue(r2, "DEFAULT_DIR");
        return r2;
    L11:
        String r3 = this.c;
        Intrinsics.e(r3);
        return r3;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final boolean f() {
        return this.e;
    }

    public final void g(int r1) {
        this.d = r1;
    }
}
