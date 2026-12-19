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
public final class m2 extends p1<kotlin.w, kotlin.x, l2> {

    @NotNull
    public static final m2 c = null;

    static {
        c = new m2();
    }

    private m2() {
        super(kotlinx.serialization.builtins.a.x(kotlin.w.b));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v(((kotlin.x) r1).q());
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (l2) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y(((kotlin.x) r1).q());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ kotlin.x r() {
        return kotlin.x.a(w());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, kotlin.x r2, int r3) {
        z(r1, r2.q(), r3);
    }

    protected int v(@NotNull short[] r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$collectionSize");
        return kotlin.x.k(r2);
    }

    @NotNull
    protected short[] w() {
        return kotlin.x.b(0);
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull l2 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(kotlin.w.b(r1.p(getDescriptor(), r2).q()));
    }

    @NotNull
    protected l2 y(@NotNull short[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$toBuilder");
        return new l2(r3, null);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r4, @NotNull short[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoder");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        r4.K(getDescriptor(), r0).v(kotlin.x.i(r5, r0));
        r0 = r0 + 1;
        goto L3
    }
}
