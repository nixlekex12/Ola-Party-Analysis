package kshark;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HprofWriter$write$1 extends Lambda implements Function1<BufferedSink, Unit> {
    final /* synthetic */ m $record;
    final /* synthetic */ o this$0;

    HprofWriter$write$1(o r1, m r2) {
        this.$record = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BufferedSink r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull BufferedSink r4) {
        Intrinsics.checkNotNullParameter(r4, "$this$writeNonHeapRecord");
        o.a(null, r4, ((m.d) this.$record).a());
        r4.writeUtf8(((m.d) this.$record).b());
    }
}
