package com.yy.hiyo.share.hagoshare.selectpage;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.share.base.g;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class ShareSelectorController$realHandleRecentSessionClick$1$1 extends Lambda implements Function1<CardData, Unit> {
    final /* synthetic */ CardData $cardData;
    final /* synthetic */ com.yy.hiyo.share.hagoshare.selectpage.main.data.a $item;
    final /* synthetic */ ShareSelectorController this$0;

    ShareSelectorController$realHandleRecentSessionClick$1$1(com.yy.hiyo.share.hagoshare.selectpage.main.data.a r1, CardData r2, ShareSelectorController r3) {
        this.$item = r1;
        this.$cardData = r2;
        this.this$0 = r3;
        super(1);
    }

    public static /* synthetic */ void a(CardData r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(CardData r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        com.yy.hiyo.share.hagoshare.core.c.a.d(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CardData r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final CardData r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        if (this.$item.e() != 0) goto L11;
        this.$cardData.setToUid(this.$item.f());
        if (4 != this.$cardData.getSource()) goto L7;
    L10:
        u.X(new d(r5), 100);
    L17:
        g r0 = ShareSelectorController.uO(this.this$0);
        if (r0 == null) goto L24;
        g.a r1 = new g.a(1, "success");
        com.yy.hiyo.share.hagoshare.selectpage.main.data.a r2 = this.$item;
        CardData r3 = this.$cardData;
        if (r2.e() != 0) goto L22;
        r1.f(r3.getToUid());
    L23:
        r0.a(r1);
        goto L24
    L22:
        r1.e(r3.getToChannelId());
    L24:
        a.a.b(r5);
        return;
    L7:
        if (3 == this.$cardData.getSource()) goto L10;
        com.yy.hiyo.share.hagoshare.core.c.a.d(r5);
        goto L17
    L11:
        this.$cardData.setToChannelId(this.$item.c());
        if (Intrinsics.c(this.$cardData.getType(), "voice_channel") == false) goto L16;
        CardData r4 = this.$cardData;
        if ((r4 instanceof SmallCardData) == false) goto L16;
        SmallCardData r6 = (SmallCardData) r4;
        r6.setJumpUrl(r6.getJumpUrl() + "&isBackToGroup=true");
    L16:
        com.yy.hiyo.share.hagoshare.core.c.a.c(this.$cardData);
        goto L17
    }
}
