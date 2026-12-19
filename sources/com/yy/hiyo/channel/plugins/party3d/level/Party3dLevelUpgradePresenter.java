package com.yy.hiyo.channel.plugins.party3d.level;

import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.api.rrec.MeetupNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dLevelUpgradePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    public static final a m = null;

    @NotNull
    private final j h;

    @Nullable
    private Runnable i;

    @Nullable
    private PopupWindow j;

    @NotNull
    private final j k;

    @NotNull
    private final b l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<MeetupNotify> {
        final /* synthetic */ Party3dLevelUpgradePresenter a;

        b(Party3dLevelUpgradePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MeetupNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            if (r3.uri != MeetupNotify.URI.LEVEL3D_RECOM) goto L6;
            m.l("Party3dLevelUpgradePresenter", "room has been recommended!", new Object[0]);
            Party3dLevelUpgradePresenter.nf(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.api.rrec";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MeetupNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        m = new a(null);
    }

    public Party3dLevelUpgradePresenter() {
        this.h = k.b(new Party3dLevelUpgradePresenter$mDialogLinkManager$2(this));
        this.k = k.b(new Party3dLevelUpgradePresenter$upgradeNotify$2(this));
        this.l = new b(this);
    }

    public static /* synthetic */ void jf(Party3dLevelUpgradePresenter r0) {
        vf(r0);
    }

    public static /* synthetic */ void kf(Party3dLevelUpgradePresenter r0, com.yy.hiyo.channel.plugins.party3d.level.bean.d r1) {
        sf(r0, r1);
    }

    public static final /* synthetic */ h lf(Party3dLevelUpgradePresenter r0) {
        return r0.pf();
    }

    public static final /* synthetic */ void mf(Party3dLevelUpgradePresenter r0, com.yy.hiyo.channel.plugins.party3d.level.bean.d r1) {
        r0.rf(r1);
    }

    public static final /* synthetic */ void nf(Party3dLevelUpgradePresenter r0) {
        r0.uf();
    }

    private final h pf() {
        return (h) this.h.getValue();
    }

    private final Party3dLevelUpgradePresenter$upgradeNotify$2.a qf() {
        return (Party3dLevelUpgradePresenter$upgradeNotify$2.a) this.k.getValue();
    }

    private final void rf(final com.yy.hiyo.channel.plugins.party3d.level.bean.d r5) {
        this.i = null;
        m.l("Party3dLevelUpgradePresenter", "showLevelUpDialog upgradeInfo:" + r5, new Object[0]);
        Runnable r0 = new com.yy.hiyo.channel.plugins.party3d.level.a(this, r5);
        if (hf() == true) goto L5;
    L7:
        m.l("Party3dLevelUpgradePresenter", "delay showing dialog", new Object[0]);
        this.i = r0;
        return;
    L5:
        if (com.yy.base.g.t == false) goto L7;
        r0.run();
    }

    private static final void sf(Party3dLevelUpgradePresenter r1, com.yy.hiyo.channel.plugins.party3d.level.bean.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$upgradeInfo");
        r1.tf(r2);
    }

    private final void tf(final com.yy.hiyo.channel.plugins.party3d.level.bean.d r2) {
        this.i = null;
        com.yy.weight.extensions.k.w(this, new Party3dLevelUpgradePresenter$showLevelUpDialogInner$1(this, r2));
    }

    private final void uf() {
        PopupWindow r0 = this.j;
        if (r0 == null) goto L6;
        r0.dismiss();
    L6:
        if (hf() == true) goto L8;
    L10:
        m.l("Party3dLevelUpgradePresenter", "page is invisible now!", new Object[0]);
        return;
    L8:
        if (com.yy.base.g.t == false) goto L10;
        View r1 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.layout_tips_room_recommended, null);
        TextView r2 = (TextView) r1.findViewById(R.id.tv_content);
        r2.setSelected(true);
        r2.setMaxWidth((int) (((double) AbstractWindow.getWindowWidth()) * 0.525d));
        PopupWindow r3 = new PopupWindow(r1, -2, -2);
        r3.setAnimationStyle(R.style.AnimationToastTop);
        r3.showAtLocation(ef(), 49, 0, (AbstractWindow.getWindowHeight() * 3) / 25);
        com.yy.hiyo.channel.cbase.module.party3d.a r4 = com.yy.hiyo.channel.cbase.module.party3d.a.a;
        String r5 = getChannel().R2().yf().getId();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.pluginService.curPluginData.id");
        r4.r(r5);
        this.j = r3;
        u.X(new com.yy.hiyo.channel.plugins.party3d.level.b(this), 5000);
    }

    private static final void vf(Party3dLevelUpgradePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PopupWindow r0 = r1.j;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        r1.j = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        m.l("Party3dLevelUpgradePresenter", "onPageAttach", new Object[0]);
        if (r4 == false) goto L8;
        Runnable r5 = this.i;
        if (r5 == null) goto L9;
        r5.run();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r.o().B(qf());
        r.o().B(this.l);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r4) {
        m.l("Party3dLevelUpgradePresenter", "onPageDetach", new Object[0]);
        super.la(r4);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (hf() == false) goto L15;
        Runnable r4 = this.i;
        if (r4 == null) goto L16;
        r4.run();
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.e) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        m.l("Party3dLevelUpgradePresenter", "onDestroy", new Object[0]);
        z.i().t(com.yy.framework.core.e.e, this);
        r.o().S(qf());
        r.o().S(this.l);
        pf().g();
        PopupWindow r0 = this.j;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.j = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
