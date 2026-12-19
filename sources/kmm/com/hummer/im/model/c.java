package kmm.com.hummer.im.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {
    private final long a;

    @Nullable
    private final String b;
    private final long c;

    public c(long r1, @Nullable String r3, long r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L23:
        return false;
    L8:
        if ((r8 instanceof c) == false) goto L23;
        c r9 = (c) r8;
        if (this.a == r9.a) goto L14;
        return false;
    L14:
        if (this.c == r9.c) goto L16;
        return false;
    L16:
        String r2 = this.b;
        String r10 = r9.b;
        if (r2 != null) goto L24;
        if (r10 == null) goto L25;
        return false;
    L25:
        return true;
    L24:
        return Intrinsics.c(r2, r10);
    }

    public int hashCode() {
        long r0 = this.a;
        int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
        String r2 = this.b;
        if (r2 == null) goto L5;
        int r3 = r2.hashCode();
    L6:
        long r4 = this.c;
        return ((r1 + r3) * 31) + ((int) (r4 ^ (r4 >>> 32)));
    L5:
        r3 = 0;
        goto L6
    }
}
