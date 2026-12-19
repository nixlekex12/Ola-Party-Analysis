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
final class HprofWriter$write$2 extends Lambda implements Function1<BufferedSink, Unit> {
    final /* synthetic */ m $record;
    final /* synthetic */ o this$0;

    HprofWriter$write$2(m r1, o r2) {
        this.$record = r1;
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
        r4.writeInt(((m.b) this.$record).b());
        o.a(null, r4, ((m.b) this.$record).c());
        r4.writeInt(((m.b) this.$record).d());
        o.a(null, r4, ((m.b) this.$record).a());
    }
}
