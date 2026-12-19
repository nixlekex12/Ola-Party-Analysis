package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class f0 extends JsonTreeDecoder {

    @NotNull
    private final JsonObject k;

    @NotNull
    private final List<String> l;
    private final int m;
    private int n;

    public f0(@NotNull kotlinx.serialization.json.a r9, @NotNull JsonObject r10) {
        Intrinsics.checkNotNullParameter(r9, "json");
        Intrinsics.checkNotNullParameter(r10, "value");
        super(r9, r10, null, null, 12, null);
        this.k = r10;
        List<String> r11 = kotlin.collections.r.U0(w0().keySet());
        this.l = r11;
        this.m = r11.size() * 2;
        this.n = -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.internal.c1
    @NotNull
    protected String K(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        List<String> r4 = this.l;
        return r4.get(r3 / 2);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        int r3 = this.n;
        if (r3 >= (this.m - 1)) goto L6;
        int r4 = r3 + 1;
        this.n = r4;
        return r4;
    L6:
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.c
    @NotNull
    protected kotlinx.serialization.json.g U(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        if ((this.n % 2) != 0) goto L6;
        return kotlinx.serialization.json.i.c(r2);
    L6:
        return (kotlinx.serialization.json.g) kotlin.collections.j0.i(w0(), r2);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.c, kotlinx.serialization.encoding.c
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.c
    public /* bridge */ /* synthetic */ kotlinx.serialization.json.g s0() {
        return w0();
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder
    @NotNull
    public JsonObject w0() {
        return this.k;
    }
}
