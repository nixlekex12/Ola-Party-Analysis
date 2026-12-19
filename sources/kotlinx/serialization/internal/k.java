package kotlinx.serialization.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class k extends p1<Byte, byte[], j> {

    @NotNull
    public static final k c = null;

    static {
        c = new k();
    }

    private k() {
        super(kotlinx.serialization.builtins.a.A(kotlin.jvm.internal.m.a));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v((byte[]) r1);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (j) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y((byte[]) r1);
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ byte[] r() {
        return w();
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, byte[] r2, int r3) {
        z(r1, r2, r3);
    }

    protected int v(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.length;
    }

    @NotNull
    protected byte[] w() {
        return new byte[0];
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull j r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(r1.c0(getDescriptor(), r2));
    }

    @NotNull
    protected j y(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new j(r2);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r4, @NotNull byte[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoder");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        r4.t(getDescriptor(), r0, r5[r0]);
        r0 = r0 + 1;
        goto L3
    }
}
