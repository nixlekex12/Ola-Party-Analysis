package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Iterable<Character>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final C2794a d = null;
    private final char a;
    private final char b;
    private final int c;

    /* JADX INFO: renamed from: kotlin.ranges.a$a, reason: collision with other inner class name */
    public static final class C2794a {
        private C2794a() {
        }

        public /* synthetic */ C2794a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C2794a(null);
    }

    public a(char r2, char r3, int r4) {
        if (r4 == 0) goto L11;
        if (r4 == Integer.MIN_VALUE) goto L9;
        this.a = r2;
        this.b = (char) kotlin.internal.c.c(r2, r3, r4);
        this.c = r4;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final char d() {
        return this.a;
    }

    public final char e() {
        return this.b;
    }

    @NotNull
    public q f() {
        return new b(this.a, this.b, this.c);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Character> iterator() {
        return f();
    }
}
