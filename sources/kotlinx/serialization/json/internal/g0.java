package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class g0 extends c0 {
    private String g;
    private boolean h;

    public g0(@NotNull kotlinx.serialization.json.a r2, @NotNull Function1<? super kotlinx.serialization.json.g, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "nodeConsumer");
        super(r2, r3);
        this.h = true;
    }

    @Override // kotlinx.serialization.json.internal.c0, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    @NotNull
    public kotlinx.serialization.json.g r0() {
        return new JsonObject(t0());
    }

    @Override // kotlinx.serialization.json.internal.c0, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void s0(@NotNull String r2, @NotNull kotlinx.serialization.json.g r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "element");
        if (this.h == true) goto L5;
        Map<String, kotlinx.serialization.json.g> r4 = t0();
        String r0 = this.g;
        if (r0 != null) goto L20;
        Intrinsics.x(RemoteMessageConst.Notification.TAG);
        r0 = null;
    L20:
        r4.put(r0, r3);
        boolean r5 = true;
    L21:
        this.h = r5;
        return;
    L5:
        if ((r3 instanceof kotlinx.serialization.json.s) == false) goto L8;
        this.g = ((kotlinx.serialization.json.s) r3).a();
        r5 = false;
        goto L21
    L8:
        if ((r3 instanceof JsonObject) == true) goto L16;
        if ((r3 instanceof kotlinx.serialization.json.b) == false) goto L14;
        throw w.d(kotlinx.serialization.json.c.a.getDescriptor());
    L14:
        throw new NoWhenBranchMatchedException();
    L16:
        throw w.d(kotlinx.serialization.json.r.a.getDescriptor());
    }
}
