package kmm.com.hummer.im._internals.log.trace;

import java.util.ArrayList;
import java.util.List;
import kmm.com.hummer.im._internals.bridge.m;
import kmm.com.hummer.im._internals.shared.e;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final C2753a f = null;

    @NotNull
    private final String a;

    @NotNull
    private final List<String> b;

    @Nullable
    private String c;

    @Nullable
    private Long d;

    @Nullable
    private String e;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.log.trace.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2753a {
        private C2753a() {
        }

        public /* synthetic */ C2753a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "methodName");
            return new a(r3, null);
        }
    }

    @Metadata
    public static final class b {
        private final long a;

        @NotNull
        private final String b;

        @NotNull
        private final List<Long> c;

        public b() {
            long r0 = e.d.a();
            this.a = r0;
            this.b = String.valueOf(r0);
            this.c = new ArrayList();
        }

        private final Long a() {
            long r0 = m.a.a();
            if (this.c.size() < 1) goto L5;
            List<Long> r2 = this.c;
            Long r3 = Long.valueOf(r0 - r2.get(r2.size() - 1).longValue());
        L6:
            this.c.add(Long.valueOf(r0));
            return r3;
        L5:
            r3 = null;
            goto L6
        }

        public final long b() {
            return this.a;
        }

        @NotNull
        public final a c(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "methodName");
            return a.a(new a(r3, null), this.b, a());
        }
    }

    static {
        f = new C2753a(null);
    }

    private a(String r1) {
        this.a = r1;
        this.b = new ArrayList();
    }

    public /* synthetic */ a(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ a a(a r0, String r1, Long r2) {
        return r0.b(r1, r2);
    }

    private final a b(String r1, Long r2) {
        this.e = r1;
        this.d = r2;
        return this;
    }

    @JvmStatic
    @NotNull
    public static final a d(@NotNull String r1) {
        return f.a(r1);
    }

    @NotNull
    public final a c(@NotNull String r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        this.b.add(r3 + ':' + r4);
        return this;
    }

    @NotNull
    public final a e(@Nullable Object r1) {
        if (r1 == null) goto L5;
        String r2 = r1.toString();
        if (r2 == null) goto L5;
    L6:
        this.c = r2;
        return this;
    L5:
        r2 = "null";
        goto L6
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.e == null) goto L5;
        r0.append('[' + this.e + ']');
    L5:
        r0.append(this.a);
        Long r1 = this.d;
        if (r1 == null) goto L11;
        if (r1.longValue() < 10) goto L11;
        r0.append("(");
        r0.append(r1.longValue());
        r0.append("ms)");
    L11:
        if (this.c == null) goto L13;
    L14:
        r0.append(" |");
    L16:
        if (this.c == null) goto L19;
        r0.append(" ");
        r0.append(this.c);
    L19:
        if (this.b.size() <= 0) goto L21;
        r0.append(" {");
        r0.append(r.r0(this.b, ", ", null, null, 0, null, null, 62, null));
        r0.append("}");
    L21:
        this.b.clear();
        this.c = null;
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "sb.toString()");
        return r2;
    L13:
        if (this.b.size() <= 0) goto L16;
        goto L14
    }
}
