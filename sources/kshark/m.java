package kshark;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class m {

    @Metadata
    public static abstract class a extends m {

        /* JADX INFO: renamed from: kshark.m$a$a, reason: collision with other inner class name */
        @Metadata
        public static abstract class AbstractC2811a extends a {

            /* JADX INFO: renamed from: kshark.m$a$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C2812a extends AbstractC2811a {
                private final long a;
                private final int b;
                private final long c;
                private final long d;
                private final long e;
                private final long f;
                private final int g;

                @NotNull
                private final List<b> h;

                @NotNull
                private final List<C2813a> i;

                /* JADX INFO: renamed from: kshark.m$a$a$a$a, reason: collision with other inner class name */
                @Metadata
                public static final class C2813a {
                    private final long a;
                    private final int b;

                    public C2813a(long r1, int r3) {
                        this.a = r1;
                        this.b = r3;
                    }

                    public final long a() {
                        return this.a;
                    }

                    public final int b() {
                        return this.b;
                    }

                    public boolean equals(@Nullable Object r8) {
                        if (this != r8) goto L6;
                        return true;
                    L6:
                        if ((r8 instanceof C2813a) == true) goto L8;
                        return false;
                    L8:
                        C2813a r9 = (C2813a) r8;
                        if (this.a == r9.a) goto L12;
                        return false;
                    L12:
                        if (this.b == r9.b) goto L14;
                        return false;
                    L14:
                        return true;
                    }

                    public int hashCode() {
                        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b;
                    }

                    @NotNull
                    public String toString() {
                        return "FieldRecord(nameStringId=" + this.a + ", type=" + this.b + ')';
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$a$b */
                @Metadata
                public static final class b {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final c0 c;

                    public b(long r2, int r4, @NotNull c0 r5) {
                        Intrinsics.checkNotNullParameter(r5, "value");
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    public final long a() {
                        return this.a;
                    }

                    @NotNull
                    public final c0 b() {
                        return this.c;
                    }

                    public boolean equals(@Nullable Object r8) {
                        if (this != r8) goto L6;
                        return true;
                    L6:
                        if ((r8 instanceof b) == true) goto L8;
                        return false;
                    L8:
                        b r9 = (b) r8;
                        if (this.a == r9.a) goto L12;
                        return false;
                    L12:
                        if (this.b == r9.b) goto L15;
                        return false;
                    L15:
                        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
                        return false;
                    L17:
                        return true;
                    }

                    public int hashCode() {
                        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "StaticFieldRecord(nameStringId=" + this.a + ", type=" + this.b + ", value=" + this.c + ')';
                    }
                }

                public C2812a(long r2, int r4, long r5, long r7, long r9, long r11, int r13, @NotNull List<b> r14, @NotNull List<C2813a> r15) {
                    Intrinsics.checkNotNullParameter(r14, "staticFields");
                    Intrinsics.checkNotNullParameter(r15, "fields");
                    super(null);
                    this.a = r2;
                    this.b = r4;
                    this.c = r5;
                    this.d = r7;
                    this.e = r9;
                    this.f = r11;
                    this.g = r13;
                    this.h = r14;
                    this.i = r15;
                }
            }

            /* JADX INFO: renamed from: kshark.m$a$a$b */
            @Metadata
            public static final class b extends AbstractC2811a {
                private final long a;
                private final int b;
                private final long c;

                @NotNull
                private final byte[] d;

                public b(long r2, int r4, long r5, @NotNull byte[] r7) {
                    Intrinsics.checkNotNullParameter(r7, "fieldValues");
                    super(null);
                    this.a = r2;
                    this.b = r4;
                    this.c = r5;
                    this.d = r7;
                }

                @NotNull
                public final byte[] a() {
                    return this.d;
                }
            }

            /* JADX INFO: renamed from: kshark.m$a$a$c */
            @Metadata
            public static final class c extends AbstractC2811a {
                private final long a;
                private final int b;
                private final long c;

                @NotNull
                private final long[] d;

                public c(long r2, int r4, long r5, @NotNull long[] r7) {
                    Intrinsics.checkNotNullParameter(r7, "elementIds");
                    super(null);
                    this.a = r2;
                    this.b = r4;
                    this.c = r5;
                    this.d = r7;
                }

                @NotNull
                public final long[] a() {
                    return this.d;
                }
            }

            /* JADX INFO: renamed from: kshark.m$a$a$d */
            @Metadata
            public static abstract class d extends AbstractC2811a {

                /* JADX INFO: renamed from: kshark.m$a$a$d$a, reason: collision with other inner class name */
                @Metadata
                public static final class C2814a extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final boolean[] c;

                    public C2814a(long r2, int r4, @NotNull boolean[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final boolean[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$b */
                @Metadata
                public static final class b extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final byte[] c;

                    public b(long r2, int r4, @NotNull byte[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final byte[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$c */
                @Metadata
                public static final class c extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final char[] c;

                    public c(long r2, int r4, @NotNull char[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final char[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$d, reason: collision with other inner class name */
                @Metadata
                public static final class C2815d extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final double[] c;

                    public C2815d(long r2, int r4, @NotNull double[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final double[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$e */
                @Metadata
                public static final class e extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final float[] c;

                    public e(long r2, int r4, @NotNull float[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final float[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$f */
                @Metadata
                public static final class f extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final int[] c;

                    public f(long r2, int r4, @NotNull int[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final int[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$g */
                @Metadata
                public static final class g extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final long[] c;

                    public g(long r2, int r4, @NotNull long[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final long[] a() {
                        return this.c;
                    }
                }

                /* JADX INFO: renamed from: kshark.m$a$a$d$h */
                @Metadata
                public static final class h extends d {
                    private final long a;
                    private final int b;

                    @NotNull
                    private final short[] c;

                    public h(long r2, int r4, @NotNull short[] r5) {
                        Intrinsics.checkNotNullParameter(r5, "array");
                        super(null);
                        this.a = r2;
                        this.b = r4;
                        this.c = r5;
                    }

                    @NotNull
                    public final short[] a() {
                        return this.c;
                    }
                }

                private d() {
                    super(null);
                }

                public /* synthetic */ d(DefaultConstructorMarker r1) {
                    this();
                }
            }

            private AbstractC2811a() {
                super(null);
            }

            public /* synthetic */ AbstractC2811a(DefaultConstructorMarker r1) {
                this();
            }
        }

        private a() {
            super(null);
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends m {
        private final int a;
        private final long b;
        private final int c;
        private final long d;

        public final long a() {
            return this.d;
        }

        public final int b() {
            return this.a;
        }

        public final long c() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }
    }

    @Metadata
    public static final class c extends m {
        private final int a;
        private final int b;

        @NotNull
        private final long[] c;

        @NotNull
        public final long[] a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }
    }

    @Metadata
    public static final class d extends m {
        private final long a;

        @NotNull
        private final String b;

        public final long a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }
    }

    private m() {
    }

    public /* synthetic */ m(DefaultConstructorMarker r1) {
        this();
    }
}
