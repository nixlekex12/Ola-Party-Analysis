package com.yy.hiyo.channel.component.channellist.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class BeanTipsLayout$setViewModel$2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BeanTipsLayout this$0;

    BeanTipsLayout$setViewModel$2(BeanTipsLayout r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r1) {
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r1)) == true) goto L6;
        com.yy.weight.extensions.k.E(this.this$0);
        return;
    }
}
