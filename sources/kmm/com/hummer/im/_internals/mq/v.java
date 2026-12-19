package kmm.com.hummer.im._internals.mq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class v {
    private final int a;

    @Nullable
    private final String b;

    public v(int r1, @Nullable String r2) {
        this.a = r1;
        this.b = r2;
    }

    public final int a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if ((r5 instanceof v) == false) goto L20;
        v r6 = (v) r5;
        if (this.a == r6.a) goto L13;
        return false;
    L13:
        String r2 = this.b;
        String r7 = r6.b;
        if (r2 != null) goto L21;
        if (r7 == null) goto L22;
        return false;
    L22:
        return true;
    L21:
        return Intrinsics.c(r2, r7);
    }

    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "SharedRequestKey(queueId=" + this.a + ", region=" + this.b + ')';
    }
}
