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
public final class d2 extends p1<kotlin.p, kotlin.q, c2> {

    @NotNull
    public static final d2 c = null;

    static {
        c = new d2();
    }

    private d2() {
        super(kotlinx.serialization.builtins.a.u(kotlin.p.b));
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return v(((kotlin.q) r1).q());
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        x(r1, r2, (c2) r3, r4);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return y(((kotlin.q) r1).q());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ kotlin.q r() {
        return kotlin.q.a(w());
    }

    @Override // kotlinx.serialization.internal.p1
    public /* bridge */ /* synthetic */ void u(kotlinx.serialization.encoding.d r1, kotlin.q r2, int r3) {
        z(r1, r2.q(), r3);
    }

    protected int v(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$collectionSize");
        return kotlin.q.k(r2);
    }

    @NotNull
    protected byte[] w() {
        return kotlin.q.b(0);
    }

    protected void x(@NotNull kotlinx.serialization.encoding.c r1, int r2, @NotNull c2 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "decoder");
        Intrinsics.checkNotNullParameter(r3, "builder");
        r3.e(kotlin.p.b(r1.p(getDescriptor(), r2).k0()));
    }

    @NotNull
    protected c2 y(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$toBuilder");
        return new c2(r3, null);
    }

    protected void z(@NotNull kotlinx.serialization.encoding.d r4, @NotNull byte[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoder");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        r4.K(getDescriptor(), r0).f(kotlin.q.i(r5, r0));
        r0 = r0 + 1;
        goto L3
    }
}
