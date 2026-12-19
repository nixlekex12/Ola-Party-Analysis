package com.yy.hiyo.channel.component.play.game;

import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.s;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.l;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.y0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameCategory;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.ihago.rec.srv.home.CatGameType;
import net.ihago.rec.srv.home.FlagType;

/* JADX INFO: loaded from: classes6.dex */
public class GameListPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.play.game.b, com.yy.hiyo.channel.base.play.game.b {
    private com.yy.hiyo.channel.component.play.game.c h;
    private com.yy.hiyo.channel.component.play.game.b.a i;
    private Function0<Unit> j;
    private c k;

    class a implements Function0<Unit> {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ GameListPresenter b;

        a(GameListPresenter r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a() {
            GameListPresenter.jf(this.b, this.a);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return a();
        }
    }

    class b implements h0 {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ GameListPresenter b;

        b(GameListPresenter r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            GameListPresenter.jf(this.b, this.a);
        }
    }

    private static class c implements u {

        @Nullable
        WeakReference<GameListPresenter> a;

        c(GameListPresenter r2) {
            this.a = new WeakReference(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r2, List<GameInfo> r3) {
            if (GameInfoSource.IN_VOICE_ROOM != r2) goto L15;
            WeakReference<GameListPresenter> r4 = this.a;
            if (r4 == null) goto L16;
            GameListPresenter r5 = r4.get();
            if (r5 != null) goto L9;
            return;
        L9:
            if (r5.isDestroyed() == true) goto L19;
            com.yy.hiyo.channel.component.play.game.c r0 = GameListPresenter.kf(r5);
            if (r0 == null) goto L18;
            r0.setPluginGameList(GameListPresenter.lf(r5, r3));
            return;
        L18:
            return;
        L19:
            return;
        L16:
            return;
        }
    }

    public GameListPresenter() {
    }

    private void Bf() {
        m.l("GameListPresenter", "showLimitChangeBocaiGameDialog", new Object[0]);
        l r0 = l.c().l(true).r(true).m(x0.k(R.string.btn_ok)).p(x0.k(R.string.bocai_game_playing_cant_switch)).j();
        getDialogLinkManager().x(r0);
    }

    private void Cf(String r2, GameInfo r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (p1.E(r3.getGname()) == false) goto L8;
        return;
    L8:
        if (r3.isRoomBocaiGame() == false) goto L11;
        zf(r3);
        return;
    L11:
        f0 r4 = new f0.e().e(r2).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new b(this, r3)).a();
        getDialogLinkManager().x(r4);
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    private com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager();
    }

    static /* synthetic */ void jf(GameListPresenter r0, GameInfo r1) {
        r0.zf(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.play.game.c kf(GameListPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ List lf(GameListPresenter r0, List r1) {
        return r0.uf(r1);
    }

    private GameInfo mf() {
        return GameInfo.newBuilder(GameInfoSource.IN_VOICE_ROOM).gname(x0.k(R.string.btn_come_soon)).gameType(-1).build();
    }

    private GameInfo nf(String r2) {
        return GameInfo.newBuilder(GameInfoSource.IN_VOICE_ROOM).gname(r2).gameType(-3).build();
    }

    private com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a pf(GameInfo r2, GameInfo r3) {
        return ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).jf(r2, r3);
    }

    private boolean qf(GameInfo r2) {
        if (r2.isOnlyOwnerShowRadio() == true) goto L5;
    L10:
        return true;
    L5:
        if (getChannel().t3().d4() == 15) goto L10;
        if (getChannel().t3().N() == true) goto L10;
        return false;
    }

    @Nullable
    private GameInfo sf(String r3, List<GameInfo> r4) {
        Iterator<GameInfo> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        GameInfo r0 = r5.next();
        if (TextUtils.equals(r0.gid, r3) == false) goto L4;
        return r0;
    L8:
        return null;
    }

    private List<GameInfo> uf(List<GameInfo> r7) {
        ArrayList r0 = new ArrayList();
        if (r7 == null) goto L49;
        List<GameCategory> r1 = ((i) ServiceManagerProxy.d().U(i.class)).getVoiceRoomGameCategory();
        if (r1 == null) goto L29;
        Iterator<GameCategory> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L31;
        GameCategory r3 = r2.next();
        if (r3.getGameIds() == null) goto L8;
        if (r3.getCatGameType() == CatGameType.ECGT_3D_SCENE.getValue()) goto L8;
        ArrayList r4 = new ArrayList();
        r0.add(nf(r3.getCatName()));
        Iterator<String> r5 = r3.getGameIds().iterator();
    L15:
        if (r5.hasNext() == false) goto L27;
        GameInfo r6 = sf(r5.next(), r7);
        if (r6 == null) goto L15;
        if (wf(r6) == true) goto L15;
        if (z0() == false) goto L25;
        if (r6.getIsOutterGame() == false) goto L25;
        r4.add(r6);
    L25:
        r0.add(r6);
        goto L15
    L27:
        if (r4.isEmpty() == true) goto L8;
        r0.add(nf(x0.k(R.string.teamup_list_title)));
        r0.addAll(r4);
    L31:
        if (z0() == true) goto L33;
        r0.add(mf());
    L33:
        GameInfo r8 = null;
        if (d1.g("radio_from_group_enabled", false) == true) goto L47;
        ChannelDetailInfo r9 = getChannel().t();
        if (r9.baseInfo.isGroupParty() == false) goto L47;
        if (getChannel().t3().S1() == true) goto L40;
    L41:
        Iterator r10 = r0.iterator();
    L43:
        if (r10.hasNext() == false) goto L47;
        GameInfo r11 = (GameInfo) r10.next();
        if ("radio".equals(r11.gid) == false) goto L43;
        r8 = r11;
        goto L47
    L40:
        if (r9.baseInfo.showUid != com.yy.appbase.account.b.n()) goto L41;
    L47:
        if (r8 == null) goto L49;
        r0.remove(r8);
        goto L49
    L29:
        r0.addAll(r7);
    L49:
        return r0;
    }

    private boolean vf(GameInfo r3) {
        if ("multivideo".equals(r3.gid) == false) goto L12;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L14;
        y0<ChannelPermissionData> r5 = r4.HI(false, false, false, "").f();
        if (r5 == null) goto L15;
        ChannelPermissionData r6 = r5.a();
        if (r6 != null) goto L11;
        return true;
    L11:
        return r6.getMultiVideoPermission();
    L15:
        return true;
    L14:
        return true;
    L12:
        return true;
    }

    private boolean wf(GameInfo r4) {
        s r0 = (s) ServiceManagerProxy.d().U(s.class);
        boolean r1 = r0.Wx();
        if (r4 != null) goto L5;
    L15:
        return true;
    L5:
        if (r4.isHide() == true) goto L15;
        if (r1 == false) goto L10;
        if (r0.oI(r4.gid) == true) goto L15;
    L10:
        if (qf(r4) == false) goto L15;
        if (vf(r4) == false) goto L15;
        return false;
    }

    private boolean xf() {
        if (getChannel().R2().yf().mode == 102) goto L5;
    L7:
        return false;
    L5:
        if (((com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh() == false) goto L7;
        return true;
    }

    private boolean yf(@Nullable GameInfo r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        m1 r1 = (m1) ServiceManagerProxy.getService(m1.class);
        if (r5.getIsOutterGame() == false) goto L12;
        if (r1 == null) goto L12;
        if (r1.XH(false, null).getHaveEnterGangUpRoom() == true) goto L12;
        m.l("GameListPresenter", "ShowTeamUpMatchOptimizationStrategyDialog", new Object[0]);
        Message r0 = Message.obtain();
        this.j = new a(this, r5);
        r0.what = com.yy.appbase.a.r.f;
        r0.obj = new com.yy.hiyo.teamup.list.config.a.C2351a(e(), r5, this.j);
        v.r().v(r0);
        return true;
    L12:
        return false;
    }

    private void zf(@NonNull GameInfo r4) {
        this.i.a(r4);
        if (getChannel().R2() != null) goto L5;
    L7:
        String r0 = "";
    L8:
        RoomTrack.INSTANCE.changeGameClick(getChannel().e(), r4.gid, r0);
        return;
    L5:
        if (getChannel().R2().yf() == null) goto L7;
        r0 = getChannel().R2().yf().getId();
        goto L8
    }

    public void Af(com.yy.hiyo.channel.component.play.game.b.a r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.channel.component.play.game.b
    public void Dc(com.yy.hiyo.channel.component.play.game.c r3) {
        this.h = r3;
        if (r3 == null) goto L8;
        r3.setOnItemClick(this);
        this.h.setPluginGameList(uf(tf()));
        if (r.f(tf()) == false) goto L9;
        m.w("GameListPresenter", "setIView, 游戏列表为空", new Object[0]);
        this.k = new c(this);
        ((i) ServiceManagerProxy.d().U(i.class)).addGameInfoListener(this.k, true);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(null);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    public String e() {
        return getChannel().e();
    }

    @Override // com.yy.hiyo.channel.component.play.game.b
    public void j() {
        m.l("GameListPresenter", "hidePanel", new Object[0]);
        this.h = null;
        this.i.onHide();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.k == null) goto L5;
        ((i) ServiceManagerProxy.d().U(i.class)).removeGameInfoListener(this.k);
        this.k.a = null;
        this.k = null;
    L5:
        this.j = null;
    }

    public void rf() {
        Iterator<GameInfo> r0 = uf(tf()).iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        GameInfo r1 = r0.next();
        com.yy.hiyo.channel.component.redpoint.a r2 = com.yy.hiyo.channel.component.redpoint.a.a;
        boolean r3 = r2.a(r1.gid, false);
        if (r1.getVoiceRoomFlag() == FlagType.FlagTypeNew.getValue()) goto L7;
        r2.d(r1.gid);
        goto L4
    L7:
        if (r3 == true) goto L8;
        r2.e(r1.gid, false);
        goto L4
    L8:
        r1.setVoiceRoomFlag(-1);
        goto L4
    L12:
        if (com.yy.hiyo.channel.component.redpoint.a.a.b() == false) goto L24;
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Vf();
        return;
    }

    @Nullable
    public List<GameInfo> tf() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return null;
    L5:
        if (ServiceManagerProxy.d().U(i.class) != null) goto L7;
        return null;
    L7:
        return ((i) ServiceManagerProxy.d().U(i.class)).getInVoiceRoomGameInfoList();
    }

    @Override // com.yy.hiyo.channel.base.play.game.b
    public void y1(@Nullable GameInfo r8) {
        if (isDestroyed() == false) goto L7;
        m.c("GameListPresenter", "onClick ", new IllegalStateException("isDestroy"), new Object[0]);
        return;
    L7:
        if (r8 != null) goto L9;
    L11:
        if (r8 != null) goto L13;
    L22:
        m.l("GameListPresenter", "onClick info: %s", new Object[]{r8});
        if (r8 != null) goto L30;
        m.d("GameListPresenter", "game click, but game info is null", new Object[0]);
        if (com.yy.base.g.f == true) goto L28;
        return;
    L28:
        throw new IllegalArgumentException("why game info is null");
    L30:
        if (com.yy.hiyo.channel.base.play.game.a.a.a(r8) == false) goto L34;
        m.l("GameListPresenter", "come soon click", new Object[0]);
        return;
    L34:
        if (r8.getGameMode() == 8) goto L37;
        m.d("GameListPresenter", "can not select the game:%s", new Object[]{r8});
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_operate_failed), 0);
        return;
    L37:
        int r3 = getChannel().R2().yf().mode;
        if (r3 != 14) goto L46;
        if (getChannel().t3().S1() == true) goto L46;
        if (getChannel().t3().N() == true) goto L46;
        ToastUtils.l(getContext(), R.string.tips_radio_master_change_plguin);
        return;
    L46:
        if (ChannelDefine.g(r3) == false) goto L48;
    L55:
        GameInfo r4 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(getChannel().R2().yf().getPluginId());
        if (r4 != null) goto L58;
    L61:
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r1 = pf(r4, r8);
        if (r1.a == true) goto L64;
        String r9 = r1.b;
        if (TextUtils.isEmpty(r9) == false) goto L84;
        r9 = x0.k(R.string.short_tips_game_close_current);
    L84:
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r9, 0);
        return;
    L64:
        if (xf() == false) goto L68;
        j();
        Bf();
        return;
    L68:
        if (yf(r8) == false) goto L71;
        j();
        return;
    L71:
        if (r4 == null) goto L73;
        String r5 = r4.getGname();
    L74:
        String r2 = r1.c;
        if (com.yy.hiyo.channel.cbase.utils.a.c(r8) != 21) goto L78;
        r2 = x0.l(R.string.short_tips_change_cp_mode_msg, new Object[]{Integer.valueOf(getChannel().T2().E().size())});
    L80:
        j();
        Cf(r2, r8);
        return;
    L78:
        if (TextUtils.isEmpty(r2) == false) goto L80;
        r2 = p1.p(x0.k(R.string.tips_voice_room_switch_mode), new Object[]{r5, r8.getGname()});
        goto L80
    L73:
        r5 = "";
        goto L74
    L58:
        if (p1.k(r4.gid, r8.gid) == false) goto L61;
        m.l("GameListPresenter", "the same game.", new Object[0]);
        j();
        return;
    L48:
        if (com.yy.hiyo.channel.cbase.utils.a.c(r8) == 21) goto L55;
        boolean r0 = yf(r8);
        j();
        if (r0 == false) goto L53;
        return;
    L53:
        zf(r8);
        return;
    L13:
        if (r8.getGameType() != (-2)) goto L22;
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L18;
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "turntable click not network", new Object[0]);
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.check_network_and_retry);
        return;
    L18:
        j();
        RoomTrack.INSTANCE.reportRouBtnClick(e());
        IRevenueToolsModulePresenter r10 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        if (r10 == null) goto L86;
        r10.start();
        return;
    L86:
        return;
    L9:
        if (r8.getGameType() == (-1)) goto L11;
        com.yy.hiyo.channel.component.redpoint.a.a.e(r8.gid, true);
        r8.setVoiceRoomFlag(-1);
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.play.game.b
    public boolean z0() {
        return getChannel().x().z0();
    }
}
