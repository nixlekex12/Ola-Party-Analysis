package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kshark.PrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class h {

    @Metadata
    public static final class a extends h {
        private final long a;
        private final long b;
        private final int c;
        private final long d;
        private final int e;

        public a(long r2, long r4, int r6, long r7, int r9) {
            super(null);
            this.a = r2;
            this.b = r4;
            this.c = r6;
            this.d = r7;
            this.e = r9;
        }

        @Override // kshark.internal.h
        public long a() {
            return this.a;
        }

        @Override // kshark.internal.h
        public long b() {
            return this.d;
        }

        public final int c() {
            return this.e;
        }

        public final int d() {
            return this.c;
        }

        public final long e() {
            return this.b;
        }
    }

    @Metadata
    public static final class b extends h {
        private final long a;
        private final long b;
        private final long c;

        public b(long r2, long r4, long r6) {
            super(null);
            this.a = r2;
            this.b = r4;
            this.c = r6;
        }

        @Override // kshark.internal.h
        public long a() {
            return this.a;
        }

        @Override // kshark.internal.h
        public long b() {
            return this.c;
        }

        public final long c() {
            return this.b;
        }
    }

    @Metadata
    public static final class c extends h {
        private final long a;
        private final long b;
        private final long c;

        public c(long r2, long r4, long r6) {
            super(null);
            this.a = r2;
            this.b = r4;
            this.c = r6;
        }

        @Override // kshark.internal.h
        public long a() {
            return this.a;
        }

        @Override // kshark.internal.h
        public long b() {
            return this.c;
        }

        public final long c() {
            return this.b;
        }
    }

    @Metadata
    public static final class d extends h {
        private final long a;
        private final long b;
        private final byte c;

        public d(long r2, @NotNull PrimitiveType r4, long r5) {
            Intrinsics.checkNotNullParameter(r4, "primitiveType");
            super(null);
            this.a = r2;
            this.b = r5;
            this.c = (byte) r4.ordinal();
        }

        @Override // kshark.internal.h
        public long a() {
            return this.a;
        }

        @Override // kshark.internal.h
        public long b() {
            return this.b;
        }

        @NotNull
        public final PrimitiveType c() {
            return PrimitiveType.values()[this.c];
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker r1) {
        this();
    }

    public abstract long a();

    public abstract long b();
}
