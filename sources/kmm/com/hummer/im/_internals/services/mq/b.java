package kmm.com.hummer.im._internals.services.mq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    private final long a;

    @Nullable
    private final String b;
    private final long c;
    private final int d;
    private final boolean e;

    public b(long r1, @Nullable String r3, long r4, int r6, boolean r7) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
    }

    public final long a() {
        return this.a;
    }

    public final int b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L29:
        return false;
    L8:
        if ((r8 instanceof b) == false) goto L29;
        b r9 = (b) r8;
        if (this.a == r9.a) goto L14;
        return false;
    L14:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        if (this.e == r9.e) goto L22;
        return false;
    L22:
        String r2 = this.b;
        String r10 = r9.b;
        if (r2 != null) goto L30;
        if (r10 == null) goto L31;
        return false;
    L31:
        return true;
    L30:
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
        return ((((((r1 + r3) * 31) + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.d) * 31) + (this.e ? 1 : 0);
    L5:
        r3 = 0;
        goto L6
    }
}
