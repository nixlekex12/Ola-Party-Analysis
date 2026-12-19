package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class d0 extends c {

    @NotNull
    private final kotlinx.serialization.json.b f;
    private final int g;
    private int h;

    public d0(@NotNull kotlinx.serialization.json.a r2, @NotNull kotlinx.serialization.json.b r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "value");
        super(r2, r3, null);
        this.f = r3;
        this.g = u0().size();
        this.h = -1;
    }

    @Override // kotlinx.serialization.internal.c1
    @NotNull
    protected String K(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        return String.valueOf(r3);
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        int r3 = this.h;
        if (r3 >= (this.g - 1)) goto L6;
        int r4 = r3 + 1;
        this.h = r4;
        return r4;
    L6:
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.c
    @NotNull
    protected kotlinx.serialization.json.g U(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        return u0().d(Integer.parseInt(r2));
    }

    @Override // kotlinx.serialization.json.internal.c
    public /* bridge */ /* synthetic */ kotlinx.serialization.json.g s0() {
        return u0();
    }

    @NotNull
    public kotlinx.serialization.json.b u0() {
        return this.f;
    }
}
