package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m0 {

    @NotNull
    private static final Set<kotlinx.serialization.descriptors.f> a = null;

    static {
        a = s0.h(new kotlinx.serialization.descriptors.f[]{kotlinx.serialization.builtins.a.v(kotlin.r.b).getDescriptor(), kotlinx.serialization.builtins.a.w(kotlin.t.b).getDescriptor(), kotlinx.serialization.builtins.a.u(kotlin.p.b).getDescriptor(), kotlinx.serialization.builtins.a.x(kotlin.w.b).getDescriptor()});
    }

    public static final boolean a(@NotNull kotlinx.serialization.descriptors.f r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isInline() == true) goto L5;
    L7:
        return false;
    L5:
        if (a.contains(r1) == false) goto L7;
        return true;
    }
}
