package kotlinx.serialization.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class z extends p1<Double, double[], y> {

    @NotNull
    public static final z c = null;

    static {
        c = new z();
    }

    private z() {
        super(kotlinx.serialization.builtins.a.C(kotlin.jvm.internal.r.a));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v((double[]) r1);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (y) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y((double[]) r1);
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ double[] r() {
        return w();
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, double[] r2, int r3) {
        z(r1, r2, r3);
    }

    protected int v(@NotNull double[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.length;
    }

    @NotNull
    protected double[] w() {
        return new double[0];
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull y r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(r1.g0(getDescriptor(), r2));
    }

    @NotNull
    protected y y(@NotNull double[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new y(r2);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r5, @NotNull double[] r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "encoder");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r7) goto L5;
        r5.i0(getDescriptor(), r0, r6[r0]);
        r0 = r0 + 1;
        goto L3
    }
}
