package kotlinx.serialization.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
@ExperimentalUnsignedTypes
@PublishedApi
public final class g2 extends p1<kotlin.r, kotlin.s, f2> {

    @NotNull
    public static final g2 c = null;

    static {
        c = new g2();
    }

    private g2() {
        super(kotlinx.serialization.builtins.a.v(kotlin.r.b));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v(((kotlin.s) r1).q());
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (f2) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y(((kotlin.s) r1).q());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ kotlin.s r() {
        return kotlin.s.a(w());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, kotlin.s r2, int r3) {
        z(r1, r2.q(), r3);
    }

    protected int v(@NotNull int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$collectionSize");
        return kotlin.s.k(r2);
    }

    @NotNull
    protected int[] w() {
        return kotlin.s.b(0);
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull f2 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(kotlin.r.b(r1.p(getDescriptor(), r2).P()));
    }

    @NotNull
    protected f2 y(@NotNull int[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$toBuilder");
        return new f2(r3, null);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r4, @NotNull int[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoder");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        r4.K(getDescriptor(), r0).G(kotlin.s.i(r5, r0));
        r0 = r0 + 1;
        goto L3
    }
}
