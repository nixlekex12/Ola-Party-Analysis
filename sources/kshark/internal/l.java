package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kshark.LeakTraceReference;
import kshark.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class l {

    @Metadata
    public static abstract class a extends l {

        /* JADX INFO: renamed from: kshark.internal.l$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2810a extends a implements b {
            private final long a;

            @NotNull
            private final l b;

            @NotNull
            private final LeakTraceReference.ReferenceType c;

            @NotNull
            private final String d;

            @NotNull
            private final q e;
            private final long f;

            public C2810a(long r2, @NotNull l r4, @NotNull LeakTraceReference.ReferenceType r5, @NotNull String r6, @NotNull q r7, long r8) {
                Intrinsics.checkNotNullParameter(r4, "parent");
                Intrinsics.checkNotNullParameter(r5, "refFromParentType");
                Intrinsics.checkNotNullParameter(r6, "refFromParentName");
                Intrinsics.checkNotNullParameter(r7, "matcher");
                super(null);
                this.a = r2;
                this.b = r4;
                this.c = r5;
                this.d = r6;
                this.e = r7;
                this.f = r8;
            }

            public /* synthetic */ C2810a(long r12, l r14, LeakTraceReference.ReferenceType r15, String r16, q r17, long r18, int r20, DefaultConstructorMarker r21) {
                if ((r20 & 32) == 0) goto L5;
                long r9 = 0;
            L6:
                this(r12, r14, r15, r16, r17, r9);
                return;
            L5:
                r9 = r18;
                goto L6
            }

            @Override // kshark.internal.l.b
            @NotNull
            public q a() {
                return this.e;
            }

            @Override // kshark.internal.l
            public long b() {
                return this.a;
            }

            @Override // kshark.internal.l.a
            public long c() {
                return this.f;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public l d() {
                return this.b;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public String e() {
                return this.d;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public LeakTraceReference.ReferenceType f() {
                return this.c;
            }
        }

        @Metadata
        public static final class b extends a {
            private final long a;

            @NotNull
            private final l b;

            @NotNull
            private final LeakTraceReference.ReferenceType c;

            @NotNull
            private final String d;
            private final long e;

            public b(long r2, @NotNull l r4, @NotNull LeakTraceReference.ReferenceType r5, @NotNull String r6, long r7) {
                Intrinsics.checkNotNullParameter(r4, "parent");
                Intrinsics.checkNotNullParameter(r5, "refFromParentType");
                Intrinsics.checkNotNullParameter(r6, "refFromParentName");
                super(null);
                this.a = r2;
                this.b = r4;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            public /* synthetic */ b(long r11, l r13, LeakTraceReference.ReferenceType r14, String r15, long r16, int r18, DefaultConstructorMarker r19) {
                if ((r18 & 16) == 0) goto L5;
                long r8 = 0;
            L6:
                this(r11, r13, r14, r15, r8);
                return;
            L5:
                r8 = r16;
                goto L6
            }

            @Override // kshark.internal.l
            public long b() {
                return this.a;
            }

            @Override // kshark.internal.l.a
            public long c() {
                return this.e;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public l d() {
                return this.b;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public String e() {
                return this.d;
            }

            @Override // kshark.internal.l.a
            @NotNull
            public LeakTraceReference.ReferenceType f() {
                return this.c;
            }
        }

        private a() {
            super(null);
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public abstract long c();

        @NotNull
        public abstract l d();

        @NotNull
        public abstract String e();

        @NotNull
        public abstract LeakTraceReference.ReferenceType f();
    }

    @Metadata
    public interface b {
        @NotNull
        q a();
    }

    @Metadata
    public static abstract class c extends l {

        @Metadata
        public static final class a extends c implements b {
            private final long a;

            @NotNull
            private final kshark.e b;

            @NotNull
            private final q c;

            public a(long r2, @NotNull kshark.e r4, @NotNull q r5) {
                Intrinsics.checkNotNullParameter(r4, "gcRoot");
                Intrinsics.checkNotNullParameter(r5, "matcher");
                super(null);
                this.a = r2;
                this.b = r4;
                this.c = r5;
            }

            @Override // kshark.internal.l.b
            @NotNull
            public q a() {
                return this.c;
            }

            @Override // kshark.internal.l
            public long b() {
                return this.a;
            }

            @Override // kshark.internal.l.c
            @NotNull
            public kshark.e c() {
                return this.b;
            }
        }

        @Metadata
        public static final class b extends c {
            private final long a;

            @NotNull
            private final kshark.e b;

            public b(long r2, @NotNull kshark.e r4) {
                Intrinsics.checkNotNullParameter(r4, "gcRoot");
                super(null);
                this.a = r2;
                this.b = r4;
            }

            @Override // kshark.internal.l
            public long b() {
                return this.a;
            }

            @Override // kshark.internal.l.c
            @NotNull
            public kshark.e c() {
                return this.b;
            }
        }

        private c() {
            super(null);
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public abstract kshark.e c();
    }

    private l() {
    }

    public /* synthetic */ l(DefaultConstructorMarker r1) {
        this();
    }

    public abstract long b();
}
