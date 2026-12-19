package kotlinx.serialization.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class h extends p1<Boolean, boolean[], g> {

    @NotNull
    public static final h c = null;

    static {
        c = new h();
    }

    private h() {
        super(kotlinx.serialization.builtins.a.z(kotlin.jvm.internal.l.a));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v((boolean[]) r1);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (g) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y((boolean[]) r1);
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ boolean[] r() {
        return w();
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, boolean[] r2, int r3) {
        z(r1, r2, r3);
    }

    protected int v(@NotNull boolean[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.length;
    }

    @NotNull
    protected boolean[] w() {
        return new boolean[0];
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull g r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(r1.d0(getDescriptor(), r2));
    }

    @NotNull
    protected g y(@NotNull boolean[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new g(r2);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r4, @NotNull boolean[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoder");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        r4.B(getDescriptor(), r0, r5[r0]);
        r0 = r0 + 1;
        goto L3
    }
}
