package com.yy.hiyo.tools.revenue;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.radio.IRoomFloatPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.tools.revenue.argift.ArGiftPresenter;
import com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter;
import com.yy.hiyo.tools.revenue.calculator.CalculatorStyleManager;
import com.yy.hiyo.tools.revenue.calculator.PickMeHatPresenter;
import com.yy.hiyo.tools.revenue.calculator.rank.CalculatorRankPresenter;
import com.yy.hiyo.tools.revenue.diypush.DiyPushPresenter;
import com.yy.hiyo.tools.revenue.giftmenu.GiftMenuPresenter;
import com.yy.hiyo.tools.revenue.giftmenuv2.longclick.LongClickGiftMenuNewPresenter;
import com.yy.hiyo.tools.revenue.giftmenuv2.quick.QuickGiftMenuPresenter;
import com.yy.hiyo.tools.revenue.point.PkPointModule;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.tools.revenue.seat.waitqueue.WaitingSeatPresenter;
import com.yy.hiyo.tools.revenue.turntable.TurnTablePresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RevenueToolsModulePresenter extends IRevenueToolsModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ Ref$ObjectRef<com.yy.appbase.callback.b<Boolean>> c;

        a(Ref$IntRef r1, Ref$IntRef r2, Ref$ObjectRef<com.yy.appbase.callback.b<Boolean>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            this.a.element = 2;
            int r6 = this.b.element;
            if (r6 != 1) goto L8;
            com.yy.appbase.callback.b<Boolean> r7 = this.c.element;
            if (r7 == null) goto L7;
            r7.O1(Boolean.TRUE, new Object[0]);
        L7:
            this.c.element = null;
            return;
        L8:
            if (r6 != 2) goto L13;
            com.yy.appbase.callback.b<Boolean> r8 = this.c.element;
            if (r8 == null) goto L7;
            r8.O1(Boolean.FALSE, new Object[0]);
            goto L7
        }

        public void a(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            Ref$IntRef r7 = this.a;
            Boolean r0 = Boolean.TRUE;
            if (Intrinsics.c(r5, r0) == false) goto L5;
            int r8 = 1;
        L6:
            r7.element = r8;
            if (this.a.element == 1) goto L15;
            int r9 = this.b.element;
            if (r9 == 1) goto L15;
            if (r9 != 2) goto L20;
            com.yy.appbase.callback.b<Boolean> r10 = this.c.element;
            if (r10 == null) goto L18;
            r10.O1(Boolean.FALSE, new Object[0]);
        L18:
            this.c.element = null;
            return;
        L20:
            return;
        L15:
            com.yy.appbase.callback.b<Boolean> r11 = this.c.element;
            if (r11 == null) goto L18;
            r11.O1(r0, new Object[0]);
            goto L18
        L5:
            r8 = 2;
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ Ref$ObjectRef<com.yy.appbase.callback.b<Boolean>> c;

        b(Ref$IntRef r1, Ref$IntRef r2, Ref$ObjectRef<com.yy.appbase.callback.b<Boolean>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            this.a.element = 2;
            int r6 = this.b.element;
            if (r6 != 1) goto L8;
            com.yy.appbase.callback.b<Boolean> r7 = this.c.element;
            if (r7 == null) goto L7;
            r7.O1(Boolean.TRUE, new Object[0]);
        L7:
            this.c.element = null;
            return;
        L8:
            if (r6 != 2) goto L13;
            com.yy.appbase.callback.b<Boolean> r8 = this.c.element;
            if (r8 == null) goto L7;
            r8.O1(Boolean.FALSE, new Object[0]);
            goto L7
        }

        public void a(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            Ref$IntRef r7 = this.a;
            Boolean r0 = Boolean.TRUE;
            if (Intrinsics.c(r5, r0) == false) goto L5;
            int r8 = 1;
        L6:
            r7.element = r8;
            int r9 = this.b.element;
            if (r9 != 1) goto L9;
        L15:
            com.yy.appbase.callback.b<Boolean> r10 = this.c.element;
            if (r10 == null) goto L22;
            r10.O1(r0, new Object[0]);
            return;
        L22:
            return;
        L9:
            if (this.a.element == 1) goto L15;
            if (r9 != 2) goto L19;
            com.yy.appbase.callback.b<Boolean> r11 = this.c.element;
            if (r11 == null) goto L20;
            r11.O1(Boolean.FALSE, new Object[0]);
            return;
        L20:
            return;
        L19:
            return;
        L5:
            r8 = 2;
            goto L6
        }
    }

    public RevenueToolsModulePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Af() {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).uf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Bf() {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).vf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Cf() {
        ((ArGiftPresenter) getPresenter(ArGiftPresenter.class)).Nf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Df(@NotNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).wf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Ef(boolean r2) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).xf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    @NotNull
    public com.yy.hiyo.channel.cbase.tools.c Ff(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "placeView");
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "placeView.context");
        com.yy.hiyo.tools.revenue.calculator.ui.c r0 = new com.yy.hiyo.tools.revenue.calculator.ui.c(r1, B());
        r4.c(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Gf(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "placeView");
        ((QuickGiftMenuPresenter) getPresenter(QuickGiftMenuPresenter.class)).ta(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void H0(@Nullable com.yy.hiyo.channel.cbase.tools.f r2) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).H0(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Hf(@Nullable com.yy.hiyo.channel.cbase.tools.h r2) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).yf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void If(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "sendGiftCallback");
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).zf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Jf() {
        ((CalculatorPresenter) getPresenter(CalculatorPresenter.class)).Wf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Kf() {
        ((CalculatorRankPresenter) getPresenter(CalculatorRankPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Lf() {
        ((GiftMenuPresenter) getPresenter(GiftMenuPresenter.class)).wf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Mf(@NotNull View r3, long r4, @NotNull BubbleStyle.ArrowDirection r6) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r6, "arrow");
        if (B() != 22) goto L7;
        LongClickGiftMenuNewPresenter r0 = (LongClickGiftMenuNewPresenter) getPresenter(LongClickGiftMenuNewPresenter.class);
        if (r0 == null) goto L9;
        r0.If(r3, r4, r6);
        return;
    L9:
        return;
    L7:
        ((GiftMenuPresenter) getPresenter(GiftMenuPresenter.class)).xf(r3, r4, r6);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Nf(@NotNull View r14, long r15, @NotNull BubbleStyle.ArrowDirection r17, @NotNull String r18, @NotNull List<PackageGiftInfo> r19) {
        Intrinsics.checkNotNullParameter(r14, "view");
        Intrinsics.checkNotNullParameter(r17, "arrow");
        Intrinsics.checkNotNullParameter(r18, "tips");
        Intrinsics.checkNotNullParameter(r19, "giftList");
        BasePresenter r0 = getPresenter(GiftMenuPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(GiftMenuPresenter::class.java)");
        GiftMenuPresenter.zf((GiftMenuPresenter) r0, r14, r15, r17, r18, r19, 0, 32, null);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Of() {
        ((WaitingSeatPresenter) getPresenter(WaitingSeatPresenter.class)).Lf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Pf(long r2, @Nullable String r4, @Nullable com.yy.hiyo.channel.base.bean.g r5) {
        ((CalculatorRankPresenter) getPresenter(CalculatorRankPresenter.class)).sf(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Qf(long r2, @Nullable Point r4) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Ef(r2, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void Z0(@Nullable com.yy.hiyo.channel.cbase.tools.f r2) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Z0(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void jf(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).lf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void kf(@NotNull com.yy.appbase.roomfloat.a r5) {
        Intrinsics.checkNotNullParameter(r5, "floatMsgInfo");
        BasePresenter r0 = getPresenter(RoomFloatPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(RoomFloatPresenter::class.java)");
        IRoomFloatPresenter.kf((IRoomFloatPresenter) r0, r5, false, 2, null);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void lf() {
        ((DiyPushPresenter) getPresenter(DiyPushPresenter.class)).kf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void mf(int r6, int r7, @NotNull com.yy.appbase.callback.b<Boolean> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (isDestroyed() == false) goto L6;
        r8.O1(Boolean.FALSE, new Object[0]);
        return;
    L6:
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = r8;
        Ref$IntRef r9 = new Ref$IntRef();
        r9.element = -1;
        Ref$IntRef r3 = new Ref$IntRef();
        r3.element = -1;
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).mf(r6, r7, new a(r9, r3, r1));
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).nf(r6, r7, new b(r3, r9, r1));
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    @NotNull
    public com.yy.hiyo.channel.pk.point.a nf(@NotNull YYPlaceHolderView r11, @NotNull Function0<? extends View> r12, @NotNull String r13, long r14, @NotNull com.yy.hiyo.channel.pk.point.b r16, @NotNull Function0<Unit> r17) {
        Intrinsics.checkNotNullParameter(r11, "pkPointHolder");
        Intrinsics.checkNotNullParameter(r12, "giftIcon");
        Intrinsics.checkNotNullParameter(r13, "pkId");
        Intrinsics.checkNotNullParameter(r16, "proxyViewModel");
        Intrinsics.checkNotNullParameter(r17, "onEnd");
        return new PkPointModule(r11, r12, e(), r13, r14, r16, r17);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    @Nullable
    public ViewGroup pf() {
        return ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).pf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    @Nullable
    public String qf(int r2) {
        return CalculatorStyleManager.INSTANCE.getHatUrl(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    @Nullable
    public String rf(long r2) {
        return ((PickMeHatPresenter) getPresenter(PickMeHatPresenter.class)).lf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void sf() {
        ((GiftMenuPresenter) getPresenter(GiftMenuPresenter.class)).tf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void start() {
        ((TurnTablePresenter) getPresenter(TurnTablePresenter.class)).start();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public boolean tf(@Nullable String r2) {
        return ((CalculatorPresenter) getPresenter(CalculatorPresenter.class)).Qf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void uf(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).tf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void vf() {
        ((PickMeHatPresenter) getPresenter(PickMeHatPresenter.class)).mf();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void wf() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.e1;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", getChannel().e());
        ChannelInfo r2 = getChannel().t().baseInfo;
        if (r2 == null) goto L7;
        ThemeItemBean r3 = r2.theme;
        if (r3 == null) goto L7;
        int r4 = r3.getThemeId();
    L8:
        r1.putInt("backgroundId", r4);
        r0.setData(r1);
        v.r().v(r0);
        return;
    L7:
        r4 = -1;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void xf(int r2, @Nullable List<Integer> r3) {
        ((CalculatorPresenter) getPresenter(CalculatorPresenter.class)).Sf(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void yf(int r2) {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Af(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter
    public void zf(@NotNull ShowGiftPanelParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Bf(r2);
    }
}
