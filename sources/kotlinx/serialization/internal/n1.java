package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public abstract class n1<Array> {
    public n1() {
    }

    public static /* synthetic */ void c(n1 r0, int r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.d() + 1;
    L6:
        r0.b(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
    }

    public abstract Array a();

    public abstract void b(int r1);

    public abstract int d();
}
