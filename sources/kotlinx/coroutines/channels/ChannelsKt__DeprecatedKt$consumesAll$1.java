package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$consumesAll$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ ReceiveChannel<?>[] $channels;

    ChannelsKt__DeprecatedKt$consumesAll$1(ReceiveChannel<?>[] r1) {
        this.$channels = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Throwable r6) {
        ReceiveChannel<?>[] r0 = this.$channels;
        int r1 = r0.length;
        Throwable r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L12;
        j.b(r0[r3], r6);     // Catch: Throwable -> L7
    L11:
        r3 = r3 + 1;
    L7:
        th = move-exception;
        if (r2 != null) goto L10;
        r2 = th;
        goto L11
    L10:
        kotlin.e.a(r2, th);
        goto L11
    L12:
        if (r2 != null) goto L14;
        return;
    L14:
        throw r2;
    }
}
