package kotlinx.coroutines.debug.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class DebugProbesImpl$dumpCoroutinesInfoImpl$3 extends Lambda implements Function1<c.a<?>, Object> {
    final /* synthetic */ Function2<c.a<?>, CoroutineContext, Object> $create;

    /* JADX WARN: Multi-variable type inference failed */
    public DebugProbesImpl$dumpCoroutinesInfoImpl$3(Function2<? super c.a<?>, ? super CoroutineContext, Object> r1) {
        this.$create = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(c.a<?> r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull c.a<?> r3) {
        if (c.b(c.a, r3) == true) goto L10;
        CoroutineContext r0 = r3.b.c();
        if (r0 != null) goto L8;
        return null;
    L8:
        return this.$create.invoke(r3, r0);
    L10:
        return null;
    }
}
