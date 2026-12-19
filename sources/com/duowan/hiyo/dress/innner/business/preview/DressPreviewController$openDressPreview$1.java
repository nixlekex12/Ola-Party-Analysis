package com.duowan.hiyo.dress.innner.business.preview;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class DressPreviewController$openDressPreview$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ b this$0;

    DressPreviewController$openDressPreview$1(b r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r2) {
        b.uO(this.this$0, r2);
    }
}
