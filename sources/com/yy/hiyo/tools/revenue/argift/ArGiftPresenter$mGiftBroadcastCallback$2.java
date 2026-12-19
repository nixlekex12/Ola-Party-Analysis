package com.yy.hiyo.tools.revenue.argift;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class ArGiftPresenter$mGiftBroadcastCallback$2 extends Lambda implements Function0<com.yy.hiyo.channel.cbase.tools.f> {
    final /* synthetic */ ArGiftPresenter this$0;

    ArGiftPresenter$mGiftBroadcastCallback$2(ArGiftPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ArGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        invoke$lambda$7(r0, r1);
    }

    public static /* synthetic */ void b(ArGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Integer r2) {
        invoke$lambda$7$lambda$4$lambda$3(r0, r1, r2);
    }

    private static final void invoke$lambda$7(final ArGiftPresenter r5, final com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        ArGiftPresenter.uf(r5, r6);
        Object r1 = null;
        String r2 = null;
        if (r5.getChannel().R2().yf().isVideoMode() == false) goto L5;
    L6:
        GiftItemInfo r0 = r6.p();
        if (r0 == null) goto L9;
        String r3 = r0.getArOfRescource();
    L11:
        if (TextUtils.isEmpty(r3) == false) goto L17;
    L12:
        StringBuilder r7 = new StringBuilder();
        r7.append("return giftInfo = ");
        GiftItemInfo r8 = r6.p();
        if (r8 == null) goto L15;
        r2 = r8.getName();
    L15:
        r7.append(r2);
        m.l("ArGiftPresenter", r7.toString(), new Object[0]);
        return;
    L17:
        List r4 = ArGiftPresenter.rf(r5);
        if (r4 == null) goto L28;
        Iterator r9 = r4.iterator();
    L21:
        if (r9.hasNext() == false) goto L26;
        Object r10 = r9.next();
        if (((SeatItem) r10).isMe() == false) goto L21;
        r1 = r10;
    L26:
        if (((SeatItem) r1) == null) goto L28;
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((com.yy.hiyo.channel.cbase.context.c) r5.getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new i(r5, r6));
    L28:
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r11 = r6.h().h();
        Intrinsics.checkNotNullExpressionValue(r11, "it.giftBroInfo.revUserInfos");
        Iterator<T> r12 = r11.iterator();
    L30:
        if (r12.hasNext() == false) goto L34;
        Boolean r13 = com.yy.hiyo.channel.cbase.module.common.a.a.i().get(Long.valueOf(((com.yy.hiyo.wallet.base.revenue.gift.bean.f) r12.next()).b()));
        if (r13 == null) goto L30;
        ArGiftPresenter.vf(r5, r6, r13.booleanValue());
        goto L30
    L34:
        return;
    L9:
        r3 = null;
        goto L11
    L5:
        if (ChannelDefine.k(r5.getChannel().R2().yf().mode) == false) goto L12;
        goto L6
    }

    private static final void invoke$lambda$7$lambda$4$lambda$3(ArGiftPresenter r5, com.yy.hiyo.wallet.base.revenue.gift.bean.d r6, Integer r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        if (r7.intValue() < 2) goto L5;
        return;
    L5:
        if (r5.isDestroyed() == true) goto L22;
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r8 = r6.h().h();
        Intrinsics.checkNotNullExpressionValue(r8, "it.giftBroInfo.revUserInfos");
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L23;
        if (((com.yy.hiyo.wallet.base.revenue.gift.bean.f) r9.next()).b() != com.yy.appbase.account.b.n()) goto L8;
        GiftItemInfo r0 = r6.p();
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r0, "giftInfo");
        ArGiftPresenter.tf(r5, r0);
        goto L8
    L23:
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.channel.cbase.tools.f invoke() {
        final ArGiftPresenter r0 = this.this$0;
        return new h(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.tools.f invoke() {
        return invoke();
    }
}
