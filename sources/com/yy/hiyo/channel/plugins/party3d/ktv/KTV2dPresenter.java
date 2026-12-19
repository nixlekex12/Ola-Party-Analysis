package com.yy.hiyo.channel.plugins.party3d.ktv;

import android.content.DialogInterface;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.ktvtool.base.common.h;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class KTV2dPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.ktvtool.base.callback.f {

    @NotNull
    public static final a j = null;

    @Nullable
    private com.yy.hiyo.ktvtool.base.inter.controller.b h;

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.c i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends h {
        final /* synthetic */ KTV2dPresenter a;

        b(KTV2dPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void c(@NotNull com.yy.hiyo.ktvtool.base.common.f r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            ((ProxyPresenter) this.a.getPresenter(ProxyPresenter.class)).mf(null);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ KTV2dPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;

        c(KTV2dPresenter r1, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            T r0 = this.a.getMvpContext();
            Intrinsics.e(r0);
            if (((com.yy.hiyo.channel.cbase.context.c) r0).getDialogLinkManager() == null) goto L6;
            T r1 = this.a.getMvpContext();
            Intrinsics.e(r1);
            ((com.yy.hiyo.channel.cbase.context.c) r1).getDialogLinkManager().a();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.b.getChannel().T2().Yb(null);
        }
    }

    static {
        j = new a(null);
    }

    public KTV2dPresenter() {
        this.i = new b(this);
    }

    public static /* synthetic */ boolean jf(KTV2dPresenter r0, com.yy.hiyo.channel.cbase.context.c r1) {
        return pf(r0, r1);
    }

    public static /* synthetic */ void kf(KTV2dPresenter r0, DialogInterface r1) {
        qf(r0, r1);
    }

    private final boolean lf() {
        com.yy.base.featurelog.d.b("FTKTVBase", "closeKTV", new Object[0]);
        if (ServiceManagerProxy.d() == null) goto L9;
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        if (r2.U(x.class) == null) goto L9;
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.yy.mediaservice.room.a r0 = ((x) r3.U(x.class)).SE(e(), false);
        if (r0 == null) goto L9;
        r0.setEnableReverb(false);
    L9:
        com.yy.hiyo.ktvtool.base.inter.controller.b r1 = this.h;
        if (r1 == null) goto L14;
        Intrinsics.e(r1);
        r1.a();
        this.h = null;
        return true;
    L14:
        return true;
    }

    private final boolean mf() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.h;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (r0.T0().getMySongList() == null) goto L9;
        com.yy.hiyo.ktvtool.base.inter.controller.b r1 = this.h;
        Intrinsics.e(r1);
        if (r1.T0().hasWhiteRoomConfig() == true) goto L9;
        com.yy.hiyo.ktvtool.base.inter.controller.b r2 = this.h;
        Intrinsics.e(r2);
        int r3 = r2.T0().getMySongList().size();
    L10:
        if (r3 <= 0) goto L13;
        return true;
    L13:
        return false;
    L9:
        r3 = 0;
        goto L10
    }

    private final boolean nf() {
        if (df() == null) goto L5;
        RoomData r0 = df();
        Intrinsics.e(r0);
        return r0.getSeatData().isOnlyInOtherSeat(com.yy.appbase.account.b.n());
    L5:
        return false;
    }

    private static final boolean pf(final KTV2dPresenter r8, com.yy.hiyo.channel.cbase.context.c r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$mvpContext");
        if (r8.mf() == false) goto L6;
        f0 r0 = new f0(x0.k(R.string.tips_delete_song_after_leave_seat), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new c(r8, r9));
        r0.c(new com.yy.hiyo.channel.plugins.party3d.ktv.b(r8));
        T r10 = r8.getMvpContext();
        Intrinsics.e(r10);
        ((com.yy.hiyo.channel.cbase.context.c) r10).getDialogLinkManager().x(r0);
        return true;
    L6:
        return false;
    }

    private static final void qf(KTV2dPresenter r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        T r2 = r0.getMvpContext();
        Intrinsics.e(r2);
        if (((com.yy.hiyo.channel.cbase.context.c) r2).getDialogLinkManager() == null) goto L6;
        T r3 = r0.getMvpContext();
        Intrinsics.e(r3);
        ((com.yy.hiyo.channel.cbase.context.c) r3).getDialogLinkManager().a();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.f
    public void G3() {
        if (nf() == false) goto L5;
        int r0 = 2;
    L6:
        long r2 = getChannel().T2().H(com.yy.appbase.account.b.n());
        m.l("KTV3dPresenter", "Record complete play audio && close mic , status: " + r2, new Object[0]);
        if (e0.f(r2) == false) goto L10;
        t0 r3 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.mediaService");
        t0.a.a(r3, r0, null, 2, null);
        return;
    L10:
        return;
    L5:
        r0 = 1;
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.f
    public void Vd(boolean r10) {
        long r0 = getChannel().T2().H(com.yy.appbase.account.b.n());
        m.l("KTV3dPresenter", "Record complete play audio && close mic , status: " + r0, new Object[0]);
        if (nf() == false) goto L5;
        int r2 = 2;
    L7:
        if (e0.f(r0) == false) goto L11;
        if (r10 == true) goto L11;
        t0 r11 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r11, "channel.mediaService");
        t0.a.a(r11, r2, null, 2, null);
        m.l("KTV3dPresenter", "operLocalMic CLOSE MIC", new Object[0]);
        return;
    L11:
        if (e0.d(r0) == false) goto L16;
        if (r10 == false) goto L17;
        t0 r12 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r12, "channel.mediaService");
        t0.a.b(r12, r2, null, 2, null);
        m.l("KTV3dPresenter", "operLocalMic OPEN MIC", new Object[0]);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r2 = 1;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        ((SeatPresenter) getPresenter(SeatPresenter.class)).Dg(new com.yy.hiyo.channel.plugins.party3d.ktv.a(this, r3));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.hiyo.ktvtool.base.inter.controller.b r2 = this.h;
        if (r2 == null) goto L6;
        Intrinsics.e(r2);
        r2.f();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTKTVBase", "onDestroy", new Object[0]);
        lf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
