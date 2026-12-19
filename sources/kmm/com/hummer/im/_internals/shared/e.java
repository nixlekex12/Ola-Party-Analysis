package kmm.com.hummer.im._internals.shared;

import kmm.com.hummer.im._internals.bridge.m;
import kmm.com.hummer.im._internals.bridge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final e e = null;
    private long a;
    private long b;
    private long c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return e.b(e.a());
        }
    }

    static {
        d = new a(null);
        e = new e();
    }

    private e() {
        this.a = m.a.a() / ((long) 1000);
        this.b = c(kotlin.text.h.w(n.a.a()));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        kmm.com.hummer.im._internals.bridge.h.b("LogId", kmm.com.hummer.im._internals.log.trace.a.f.a("LogId").e("Failed constructing IDGenerator").c("exception", th.getMessage()));
    }

    public static final /* synthetic */ e a() {
        return e;
    }

    public static final /* synthetic */ long b(e r2) {
        return r2.d();
    }

    private final long c(byte[] r7) {
        if (r7 == null) goto L12;
        int r0 = 0;
        if (r7[0] == 0) goto L17;
        long r1 = 5381;
        int r3 = r7.length;
    L7:
        if (r0 >= r3) goto L11;
        r1 = (r1 * ((long) 33)) ^ ((long) r7[r0]);
        r0 = r0 + 1;
        if (r0 != 0) goto L7;
    L11:
        return r1 % 262144;
    L17:
        return 0;
    L12:
        return 0;
    }

    private final long d() {
        if (this.c < 1023) goto L5;
        this.a = m.a.a() / ((long) 1000);
        this.c = 0;
    L5:
        long r0 = (((this.a << 32) & 9223372032559808512L) | 268435456) | ((this.b << 10) & 268434432);
        long r4 = this.c;
        long r1 = r0 | (1023 & r4);
        this.c = r4 + 1;
        return r1;
    }
}
