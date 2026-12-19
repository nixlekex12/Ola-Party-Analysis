package com.yy.hiyo.plugintools.bomb;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.service.t;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.plugintools.bomb.ui.BombResultDialog;
import com.yy.hiyo.plugintools.bomb.ui.BombResultPanel;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombOperatePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.plugintools.bomb.callback.b {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    public static final class a implements x {
        final /* synthetic */ BombOperatePresenter a;

        a(BombOperatePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            d r0 = BombOperatePresenter.jf(this.a);
            Intrinsics.checkNotNullExpressionValue(r0, "service");
            d.Wh(r0, null, 1, null);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public BombOperatePresenter() {
        this.h = k.b(new BombOperatePresenter$service$2(this));
        this.i = k.b(new BombOperatePresenter$dialogManager$2(this));
        this.j = k.b(new BombOperatePresenter$mPanel$2(this));
    }

    public static final /* synthetic */ d jf(BombOperatePresenter r0) {
        return r0.mf();
    }

    private final h kf() {
        return (h) this.i.getValue();
    }

    private final BombResultPanel lf() {
        return (BombResultPanel) this.j.getValue();
    }

    private final d mf() {
        return (d) this.h.getValue();
    }

    private final void nf() {
        e0 r0 = new e0();
        e r1 = ((t) ServiceManagerProxy.getService(t.class)).ep(ToolsID.PluginTools.getId(), RoomPluginType.RPT_KAIKOUZHONG.getValue());
        Object[] r2 = new Object[1];
        if (r1 == null) goto L6;
        String r3 = r1.o();
        if (r3 == null) goto L6;
    L7:
        r2[0] = r3;
        String r4 = x0.l(R.string.tips_play_close, r2);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…ttomItemBean?.text ?: \"\")");
        r0.q(r4);
        String r5 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.dialog_ok)");
        r0.s(r5);
        String r6 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.dialog_btn_no)");
        r0.o(r6);
        r0.n(new a(this));
        kf().x(r0);
        return;
    L6:
        r3 = "";
        goto L7
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void D5() {
        nf();
        j();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.j(mf().Zh().getType());
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void R1() {
        ((BombRankPresenter) getPresenter(BombRankPresenter.class)).b();
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void d(long r3) {
        if (isDestroyed() == true) goto L5;
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_OTHER);
    L5:
        j();
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void dismiss() {
        kf().a();
    }

    public final void j() {
        ((BombRankPresenter) getPresenter(BombRankPresenter.class)).b();
        lf().i();
    }

    public final void pf() {
        BombResultDialog r0 = new BombResultDialog(mf().Zh(), this);
        kf().x(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.q(mf().Zh().getType());
    }

    public final void qf() {
        lf().j(ef());
        if (mf().Zh().isManager() == false) goto L5;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.p(mf().Zh().getType());
        return;
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.o(mf().Zh().getType());
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void xe() {
        ((BombRankPresenter) getPresenter(BombRankPresenter.class)).mf(lf().h());
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.b
    public void y() {
        d r0 = mf();
        Intrinsics.checkNotNullExpressionValue(r0, "service");
        d.fi(r0, null, 1, null);
        j();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.k(mf().Zh().getType());
    }
}
