package com.yy.hiyo.channel.module.recommend.v3.ui;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class PartyTabView$globalFlagsListWindow$2 extends Lambda implements Function0<com.yy.hiyo.channel.module.recommend.base.covermedia.a> {
    final /* synthetic */ PartyTabView this$0;

    PartyTabView$globalFlagsListWindow$2(PartyTabView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PartyTabView r0) {
        invoke$lambda$1$lambda$0(r0);
    }

    private static final void invoke$lambda$1$lambda$0(PartyTabView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.recommend.v2.base.a r0 = PartyTabView.Mc(r2).b(PartyTabView.Fc(r2));
        if (r0 == null) goto L5;
        r0.wa(false);
    L5:
        g r3 = PartyTabView.Nc(r2);
        if (r3 == null) goto L9;
        r3.e(false);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.covermedia.a invoke() {
        PartyTabView.Yc(this.this$0, true);
        Context r3 = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        com.yy.hiyo.channel.module.recommend.base.covermedia.a r0 = new com.yy.hiyo.channel.module.recommend.base.covermedia.a(r3, -1, -2, PartyTabView.Jc(this.this$0), com.yy.appbase.f.c);
        final PartyTabView r1 = this.this$0;
        r0.setOnDismissListener(new p(r1));
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.module.recommend.base.covermedia.a invoke() {
        return invoke();
    }
}
