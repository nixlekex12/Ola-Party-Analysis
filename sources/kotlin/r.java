package kotlin;

import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
@WasExperimental
public final class r implements Comparable<r> {

    @NotNull
    public static final a b = null;
    private final int a;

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
    private /* synthetic */ r(int r1) {
        this.a = r1;
    }

    public static final /* synthetic */ r a(int r1) {
        return new r(r1);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static int b(int r0) {
        return r0;
    }

    public static boolean c(int r2, Object r3) {
        if ((r3 instanceof r) == true) goto L6;
        return false;
    L6:
        if (r2 == ((r) r3).f()) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(int r0) {
        return r0;
    }

    @NotNull
    public static String e(int r4) {
        return String.valueOf(((long) r4) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(r r2) {
        int r3 = r2.f();
        return y.a(f(), r3);
    }

    public boolean equals(Object r2) {
        return c(this.a, r2);
    }

    public final /* synthetic */ int f() {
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
