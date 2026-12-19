package kshark;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class v implements Closeable {

    @NotNull
    public static final a d = null;

    @NotNull
    private final w a;

    @NotNull
    private final Buffer b;

    @NotNull
    private final n c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final v a(@NotNull x r3, @NotNull k r4) {
            Intrinsics.checkNotNullParameter(r3, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r4, "hprofHeader");
            return new v(r3.a(), r4, null);
        }
    }

    static {
        d = new a(null);
    }

    private v(w r2, k r3) {
        this.a = r2;
        Buffer r4 = new Buffer();
        this.b = r4;
        this.c = new n(r3, r4);
    }

    public /* synthetic */ v(w r1, k r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public final <T> T a(long r18, long r20, @NotNull Function1<? super n, ? extends T> r22) {
        long r1 = r20;
        Intrinsics.checkNotNullParameter(r22, "withRecordReader");
        boolean r4 = true;
        if (r1 <= 0) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L27;
        long r15 = r18;
    L9:
        if (r1 <= 0) goto L18;
        long r9 = this.a.P(this.b, r15, r1);
        if (r9 <= 0) goto L13;
        boolean r10 = true;
    L14:
        if (r10 == false) goto L17;
        r15 = r15 + r9;
        r1 = r1 - r9;
        goto L9
    L17:
        throw new IllegalStateException(("Requested " + r1 + " bytes after reading " + (r15 - r18) + ", got 0 bytes instead.").toString());
    L13:
        r10 = false;
        goto L14
    L18:
        T r2 = r22.invoke(this.c);
        if (this.b.size() == 0) goto L22;
        r4 = false;
    L22:
        if (r4 == false) goto L25;
        return r2;
    L25:
        throw new IllegalStateException(("Buffer not fully consumed: " + this.b.size() + " bytes left").toString());
    L27:
        throw new IllegalArgumentException(("recordSize " + r1 + " must be > 0").toString());
    L5:
        r8 = false;
        goto L6
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }
}
