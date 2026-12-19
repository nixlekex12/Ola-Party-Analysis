package com.yy.hiyo.channel.module.recommend.v5;

import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class PartyPage$updateEntry$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PartyPage this$0;

    PartyPage$updateEntry$1(PartyPage r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(PartyPage r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PartyPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.recommend.v2.common.b r4 = com.yy.hiyo.channel.module.recommend.v2.common.b.a;
        if (PartyPage.wc(r2) != 1) goto L5;
        boolean r5 = true;
    L6:
        com.yy.hiyo.channel.module.recommend.v2.common.b.h(r4, null, Boolean.valueOf(r5), 1, null);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r3) {
        if (r3 == false) goto L5;
        PartyPage.qc(this.this$0).c.getBinding().f.setImageResource(R.drawable.icon_charm_ranking);
        RecycleImageView r4 = PartyPage.qc(this.this$0).c.getBinding().f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.topBar.binding.partyIcon");
        k.Y(r4);
        RecycleImageView r5 = PartyPage.qc(this.this$0).c.getBinding().f;
        final PartyPage r0 = this.this$0;
        r5.setOnClickListener(new f(r0));
        return;
    L5:
        RecycleImageView r6 = PartyPage.qc(this.this$0).c.getBinding().f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.topBar.binding.partyIcon");
        k.E(r6);
    }
}
