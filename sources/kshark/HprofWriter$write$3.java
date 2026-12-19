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
final class HprofWriter$write$3 extends Lambda implements Function1<BufferedSink, Unit> {
    final /* synthetic */ m $record;
    final /* synthetic */ o this$0;

    HprofWriter$write$3(m r1, o r2) {
        this.$record = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BufferedSink r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull BufferedSink r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$writeNonHeapRecord");
        r3.writeInt(((m.c) this.$record).b());
        r3.writeInt(((m.c) this.$record).c());
        r3.writeInt(((m.c) this.$record).a().length);
        o.b(null, r3, ((m.c) this.$record).a());
    }
}
