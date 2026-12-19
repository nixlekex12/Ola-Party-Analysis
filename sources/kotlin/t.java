package kotlin;

import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
@WasExperimental
public final class t implements Comparable<t> {

    @NotNull
    public static final a b = null;
    private final long a;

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
    private /* synthetic */ t(long r1) {
        this.a = r1;
    }

    public static final /* synthetic */ t a(long r1) {
        return new t(r1);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static long b(long r0) {
        return r0;
    }

    public static boolean c(long r4, Object r6) {
        if ((r6 instanceof t) == true) goto L6;
        return false;
    L6:
        if (r4 == ((t) r6).f()) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(long r0) {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(r0);
    }

    @NotNull
    public static String e(long r0) {
        return y.c(r0);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(t r5) {
        long r0 = r5.f();
        return y.b(f(), r0);
    }

    public boolean equals(Object r3) {
        return c(this.a, r3);
    }

    public final /* synthetic */ long f() {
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
