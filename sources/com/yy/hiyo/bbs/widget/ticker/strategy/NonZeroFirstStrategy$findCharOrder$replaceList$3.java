package com.yy.hiyo.bbs.widget.ticker.strategy;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class NonZeroFirstStrategy$findCharOrder$replaceList$3 extends Lambda implements Function0<Integer> {
    final /* synthetic */ int $firstIdx;

    NonZeroFirstStrategy$findCharOrder$replaceList$3(int r1) {
        this.$firstIdx = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Integer invoke() {
        return Integer.valueOf(this.$firstIdx);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Integer invoke() {
        return invoke();
    }
}
