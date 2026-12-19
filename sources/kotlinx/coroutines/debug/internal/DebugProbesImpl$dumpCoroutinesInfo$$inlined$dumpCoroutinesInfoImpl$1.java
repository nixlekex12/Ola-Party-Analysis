package kotlinx.coroutines.debug.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1 extends Lambda implements Function1<c.a<?>, b> {
    public DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1() {
        super(1);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlinx.coroutines.debug.internal.b] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ b invoke(c.a<?> r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final b invoke2(@NotNull c.a<?> r3) {
        if (c.b(c.a, r3) == true) goto L10;
        CoroutineContext r0 = r3.b.c();
        if (r0 != null) goto L8;
        return null;
    L8:
        return new b(r3.b, r0);
    L10:
        return null;
    }
}
