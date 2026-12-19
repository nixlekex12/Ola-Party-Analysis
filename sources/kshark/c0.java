package kshark;

import com.inmobi.media.cg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class c0 {

    @NotNull
    public static final d a = null;

    @Metadata
    public static final class a extends c0 {
        private final boolean b;

        public a(boolean r2) {
            super(null);
            this.b = r2;
        }

        public final boolean a() {
            return this.b;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L9;
            return false;
        L9:
            if (this.b == ((a) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            boolean r0 = this.b;
            if (r0 == false) goto L6;
            return 1;
        L6:
            return r0 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "BooleanHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class b extends c0 {
        private final byte b;

        public b(byte r2) {
            super(null);
            this.b = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L9;
            return false;
        L9:
            if (this.b == ((b) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.b;
        }

        @NotNull
        public String toString() {
            return "ByteHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class c extends c0 {
        private final char b;

        public c(char r2) {
            super(null);
            this.b = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof c) == true) goto L9;
            return false;
        L9:
            if (this.b == ((c) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.b;
        }

        @NotNull
        public String toString() {
            return "CharHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class e extends c0 {
        private final double b;

        public e(double r2) {
            super(null);
            this.b = r2;
        }

        public boolean equals(@Nullable Object r6) {
            if (this != r6) goto L6;
            return true;
        L6:
            if ((r6 instanceof e) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(Double.valueOf(this.b), Double.valueOf(((e) r6).b)) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return cg.a(this.b);
        }

        @NotNull
        public String toString() {
            return "DoubleHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class f extends c0 {
        private final float b;

        public f(float r2) {
            super(null);
            this.b = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof f) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(Float.valueOf(this.b), Float.valueOf(((f) r4).b)) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.b);
        }

        @NotNull
        public String toString() {
            return "FloatHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class g extends c0 {
        private final int b;

        public g(int r2) {
            super(null);
            this.b = r2;
        }

        public final int a() {
            return this.b;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof g) == true) goto L9;
            return false;
        L9:
            if (this.b == ((g) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.b;
        }

        @NotNull
        public String toString() {
            return "IntHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class h extends c0 {
        private final long b;

        public h(long r2) {
            super(null);
            this.b = r2;
        }

        public final long a() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof h) == true) goto L9;
            return false;
        L9:
            if (this.b == ((h) r8).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
        }

        @NotNull
        public String toString() {
            return "LongHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class i extends c0 {
        private final long b;

        public i(long r2) {
            super(null);
            this.b = r2;
        }

        public final long a() {
            return this.b;
        }

        public final boolean b() {
            if (this.b != 0) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof i) == true) goto L9;
            return false;
        L9:
            if (this.b == ((i) r8).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
        }

        @NotNull
        public String toString() {
            return "ReferenceHolder(value=" + this.b + ')';
        }
    }

    @Metadata
    public static final class j extends c0 {
        private final short b;

        public j(short r2) {
            super(null);
            this.b = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof j) == true) goto L9;
            return false;
        L9:
            if (this.b == ((j) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.b;
        }

        @NotNull
        public String toString() {
            return "ShortHolder(value=" + this.b + ')';
        }
    }

    static {
        a = new d(null);
    }

    private c0() {
    }

    public /* synthetic */ c0(DefaultConstructorMarker r1) {
        this();
    }
}
