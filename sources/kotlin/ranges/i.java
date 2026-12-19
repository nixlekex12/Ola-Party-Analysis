package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class i implements Iterable<Long>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final a d = null;
    private final long a;
    private final long b;
    private final long c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public i(long r4, long r6, long r8) {
        if (r8 == 0) goto L11;
        if (r8 == Long.MIN_VALUE) goto L9;
        this.a = r4;
        this.b = kotlin.internal.c.d(r4, r6, r8);
        this.c = r8;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    @NotNull
    public h0 f() {
        return new j(this.a, this.b, this.c);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Long> iterator() {
        return f();
    }
}
