package kotlinx.serialization.json;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m {
    @NotNull
    public static final a a(@NotNull a r1, @NotNull Function1<? super d, Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r2, "builderAction");
        d r0 = new d(r1);
        r2.invoke(r0);
        return new l(r0.a(), r0.b());
    }

    public static /* synthetic */ a b(a r0, Function1 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r0 = a.d;
    L6:
        return a(r0, r1);
    }
}
