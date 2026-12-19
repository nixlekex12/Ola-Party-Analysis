package kotlin;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
@WasExperimental
public final class p implements Comparable<p> {

    @NotNull
    public static final a b = null;
    private final byte a;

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
    private /* synthetic */ p(byte r1) {
        this.a = r1;
    }

    public static final /* synthetic */ p a(byte r1) {
        return new p(r1);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static byte b(byte r0) {
        return r0;
    }

    public static boolean c(byte r2, Object r3) {
        if ((r3 instanceof p) == true) goto L6;
        return false;
    L6:
        if (r2 == ((p) r3).f()) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(byte r0) {
        return r0;
    }

    @NotNull
    public static String e(byte r0) {
        return String.valueOf(r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(p r2) {
        byte r3 = r2.f();
        return Intrinsics.h(f() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public boolean equals(Object r2) {
        return c(this.a, r2);
    }

    public final /* synthetic */ byte f() {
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
