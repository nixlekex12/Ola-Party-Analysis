package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e<T> {

    @Deprecated
    private static final AtomicReferenceFieldUpdater<e<?>, Object> c = null;

    @NotNull
    private static final a d = null;
    private volatile T a;

    @NotNull
    private final f b;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "a");
    }

    public e(T r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "trace");
        this.b = r3;
        this.a = r2;
    }

    public final boolean a(T r5, T r6) {
        boolean r0 = androidx.concurrent.futures.a.a(c, this, r5, r6);
        if (r0 == false) goto L7;
        f r1 = this.b;
        if (r1 == f.a.a) goto L7;
        r1.a("CAS(" + r5 + ", " + r6 + ')');
    L7:
        return r0;
    }

    public final T b() {
        return this.a;
    }

    public final void c(T r4) {
        this.a = r4;
        f r0 = this.b;
        if (r0 == f.a.a) goto L6;
        r0.a("set(" + r4 + ')');
        return;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }
}
