package com.yy.hiyo.channel.component.guide;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.play.activity.RoomActivityListPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.e;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.weight.bubble.BubbleLinearLayout;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BottomPopWindowGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a m = null;

    @Nullable
    private View h;

    @NotNull
    private final j i;

    @Nullable
    private ActivityAction j;

    @NotNull
    private final b k;

    @NotNull
    private final Runnable l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.floatplay.b {
        final /* synthetic */ BottomPopWindowGuidePresenter a;

        b(BottomPopWindowGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.floatplay.b
        public void a(@NotNull String r1, @Nullable FromSource r2) {
            Intrinsics.checkNotNullParameter(r1, "playId");
        }

        @Override // com.yy.hiyo.wallet.base.floatplay.b
        public void b(@NotNull String r1, @Nullable FromSource r2) {
            Intrinsics.checkNotNullParameter(r1, "playId");
        }

        @Override // com.yy.hiyo.wallet.base.floatplay.b
        public void c(@NotNull String r6, @Nullable FromSource r7) {
            Intrinsics.checkNotNullParameter(r6, "playId");
            if (r7 != FromSource.ACT_PANEL) goto L5;
        L11:
            m.l("FloatGameGuidePresenter", "destroy SOURCE  " + r7 + ",playid:" + r6, new Object[0]);
            return;
        L5:
            if (d1.g("float_game_gid_key" + r6 + com.yy.appbase.account.b.n(), false) == true) goto L11;
            ActivityAction r8 = ((RoomActivityListPresenter) this.a.getPresenter(RoomActivityListPresenter.class)).Ff(r6);
            if (r8 == null) goto L13;
            BottomPopWindowGuidePresenter r0 = this.a;
            String r1 = r8.title;
            Intrinsics.checkNotNullExpressionValue(r1, "it.title");
            String r9 = r8.iconUrl;
            Intrinsics.checkNotNullExpressionValue(r9, "it.iconUrl");
            BottomPopWindowGuidePresenter.nf(r0, r1, r9);
            d1.u("float_game_gid_key" + r6 + com.yy.appbase.account.b.n(), true);
            return;
        }
    }

    static {
        m = new a(null);
    }

    public BottomPopWindowGuidePresenter() {
        this.i = k.b(BottomPopWindowGuidePresenter$charStorageFileHelper$2.INSTANCE);
        this.k = new b(this);
        this.l = new com.yy.hiyo.channel.component.guide.a(this);
    }

    public static /* synthetic */ void jf(BottomPopWindowGuidePresenter r0) {
        pf(r0);
    }

    public static /* synthetic */ void kf(BottomPopWindowGuidePresenter r0, ActivityActionList r1) {
        rf(r0, r1);
    }

    public static final /* synthetic */ ActivityAction lf(BottomPopWindowGuidePresenter r0) {
        return r0.j;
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

    public static final /* synthetic */ com.yy.hiyo.channel.common.a mf(BottomPopWindowGuidePresenter r0) {
        return r0.sf();
    }

    public static final /* synthetic */ void nf(BottomPopWindowGuidePresenter r0, String r1, String r2) {
        r0.vf(r1, r2);
    }

    private static final void pf(BottomPopWindowGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wf();
    }

    private final void qf() {
        if (r.e(e()) == true) goto L10;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        e r1 = (e) r0.U(e.class);
        if (r1 == null) goto L12;
        r1.Ob(e(), m3(), 19, new com.yy.hiyo.channel.component.guide.b(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void rf(BottomPopWindowGuidePresenter r1, ActivityActionList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xf(r2);
    }

    private final com.yy.hiyo.channel.common.a sf() {
        return (com.yy.hiyo.channel.common.a) this.i.getValue();
    }

    private final void uf(ActivityAction r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (sf().c(String.valueOf(r4.id)) == false) goto L8;
        m.l("FloatGameGuidePresenter", "initPrivilegeBubble return, " + r4.id, new Object[0]);
        return;
    L8:
        this.j = r4;
        u.Z(this.l);
        u.X(this.l, 2000);
    }

    private final void vf(String r8, String r9) {
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).rh() == false) goto L6;
        m.l("FloatGameGuidePresenter", "showPopWindow return, isDynaBubbleShow is true", new Object[0]);
        return;
    L6:
        View r0 = this.h;
        if (r0 == null) goto L10;
        View r2 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.room_act_top_pop, null);
        YYTextView r3 = (YYTextView) r2.findViewById(R.id.tv_tip);
        YYImageView r4 = (YYImageView) r2.findViewById(R.id.gameIcon);
        r3.setText(x0.l(R.string.tips_float_game_guide_text, new Object[]{r8}));
        g.Q(r4, r9);
        View r10 = r2.findViewById(R.id.anchor_pop_container);
        Intrinsics.checkNotNullExpressionValue(r10, "contentView.findViewById….id.anchor_pop_container)");
        BubbleLinearLayout r11 = (BubbleLinearLayout) r10;
        r11.setFillColor(-1);
        r11.setCornerRadius(w0.d(3.0f));
        ((RoomBubblePresenter) getPresenter(RoomBubblePresenter.class)).mf(r0, r11, BottomPopWindowGuidePresenter$showPopWindow$1$1.INSTANCE);
        return;
    }

    private final void wf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (ef().getVisibility() == 0) goto L8;
    L22:
        m.l("FloatGameGuidePresenter", "showPrivilegeBubble return, isDynaBubbleShow is true", new Object[0]);
        return;
    L8:
        if (this.j == null) goto L22;
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).rh() == true) goto L22;
        com.yy.hiyo.channel.common.a r0 = sf();
        ActivityAction r1 = this.j;
        if (r1 == null) goto L14;
        long r2 = r1.id;
    L16:
        if (r0.c(String.valueOf(r2)) == true) goto L22;
        View r3 = this.h;
        if (r3 == null) goto L24;
        RoomBubblePresenter r4 = (RoomBubblePresenter) getPresenter(RoomBubblePresenter.class);
        ActivityAction r5 = this.j;
        Intrinsics.e(r5);
        String r6 = r5.privilegeBubbleText;
        Intrinsics.checkNotNullExpressionValue(r6, "activityAction!!.privilegeBubbleText");
        r4.lf(r3, r6, new BottomPopWindowGuidePresenter$showPrivilegeBubble$1$1(this));
        return;
    L24:
        return;
    L14:
        r2 = 0;
        goto L16
    }

    private final void xf(ActivityActionList r2) {
        if (r2 == null) goto L4;
        List<ActivityAction> r0 = r2.list;
    L5:
        if (r0 != null) goto L7;
        return;
    L7:
        if (r2.list.size() <= 0) goto L11;
        uf(r2.list.get(0));
        return;
    L11:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        qf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((com.yy.hiyo.wallet.base.floatplay.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.floatplay.c.class)).CN(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        u.Z(this.l);
        ((com.yy.hiyo.wallet.base.floatplay.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.floatplay.c.class)).Ch(this.k);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void tf(@Nullable View r3) {
        this.h = r3;
        u.Z(this.l);
        u.X(this.l, 2000);
    }
}
