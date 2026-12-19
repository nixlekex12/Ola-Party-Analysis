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
public final class j2 extends p1<kotlin.t, kotlin.u, i2> {

    @NotNull
    public static final j2 c = null;

    static {
        c = new j2();
    }

    private j2() {
        super(kotlinx.serialization.builtins.a.w(kotlin.t.b));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v(((kotlin.u) r1).q());
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (i2) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y(((kotlin.u) r1).q());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ kotlin.u r() {
        return kotlin.u.a(w());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, kotlin.u r2, int r3) {
        z(r1, r2.q(), r3);
    }

    protected int v(@NotNull long[] r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$collectionSize");
        return kotlin.u.k(r2);
    }

    @NotNull
    protected long[] w() {
        return kotlin.u.b(0);
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull i2 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(kotlin.t.b(r1.p(getDescriptor(), r2).j()));
    }

    @NotNull
    protected i2 y(@NotNull long[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$toBuilder");
        return new i2(r3, null);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r5, @NotNull long[] r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "encoder");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r7) goto L5;
        r5.K(getDescriptor(), r0).U(kotlin.u.i(r6, r0));
        r0 = r0 + 1;
        goto L3
    }
}
