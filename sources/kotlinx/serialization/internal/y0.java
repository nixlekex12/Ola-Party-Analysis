package kotlinx.serialization.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class y0 extends p1<Long, long[], x0> {

    @NotNull
    public static final y0 c = null;

    static {
        c = new y0();
    }

    private y0() {
        super(kotlinx.serialization.builtins.a.F(kotlin.jvm.internal.x.a));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v((long[]) r1);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (x0) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y((long[]) r1);
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ long[] r() {
        return w();
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, long[] r2, int r3) {
        z(r1, r2, r3);
    }

    protected int v(@NotNull long[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.length;
    }

    @NotNull
    protected long[] w() {
        return new long[0];
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull x0 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(r1.g(getDescriptor(), r2));
    }

    @NotNull
    protected x0 y(@NotNull long[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new x0(r2);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r5, @NotNull long[] r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "encoder");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r7) goto L5;
        r5.I(getDescriptor(), r0, r6[r0]);
        r0 = r0 + 1;
        goto L3
    }
}
