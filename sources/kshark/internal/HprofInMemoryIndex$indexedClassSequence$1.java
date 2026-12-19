package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HprofInMemoryIndex$indexedClassSequence$1 extends Lambda implements Function1<kshark.internal.hppc.d<? extends b>, kshark.internal.hppc.d<? extends h.a>> {
    final /* synthetic */ HprofInMemoryIndex this$0;

    HprofInMemoryIndex$indexedClassSequence$1(HprofInMemoryIndex r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kshark.internal.hppc.d<? extends h.a> invoke(kshark.internal.hppc.d<? extends b> r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final kshark.internal.hppc.d<h.a> invoke2(@NotNull kshark.internal.hppc.d<b> r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        long r0 = r4.a();
        b r5 = r4.b();
        return kshark.internal.hppc.f.c(r0, HprofInMemoryIndex.e(this.this$0, r5));
    }
}
