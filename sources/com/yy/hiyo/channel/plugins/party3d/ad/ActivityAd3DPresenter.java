package com.yy.hiyo.channel.plugins.party3d.ad;

import android.view.View;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.weight.YYPlaceHolderView;
import java.util.Calendar;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ActivityAd3DPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.base.callback.a<ActivityActionList>, com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a n = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @Nullable
    private YYFrameLayout i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;
    private boolean l;

    @Nullable
    private ActivityAction m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ ActivityAd3DPresenter a;

        b(ActivityAd3DPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            super.onFinished();
            ActivityAd3DPresenter.mf(this.a);
        }
    }

    static {
        n = new a(null);
    }

    public ActivityAd3DPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.j = k.b(new ActivityAd3DPresenter$svgaView$2(this));
        this.k = k.b(new ActivityAd3DPresenter$imgView$2(this));
    }

    public static /* synthetic */ void jf(ActivityAction r0, ActivityAd3DPresenter r1, View r2) {
        xf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(ActivityAction r0, View r1) {
        wf(r0, r1);
    }

    public static /* synthetic */ void lf(ActivityAd3DPresenter r0) {
        qf(r0);
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r1.m(getChannel().R2().yf().getMode());
        r1.k(getChannel().R2().yf().getPluginId());
        ChannelPluginData r2 = getChannel().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.pluginService.curPluginData");
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r2));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    public static final /* synthetic */ void mf(ActivityAd3DPresenter r0) {
        r0.rf();
    }

    private final YYImageView nf() {
        return (YYImageView) this.k.getValue();
    }

    private final YYSvgaImageView pf() {
        return (YYSvgaImageView) this.j.getValue();
    }

    private static final void qf(ActivityAd3DPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ActivityAction r0 = r1.m;
        if (r0 == null) goto L6;
        r1.vf(r0);
        return;
    }

    private final void rf() {
        com.yy.weight.extensions.k.E(pf());
        com.yy.weight.extensions.k.Y(nf());
    }

    private final void tf() {
        if (uf(getChannel().R2().yf().mode) == false) goto L6;
        com.yy.hiyo.wallet.base.action.c r3 = m3();
        ((com.yy.hiyo.wallet.base.e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), r3, 33, this, true);
        return;
    }

    private final boolean uf(int r2) {
        if (r2 != 12) goto L5;
        return false;
    L5:
        if (r2 != 100) goto L7;
        return false;
    L7:
        if (r2 != 102) goto L9;
        return false;
    L9:
        if (r2 != 200) goto L11;
        return false;
    L11:
        if (r2 == 300) goto L19;
        return true;
    L19:
        return false;
    }

    private final void vf(final ActivityAction r8) {
        if (this.i != null) goto L7;
        m.l("ActivityAd3DPresenter", "update return layer == null", new Object[0]);
        return;
    L7:
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L11;
        m.l("ActivityAd3DPresenter", "next return  game unloadcompleted", new Object[0]);
        this.h.d(getChannel().M2().a());
        return;
    L11:
        if (nf().getParent() != null) goto L16;
        YYFrameLayout r0 = this.i;
        if (r0 == null) goto L15;
        float r5 = 38;
        r0.addView(nf(), w0.d(r5), w0.d(r5));
    L15:
        nf().setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.ad.b(r8));
    L16:
        float r3 = 38;
        com.yy.base.imageloader.g.C(nf(), r8.iconUrl, w0.d(r3), w0.d(r3));
        if (this.l == false) goto L19;
    L28:
        rf();
        return;
    L19:
        if (getChannel().T2().W8() == false) goto L28;
        if (com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("key_ad_3d_act", 0)) == true) goto L28;
        m.l("ActivityAd3DPresenter", "update start svga", new Object[0]);
        this.l = true;
        pf().setOnClickListener(new c(r8, this));
        if (pf().getParent() != null) goto L27;
        YYFrameLayout r9 = this.i;
        if (r9 == null) goto L27;
        r9.addView(pf(), w0.d(r3), w0.d(r3));
    L27:
        d1.x("key_ad_3d_act", System.currentTimeMillis());
        DyResLoader r10 = DyResLoader.a;
        YYSvgaImageView r1 = pf();
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.party3d.a.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ad_act");
        r10.m(r1, r2, true);
        pf().setCallback(new b(this));
        com.yy.weight.extensions.k.Y(pf());
        com.yy.weight.extensions.k.E(nf());
    }

    private static final void wf(ActivityAction r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$action");
        m.l("ActivityAd3DPresenter", "onActivityActionClick " + r2, new Object[0]);
        com.yy.hiyo.wallet.base.action.a.a().b(r2);
    }

    private static final void xf(ActivityAction r3, ActivityAd3DPresenter r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$action");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("ActivityAd3DPresenter", "onActivityActionClick " + r3, new Object[0]);
        com.yy.hiyo.wallet.base.action.a.a().b(r3);
        h.a.a();
        if (r4.pf().m() == false) goto L6;
        m.l("ActivityAd3DPresenter", "loadImg stop svga", new Object[0]);
        r4.pf().I();
        r4.rf();
        return;
    }

    private final void yf(ActivityActionList r3) {
        if (r3 == null) goto L6;
        List<ActivityAction> r0 = r3.list;
        if (r0 == null) goto L6;
        Integer r1 = Integer.valueOf(r0.size());
    L8:
        if (CommonExtensionsKt.o(r1) > 0) goto L13;
        m.l("ActivityAd3DPresenter", "updateActView remove", new Object[0]);
        YYFrameLayout r4 = this.i;
        if (r4 == null) goto L21;
        r4.removeAllViews();
        return;
    L21:
        return;
    L13:
        if (r3 == null) goto L22;
        List<ActivityAction> r5 = r3.list;
        if (r5 == null) goto L23;
        ActivityAction r6 = r5.get(0);
        if (r6 == null) goto L24;
        this.m = r6;
        Intrinsics.e(r6);
        vf(r6);
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L6:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        tf();
        this.h.d(getChannel().T2().g6());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        u.X(new com.yy.hiyo.channel.plugins.party3d.ad.a(this), 1000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.a();
        YYFrameLayout r0 = this.i;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        this.i = null;
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
        sf(r1);
    }

    public void sf(@Nullable ActivityActionList r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        yf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L11;
        if (this.i != null) goto L9;
        this.i = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ActivityAction r0 = this.m;
        if (r0 == null) goto L9;
        vf(r0);
    L9:
        YYFrameLayout r1 = this.i;
        Intrinsics.e(r1);
        ((YYPlaceHolderView) r3).c(r1);
        return;
    L11:
        if (this.i == null) goto L13;
        return;
    L13:
        if ((r3 instanceof YYFrameLayout) == false) goto L20;
        this.i = (YYFrameLayout) r3;
        ActivityAction r4 = this.m;
        if (r4 == null) goto L21;
        vf(r4);
        return;
    L21:
        return;
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class)
    public final void updateSeatChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("ActivityAd3DPresenter", "updateSeatChange", new Object[0]);
        ActivityAction r4 = this.m;
        if (r4 == null) goto L9;
        vf(r4);
        return;
    }
}
