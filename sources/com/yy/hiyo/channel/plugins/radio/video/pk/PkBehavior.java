package com.yy.hiyo.channel.plugins.radio.video.pk;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import biz.ChannelCarouselType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.pk.point.c;
import com.yy.hiyo.channel.plugins.radio.bottom.RadioBottomPresenterV2;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkBehavior implements com.yy.hiyo.pk.base.video.create.b {

    @NotNull
    private final VideoPkPresenter a;

    public static final class a implements com.yy.hiyo.channel.pk.point.a {
        a() {
        }

        @Override // com.yy.hiyo.channel.pk.point.a
        public void a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "pkBar");
        }

        @Override // com.yy.hiyo.channel.pk.point.a
        public void onDestroy() {
        }

        @Override // com.yy.hiyo.channel.pk.point.a
        @NotNull
        public String x() {
            return "";
        }
    }

    public PkBehavior(@NotNull VideoPkPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public long K() {
        return this.a.getChannel().t3().K();
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public boolean O(long r3) {
        if (this.a.isDestroyed() == false) goto L7;
        return false;
    L7:
        return this.a.getChannel().t3().O(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    @NotNull
    public e0 a() {
        e0 r0 = this.a.ef().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "presenter.window.panelLayer");
        return r0;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void b(long r10, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "roomId");
        ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Cf(r10, false, OpenProfileFrom.FROM_SEAT, null, r12, Long.valueOf(r10));
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    @NotNull
    public com.yy.hiyo.channel.pk.point.a c(@NotNull String r10, @NotNull com.yy.hiyo.channel.pk.point.b r11, @NotNull Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "pkId");
        Intrinsics.checkNotNullParameter(r11, "proxyViewModel");
        Intrinsics.checkNotNullParameter(r12, "onEnd");
        if (this.a.isDestroyed() == false) goto L5;
    L9:
        String r13 = com.yy.appbase.extensions.b.a(this);
        StringBuilder r14 = new StringBuilder();
        r14.append("getGiftIcon is null? :");
        if (this.a.getGiftIcon() != null) goto L12;
        boolean r15 = true;
    L13:
        r14.append(r15);
        m.l(r13, r14.toString(), new Object[0]);
        return new a();
    L12:
        r15 = false;
        goto L13
    L5:
        if (this.a.getGiftIcon() == null) goto L9;
        return ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).nf(this.a.eg(), new PkBehavior$createPkPointModule$2(this), r10, this.a.getChannel().getOwnerUid(), r11, r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.b
    public void d(boolean r4) {
        m.l("PkBehavior", "onCheckLinkMicStatus, isLinkMic=" + r4, new Object[0]);
        if (((ChannelPageContext) this.a.getMvpContext()).isDestroy() == true) goto L6;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).kf(r4, 2);
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void e(@Nullable String r3, int r4) {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        BasePresenter r0 = this.a.getPresenter(BottomPresenter.class);
        if ((r0 instanceof RadioBottomPresenterV2) == false) goto L8;
        RadioBottomPresenterV2 r1 = (RadioBottomPresenterV2) r0;
    L9:
        if (r1 == null) goto L12;
        r1.Gj(r3, r4);
        return;
    L12:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void f(long r3) {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_SEAT);
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void g(int r3, @NotNull com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).mf(GiftChannel.VIDEO_PK_CHANNEL.getChannel(), r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.b
    @NotNull
    public Context getContext() {
        FragmentActivity r0 = ((ChannelPageContext) this.a.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "presenter.mvpContext.context");
        return r0;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    @NotNull
    public ViewGroup h() {
        return ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).Zf();
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void hideMatchingView() {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).hideMatchingView();
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void i() {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).yf(11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.b
    public boolean isCarousel() {
        if (((ChannelPageContext) this.a.getMvpContext()).getChannel().t().baseInfo.carouselType != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (((ChannelPageContext) this.a.getMvpContext()).getChannel().t().baseInfo.carouselType == ChannelCarouselType.CCT_UNION.getValue()) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void j(int r3) {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(11);
        r0.setSelectPropPacketTab(true);
        r0.setPropId(r3);
        ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
    }

    @NotNull
    public final VideoPkPresenter k() {
        return this.a;
    }

    @Override // com.yy.hiyo.pk.base.video.create.b
    public void o0(@NotNull com.yy.appbase.floatnotice.a r3) {
        Intrinsics.checkNotNullParameter(r3, "notice");
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).o0(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.b
    public void sendMsg(@NotNull CharSequence r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        j r1 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
        Intrinsics.e(r1);
        if (r10 > 0) goto L8;
        BaseImMsg r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().y(r9.toString());
        if (r11 == null) goto L14;
    L6:
        r1.b8(r11);
        return;
    L14:
        return;
    L8:
        if (r10 != com.yy.appbase.account.b.n()) goto L11;
        r1.w6(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().Q("", r9, ((ChannelPageContext) this.a.getMvpContext()).getChannel().t3().d4()));
        return;
    L11:
        if (r10 != ((ChannelPageContext) this.a.getMvpContext()).getChannel().getOwnerUid()) goto L13;
        r1.V1(r9.toString());
        return;
    L13:
        m.d("PkBehavior", "sendMsg msg " + r9 + ", from " + r10, new Object[0]);
        r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j("", r9, 0, r10);
        goto L6
    }
}
