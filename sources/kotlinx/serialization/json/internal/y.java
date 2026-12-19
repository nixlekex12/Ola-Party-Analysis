package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class y extends c {

    @NotNull
    private final kotlinx.serialization.json.s f;

    public y(@NotNull kotlinx.serialization.json.a r2, @NotNull kotlinx.serialization.json.s r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "value");
        super(r2, r3, null);
        this.f = r3;
        H("primitive");
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return 0;
    }

    @Override // kotlinx.serialization.json.internal.c
    @NotNull
    protected kotlinx.serialization.json.g U(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        if (r2 != "primitive") goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L10;
        return u0();
    L10:
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    L5:
        r3 = false;
        goto L6
    }

    @Override // kotlinx.serialization.json.internal.c
    public /* bridge */ /* synthetic */ kotlinx.serialization.json.g s0() {
        return u0();
    }

    @NotNull
    public kotlinx.serialization.json.s u0() {
        return this.f;
    }
}
