package com.yy.hiyo.channel.component.play;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import biz.PluginInfo;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.component.play.activity.RoomActivityListPresenter;
import com.yy.hiyo.channel.component.play.activity.j;
import com.yy.hiyo.channel.component.play.game.GameListPresenter;
import com.yy.hiyo.channel.component.play.game.selector.PluginSelectorPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Detail;
import common.DetailTypeURI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.LoadPluginConfirmReq;
import net.ihago.channel.srv.mgr.LoadPluginConfirmRes;

/* JADX INFO: loaded from: classes6.dex */
public class RoomGameAndActivityListPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.play.a {
    RelativeLayout.LayoutParams h;
    private l i;
    private com.yy.hiyo.channel.component.play.game.e j;
    private GameListPresenter k;
    private j l;
    private RoomActivityListPresenter m;
    private com.yy.hiyo.channel.component.play.b n;
    private h o;
    private boolean p;
    private Runnable q;

    class a extends l.f {
        final /* synthetic */ RoomGameAndActivityListPresenter a;

        a(RoomGameAndActivityListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(l r1, boolean r2) {
            RoomGameAndActivityListPresenter.nf(this.a);
        }
    }

    class b implements com.yy.hiyo.channel.component.play.game.b.a {
        final /* synthetic */ RoomGameAndActivityListPresenter a;

        b(RoomGameAndActivityListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.play.game.b.a
        public void a(GameInfo r3) {
            if (r3 != null) goto L4;
        L8:
            m.l("RoomGameAndActivityListPresenter", "onSelectGame info null", new Object[0]);
            return;
        L4:
            if (this.a.isDestroyed() == true) goto L8;
            this.a.If(r3);
        }

        @Override // com.yy.hiyo.channel.component.play.game.b.a
        public void onHide() {
            if (this.a.isDestroyed() == true) goto L6;
            RoomGameAndActivityListPresenter.pf(this.a);
            return;
        }
    }

    class c extends k<LoadPluginConfirmRes> {
        final /* synthetic */ GameInfo g;
        final /* synthetic */ com.yy.base.callback.a h;
        final /* synthetic */ RoomGameAndActivityListPresenter i;

        c(RoomGameAndActivityListPresenter r1, GameInfo r2, com.yy.base.callback.a r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((LoadPluginConfirmRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.l("RoomGameAndActivityListPresenter", "checkBocaiGameConfig, code:%d, reason:%s", new Object[]{Integer.valueOf(r4), r3});
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_server_error);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.m(0, this.g.getGid());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((LoadPluginConfirmRes) r1, r2, r4);
        }

        public void x(@NonNull LoadPluginConfirmRes r7, long r8, String r10) {
            super.w(r7, r8, r10);
            m.l("RoomGameAndActivityListPresenter", "checkBocaiGameConfig, code:%d，level:%d", new Object[]{Long.valueOf(r8), r7.vip_level});
            com.yy.hiyo.channel.cbase.channelhiido.b.a.m(r7.vip_level.longValue(), this.g.getGid());
            if (r.u(r8) == false) goto L6;
            this.h.onResponse(r7);
            return;
        L6:
            if (r8 != ECode.GAMBLING_NO_PERMIT.getValue()) goto L19;
            String r9 = null;
            Iterator<Detail> r11 = r7.result.details.iterator();
        L9:
            if (r11.hasNext() == false) goto L16;
            Detail r3 = r11.next();
            if (DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue() != r3.type_uri.intValue()) goto L9;
            m.l("RoomGameAndActivityListPresenter", "getShowMsg msgTip:%s", new Object[]{r3.localize_message.message});
            String r4 = r3.localize_message.message;
            if (r4 == null) goto L9;
            r9 = r4;
            goto L9
        L16:
            if (TextUtils.isEmpty(r9) == false) goto L18;
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_server_error);
            m.d("RoomGameAndActivityListPresenter", "无权限开启, msg is empty!", new Object[0]);
            return;
        L18:
            RoomGameAndActivityListPresenter.qf(this.i, r7.vip_level.longValue(), r9, this.g.getGid());
            return;
        L19:
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_server_error);
        }
    }

    class d implements x {
        final /* synthetic */ long a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ RoomGameAndActivityListPresenter c;

        d(RoomGameAndActivityListPresenter r1, long r2, GameInfo r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            RoomGameAndActivityListPresenter.rf(this.c, this.b);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.i(this.a, this.b.getGid());
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("RoomGameAndActivityListPresenter", "showConfirmDialog cancel", new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.a(this.a, this.b.getGid());
        }
    }

    class e implements x {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ RoomGameAndActivityListPresenter c;

        e(RoomGameAndActivityListPresenter r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            String r0 = UriProvider.z0();
            ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r0);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.h(this.a, this.b);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("RoomGameAndActivityListPresenter", "showConfirmDialog cancel", new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.f(this.a, this.b);
        }
    }

    public RoomGameAndActivityListPresenter() {
    }

    private List<com.yy.hiyo.channel.component.play.common.b> Af(boolean r7, boolean r8) {
        ArrayList r1 = new ArrayList();
        if (getChannel() != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
    L12:
        if (r7 == false) goto L14;
        Cf();
        String r9 = x0.k(R.string.title_more_panel_game);
        com.yy.hiyo.channel.component.play.common.b r0 = new com.yy.hiyo.channel.component.play.common.b(this.j, r9);
        r0.d = 2;
        r1.add(r0);
    L14:
        if (r8 == true) goto L16;
    L21:
        return r1;
    L16:
        if (zf().Jf() == false) goto L21;
        Df();
        String r10 = x0.k(R.string.title_voice_room_activity_list);
        if (getChannel().x().z0() == false) goto L20;
        r10 = x0.k(R.string.title_more_panel_activity);
    L20:
        com.yy.hiyo.channel.component.play.common.b r11 = new com.yy.hiyo.channel.component.play.common.b(this.l, r10);
        r11.d = 3;
        r1.add(r11);
        goto L21
    L10:
        if (getChannel().x().z0() == false) goto L12;
        String r3 = x0.k(R.string.title_more_panel_tool);
        ((ChannelToolsPresenter) getPresenter(ChannelToolsPresenter.class)).Lf(-1, -1, -1, -1);
        View r4 = ((ChannelToolsPresenter) getPresenter(ChannelToolsPresenter.class)).Jf();
        r4.setVisibility(0);
        com.yy.hiyo.channel.component.play.common.b r5 = new com.yy.hiyo.channel.component.play.common.b(r4, r3);
        r5.d = 1;
        r1.add(r5);
        goto L12
    L5:
        if (getChannel().Q() == null) goto L7;
        r2 = getChannel().Q().yo();
        goto L8
    }

    private void Bf() {
        ef().getPanelLayer().jc(this.i, true);
        Hf();
    }

    private void Cf() {
        if (this.j != null) goto L10;
        boolean r0 = false;
        if (getChannel() != null) goto L7;
    L9:
        com.yy.hiyo.channel.component.play.game.e r1 = new com.yy.hiyo.channel.component.play.game.e(getContext(), r0);
        this.j = r1;
        r1.setModel(getChannel().R2().yf().mode);
        goto L10
    L7:
        if (getChannel().x() == null) goto L9;
        r0 = getChannel().x().z0();
    L10:
        this.j.setPresenter(yf());
    }

    private void Df() {
        if (this.l != null) goto L5;
        j r0 = new j(getContext(), getChannel().x().z0());
        this.l = r0;
        r0.setModel(getChannel().R2().yf().mode);
    L5:
        ViewGroup r1 = (ViewGroup) this.l.getParent();
        if (r1 == null) goto L8;
        r1.removeView(this.l);
    L8:
        this.l.setPresenter(zf());
        this.l.setTitleVisibility(8);
    }

    private /* synthetic */ void Ef(GameInfo r3, LoadPluginConfirmRes r4) {
        Kf(r4.vip_level.longValue(), r3, r4.msg);
    }

    private /* synthetic */ Unit Ff(GameInfo r1, Boolean r2) {
        if (r2.booleanValue() == false) goto L8;
        if (tf(r1) == true) goto L8;
        Pf(r1);
    L8:
        return Unit.a;
    }

    private /* synthetic */ void Gf(GameInfo r5, Boolean r6) {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L24;
        if (Boolean.TRUE.equals(r6) == false) goto L24;
        if ("micup".equals(r5.gid) == false) goto L9;
    L22:
        m.l("RoomGameAndActivityListPresenter", "onSelectGame 房间发送已准备 %s", new Object[]{r5.gid});
        getChannel().R2().kf(true, null);
        goto L24
    L9:
        if (r5.isRoomCheesGame() == true) goto L24;
        if (r5.isRoomAssistGame() == true) goto L24;
        if (r5.isRoomBocaiGame() == false) goto L24;
        if (((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(r5) == false) goto L24;
        if ("pickme".equals(r5.gid) == true) goto L24;
        if ("ktv".equals(r5.gid) == true) goto L24;
        if (r5.getIsOutterGame() == false) goto L22;
    L24:
        if (Boolean.TRUE.equals(r6) == true) goto L26;
        return;
    L26:
        if (com.yy.hiyo.channel.cbase.utils.a.d(r5) == false) goto L30;
        d1.y("key_last_play_game_gid", r5.gid);
        return;
    }

    private void Hf() {
        this.p = false;
        Runnable r0 = this.q;
        if (r0 == null) goto L5;
        r0.run();
        this.q = null;
    L5:
        this.i = null;
        com.yy.hiyo.channel.component.play.b r1 = this.n;
        if (r1 == null) goto L8;
        r1.w3();
        this.n = null;
    L8:
        GameListPresenter r2 = this.k;
        if (r2 == null) goto L11;
        r2.Dc(null);
    L11:
        RoomActivityListPresenter r3 = this.m;
        if (r3 == null) goto L15;
        r3.fd(null);
    L15:
        if (isDestroyed() == true) goto L18;
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Vf();
        return;
    }

    private void Kf(long r3, GameInfo r5, String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        Pf(r5);
        return;
    L6:
        e0 r0 = new e0();
        r0.w(x0.k(R.string.bocai_tips_confirm_dialog_title));
        r0.q(r6);
        r0.n(new d(this, r3, r5));
        getDialogLinkManager().x(r0);
        com.yy.hiyo.channel.cbase.channelhiido.b.a.r(r3, r5.getGid());
    }

    private void Lf() {
        this.p = true;
        wf();
        this.i.setContent(this.n, this.h);
        ef().getPanelLayer().xc(this.i, true);
        com.yy.hiyo.channel.component.play.b r0 = this.n;
        if (r0 == null) goto L6;
        r0.y3();
        return;
    }

    private void Of(long r2, String r4, String r5) {
        e0 r0 = new e0();
        r0.q(r4);
        r0.s(x0.k(R.string.bocai_tips_refuse_dialog_btn));
        r0.o(x0.k(R.string.dialog_ok));
        r0.n(new e(this, r2, r5));
        getDialogLinkManager().x(r0);
        com.yy.hiyo.channel.cbase.channelhiido.b.a.p(r2, r5);
    }

    private void Pf(@NonNull final GameInfo r5) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class) != null) goto L8;
    L10:
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).Af(com.yy.hiyo.channel.cbase.utils.a.c(r5), r5.gid, r5, new com.yy.hiyo.channel.component.play.e(this, r5));
        return;
    L8:
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L10;
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyRoomMasterPreClose, "");
        goto L10
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    private h getDialogLinkManager() {
        if (this.o != null) goto L6;
        this.o = new h(getContext());
    L6:
        return this.o;
    }

    public static /* synthetic */ void jf(RoomGameAndActivityListPresenter r0, GameInfo r1, Boolean r2) {
        r0.Gf(r1, r2);
    }

    public static /* synthetic */ void kf(RoomGameAndActivityListPresenter r0, GameInfo r1, LoadPluginConfirmRes r2) {
        r0.Ef(r1, r2);
    }

    public static /* synthetic */ Unit lf(RoomGameAndActivityListPresenter r0, GameInfo r1, Boolean r2) {
        return r0.Ff(r1, r2);
    }

    public static /* synthetic */ void mf(RoomGameAndActivityListPresenter r0) {
        r0.Bf();
    }

    static /* synthetic */ void nf(RoomGameAndActivityListPresenter r0) {
        r0.Hf();
    }

    static /* synthetic */ void pf(RoomGameAndActivityListPresenter r0) {
        r0.Bf();
    }

    static /* synthetic */ void qf(RoomGameAndActivityListPresenter r0, long r1, String r3, String r4) {
        r0.Of(r1, r3, r4);
    }

    static /* synthetic */ void rf(RoomGameAndActivityListPresenter r0, GameInfo r1) {
        r0.Pf(r1);
    }

    private boolean tf(final GameInfo r3) {
        if (com.yy.hiyo.channel.cbase.utils.a.c(r3) != 102) goto L6;
        sf(r3, new f(this, r3));
        return true;
    L6:
        return false;
    }

    private void wf() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        this.h = r0;
        r0.addRule(12);
        l r1 = new l(getContext());
        this.i = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        l r2 = this.i;
        r2.setHideAnim(r2.createBottomHideAnimation());
        this.i.setListener(new a(this));
    }

    private void xf() {
        com.yy.hiyo.channel.component.play.b r0 = new com.yy.hiyo.channel.component.play.b(getContext(), getChannel().x().z0());
        this.n = r0;
        r0.setModel(getChannel().R2().yf().mode);
        this.n.setPresenter(this);
    }

    private RoomActivityListPresenter zf() {
        if (this.m != null) goto L6;
        RoomActivityListPresenter r0 = (RoomActivityListPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(RoomActivityListPresenter.class);
        this.m = r0;
        r0.Uf(new com.yy.hiyo.channel.component.play.c(this));
    L6:
        return this.m;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r9, boolean r10) {
        super.Fc(r9, r10);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().mode != 19) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().mode != 14) goto L7;
        return;
    L7:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().mode != 15) goto L10;
        return;
    L10:
        if (com.yy.appbase.unifyconfig.config.k.b.a() == false) goto L14;
        m.l("showGameListPanel", "hago agre " + d1.g("key_voice_room_agreement_showed", false), new Object[0]);
        if (d1.g("key_voice_room_agreement_showed", false) == true) goto L14;
        return;
    L14:
        int r11 = getChannel().v().entry;
        StringBuilder r1 = new StringBuilder();
        r1.append("is im ");
        if (r11 != 178) goto L17;
        boolean r4 = true;
    L18:
        r1.append(r4);
        m.l("showGameListPanel", r1.toString(), new Object[0]);
        if (r11 != 178) goto L21;
        return;
    L21:
        m.l("showGameListPanel", "panel show = " + d1.g("key_is_have_been_shown_panel11", false), new Object[0]);
        StringBuilder r12 = new StringBuilder();
        r12.append("panel isOwner = ");
        if (getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L24;
        boolean r2 = true;
    L25:
        r12.append(r2);
        m.l("showGameListPanel", r12.toString(), new Object[0]);
        if (d1.g("key_is_have_been_shown_panel11", false) == false) goto L28;
        return;
    L28:
        if (getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L34;
        Nf(2);
        d1.u("key_is_have_been_shown_panel11", true);
        return;
    L34:
        return;
    L24:
        r2 = false;
        goto L25
    L17:
        r4 = false;
        goto L18
    }

    public void If(final GameInfo r3) {
        ((PluginSelectorPresenter) getPresenter(PluginSelectorPresenter.class)).kf(r3, new com.yy.hiyo.channel.component.play.d(this, r3));
    }

    public void Jf() {
        if (zf().Jf() == true) goto L5;
        return;
    L5:
        xf();
        this.n.z3(Af(false, true), -1);
        Lf();
    }

    public void Mf(int r3) {
        xf();
        this.n.z3(Af(true, true), r3);
        Lf();
    }

    public void Nf(int r4) {
        xf();
        this.n.z3(Af(true, false), r4);
        Lf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NonNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1) {
        super.mo751if(r1);
        ((GameListPresenter) getPresenter(GameListPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.q = null;
        j r0 = this.l;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        Bf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void sf(GameInfo r4, com.yy.base.callback.a<LoadPluginConfirmRes> r5) {
        PluginInfo r0 = new PluginInfo.Builder().type(Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)).pid(r4.getGid()).build();
        LoadPluginConfirmReq r1 = new LoadPluginConfirmReq.Builder().plugin_info(r0).build();
        r.o().M(r1, new c(this, r4, r5));
    }

    public void uf(Runnable r2) {
        if (this.p == false) goto L5;
        this.q = r2;
        return;
    L5:
        r2.run();
    }

    public void vf() {
        com.yy.hiyo.channel.component.play.b r0 = this.n;
        if (r0 == null) goto L6;
        r0.s3();
        return;
    }

    public com.yy.hiyo.channel.component.play.game.b yf() {
        if (this.k != null) goto L6;
        GameListPresenter r0 = (GameListPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(GameListPresenter.class);
        this.k = r0;
        r0.Af(new b(this));
    L6:
        return this.k;
    }
}
