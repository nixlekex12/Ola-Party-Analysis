package kshark;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final Map<String, HprofVersion> f = null;
    private final long a;

    @NotNull
    private final HprofVersion b;
    private final int c;
    private final int d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final k a(@NotNull BufferedSource r5) {
            Intrinsics.checkNotNullParameter(r5, "source");
            if ((!r5.exhausted()) == false) goto L11;
            String r0 = r5.readUtf8(r5.indexOf((byte) 0));
            HprofVersion r1 = (HprofVersion) k.a().get(r0);
            if (r1 == null) goto L9;
            r5.skip(1);
            return new k(r5.readLong(), r1, r5.readInt());
        L9:
            throw new IllegalStateException(("Unsupported Hprof version [" + r0 + "] not in supported list " + k.a().keySet()).toString());
        L11:
            throw new IllegalArgumentException("Source has no available bytes");
        }
    }

    static {
        e = new a(null);
        HprofVersion[] r0 = HprofVersion.values();
        ArrayList r1 = new ArrayList(r0.length);
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        HprofVersion r4 = r0[r3];
        r1.add(kotlin.o.a(r4.getVersionString(), r4));
        r3 = r3 + 1;
        goto L3
    L5:
        f = j0.t(r1);
    }

    public k() {
        this(0, null, 0, 7, null);
    }

    public k(long r2, @NotNull HprofVersion r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "version");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        byte[] r3 = r4.getVersionString().getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).getBytes(charset)");
        this.d = ((r3.length + 1) + 4) + 8;
    }

    public /* synthetic */ k(long r1, HprofVersion r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = System.currentTimeMillis();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = HprofVersion.ANDROID;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 4;
    L11:
        this(r1, r3, r4);
    }

    public static final /* synthetic */ Map a() {
        return f;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    @NotNull
    public final HprofVersion d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof k) == true) goto L8;
        return false;
    L8:
        k r9 = (k) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "HprofHeader(heapDumpTimestamp=" + this.a + ", version=" + this.b + ", identifierByteSize=" + this.c + ')';
    }
}
