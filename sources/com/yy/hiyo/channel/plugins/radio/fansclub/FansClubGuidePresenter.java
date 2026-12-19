package com.yy.hiyo.channel.plugins.radio.fansclub;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.LvConfigRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FansClubGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    public static final class a implements a0 {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            m.l("FansClubGuidePresenter", "getUserInfo is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L5;
        L7:
            m.l("FansClubGuidePresenter", "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if ((!r3.isEmpty()) == false) goto L7;
            this.a.invoke(r3.get(0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ LvConfigRsp.JoinCondition a;
        final /* synthetic */ int b;
        final /* synthetic */ FansClubGuidePresenter c;

        b(LvConfigRsp.JoinCondition r1, int r2, FansClubGuidePresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r3) {
            if (r3 != null) goto L5;
            m.d("FansClubGuidePresenter", "not find gift info,id: " + this.a.gift_id + " usedChannel: " + this.b, new Object[0]);
            return;
        L5:
            FansClubGuidePresenter.lf(this.c, r3, this.a);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public FansClubGuidePresenter() {
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.h = kotlin.k.a(r0, FansClubGuidePresenter$giftService$2.INSTANCE);
        this.i = kotlin.k.a(r0, new FansClubGuidePresenter$mPayCallback$2(this));
    }

    public static final /* synthetic */ void jf(FansClubGuidePresenter r0, float r1, Function1 r2) {
        r0.nf(r1, r2);
    }

    public static final /* synthetic */ void kf(FansClubGuidePresenter r0, long r1, GiftItemInfo r3, int r4) {
        r0.tf(r1, r3, r4);
    }

    public static final /* synthetic */ void lf(FansClubGuidePresenter r0, GiftItemInfo r1, LvConfigRsp.JoinCondition r2) {
        r0.uf(r1, r2);
    }

    public static final /* synthetic */ void mf(FansClubGuidePresenter r0, LvConfigRsp.JoinCondition r1) {
        r0.vf(r1);
    }

    private final void nf(float r3, Function1<? super Boolean, Unit> r4) {
        if (((Float) Long.valueOf(((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getDiamondAmount())).floatValue() < r3) goto L5;
        boolean r5 = true;
    L6:
        r4.invoke(Boolean.valueOf(r5));
        return;
    L5:
        r5 = false;
        goto L6
    }

    private final com.yy.hiyo.wallet.base.k pf() {
        return (com.yy.hiyo.wallet.base.k) this.h.getValue();
    }

    private final com.yy.hiyo.wallet.base.revenue.pay.c qf() {
        return (com.yy.hiyo.wallet.base.revenue.pay.c) this.i.getValue();
    }

    private final String rf(String r2, int r3) {
        return r2 + x1.s(r3);
    }

    private final void sf(long r4, Function1<? super UserInfoKS, Unit> r6) {
        m.l("FansClubGuidePresenter", "getUserInfo uid=" + r4, new Object[0]);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, new a(r6));
    }

    private final void tf(long r9, GiftItemInfo r11, int r12) {
        String r0 = getChannel().e();
        int r1 = getChannel().R2().yf().mode;
        if (r0 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L11;
    L17:
        m.d("FansClubGuidePresenter", "data failed, channelId: " + r0 + ", mode: " + r1 + " anchorUid: " + r9, new Object[0]);
        return;
    L11:
        if (r1 != 14) goto L17;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r2 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r2.n(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r9, null));
        r2.o(1);
        r2.j(0);
        com.yy.hiyo.wallet.base.k r10 = pf();
        if (r10 == null) goto L19;
        com.yy.hiyo.wallet.base.revenue.prop.e r13 = r10.qm(r0);
        if (r13 == null) goto L20;
        r13.c(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r.e(r2), r11, 14, r12, false));
        return;
    L20:
        return;
    L19:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r4 = false;
        goto L9
    }

    private final void uf(GiftItemInfo r9, LvConfigRsp.JoinCondition r10) {
        com.yy.hiyo.channel.anchorfansclub.a.a.i();
        Object r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.IRoomPage");
        e0 r1 = ((com.yy.hiyo.channel.plugins.voiceroom.d) r0).b().getPanelLayer();
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        final g r7 = new g(r2, r1, r9, (int) r10.num.longValue(), new FansClubGuidePresenter$showGiftPanel$1$panel$1(this));
        r1.xc(r7, true);
        UserInfoKS r3 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(getChannel().t3().K(), null);
        if (TextUtils.isEmpty(r3.avatar) == false) goto L5;
    L7:
        sf(getChannel().t3().K(), new FansClubGuidePresenter$showGiftPanel$1$1(this, r7));
    L8:
        String r4 = r9.getStaticIcon();
        String r5 = r9.getGradeIcon(String.valueOf(r9.getGiftLevel()));
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r4 = r5;
    L11:
        Intrinsics.checkNotNullExpressionValue(r4, "giftUrl");
        String r6 = rf(r4, 50);
        Intrinsics.checkNotNullExpressionValue(r6, "giftUrl");
        String r8 = r9.getName();
        Intrinsics.checkNotNullExpressionValue(r8, "giftInfo.name");
        long r11 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r9);
        Long r12 = r10.num;
        Intrinsics.checkNotNullExpressionValue(r12, "condition.num");
        r7.Z(r6, r8, r11 * r12.longValue());
        return;
    L5:
        if (TextUtils.isEmpty(r3.nick) == true) goto L7;
        r7.setAvatar(r3.avatar + x1.s(75));
        String r13 = r3.nick;
        Intrinsics.checkNotNullExpressionValue(r13, "user.nick");
        r7.setNick(r13);
        goto L8
    }

    private final void vf(LvConfigRsp.JoinCondition r5) {
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).no();
        if (getChannel().R2().yf().isVideoMode() == false) goto L5;
        GiftChannel r0 = GiftChannel.RADIO_VIDEO_USED_CHANNEL;
    L6:
        int r1 = r0.getChannel();
        com.yy.hiyo.wallet.base.k r2 = pf();
        if (r2 == null) goto L10;
        Integer r3 = r5.gift_id;
        Intrinsics.checkNotNullExpressionValue(r3, "condition.gift_id");
        r2.qM(r1, r3.intValue(), new b(r5, r1, this));
        return;
    L10:
        return;
    L5:
        r0 = GiftChannel.RADIO_ROOM_USED_CHANNEL;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).fa(qf());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Xi(qf());
    }
}
