package kotlin;

import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
@WasExperimental
public final class w implements Comparable<w> {

    @NotNull
    public static final a b = null;
    private final short a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ w(short r1) {
        this.a = r1;
    }

    public static final /* synthetic */ w a(short r1) {
        return new w(r1);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static short b(short r0) {
        return r0;
    }

    public static boolean c(short r2, Object r3) {
        if ((r3 instanceof w) == true) goto L6;
        return false;
    L6:
        if (r2 == ((w) r3).f()) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(short r0) {
        return r0;
    }

    @NotNull
    public static String e(short r1) {
        return String.valueOf(r1 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(w r3) {
        short r4 = r3.f();
        return Intrinsics.h(f() & 65535, r4 & 65535);
    }

    public boolean equals(Object r2) {
        return c(this.a, r2);
    }

    public final /* synthetic */ short f() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    @NotNull
    public String toString() {
        return e(this.a);
    }
}
