package kmm.com.hummer.im.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {
    private final long a;

    @Nullable
    private final String b;

    public a(long r1, @Nullable String r3) {
        this.a = r1;
        this.b = r3;
    }

    public final long a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L20:
        return false;
    L8:
        if ((r8 instanceof a) == false) goto L20;
        a r9 = (a) r8;
        if (this.a == r9.a) goto L13;
        return false;
    L13:
        String r2 = this.b;
        String r10 = r9.b;
        if (r2 != null) goto L21;
        if (r10 == null) goto L22;
        return false;
    L22:
        return true;
    L21:
        return Intrinsics.c(r2, r10);
    }

    public int hashCode() {
        long r0 = this.a;
        int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
        String r2 = this.b;
        if (r2 == null) goto L5;
        int r3 = r2.hashCode();
    L7:
        return r1 + r3;
    L5:
        r3 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "SharedGroupInfo(groupId=" + this.a + ", topic=" + this.b + ')';
    }
}
