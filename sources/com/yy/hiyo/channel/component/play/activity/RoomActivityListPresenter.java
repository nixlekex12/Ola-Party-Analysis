package com.yy.hiyo.channel.component.play.activity;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.s;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.gameroom.GameRoomPresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.redpoint.ChannelRedPointManager;
import com.yy.hiyo.channel.module.floatplay.ChannelFloatPlayPresenter;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.PrivilegeAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.gameuser.GetGameInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class RoomActivityListPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.play.activity.g, com.yy.hiyo.channel.component.play.activity.b, j1 {
    private static final String y = "RoomActivityListPresenter";
    private int h;
    private l i;
    private h j;
    private List<ActivityAction> k;
    private List<GameInfo> l;
    private List<ActivityAction> m;
    private List<ActivityAction> n;
    private int o;
    private com.yy.base.event.kvo.helper.a p;
    private final HashMap<String, String> q;
    private Long r;
    private List<ActivityAction> s;
    private com.yy.hiyo.channel.component.play.activity.g.a t;
    private final e u;
    private final g v;
    private final f w;
    private final com.yy.hiyo.channel.base.service.plugin.a.b x;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ RoomActivityListPresenter a;

        a(RoomActivityListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r1, boolean r2) {
            RoomActivityListPresenter.Bf(this.a, true);
            RoomActivityListPresenter.mf(this.a, true);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    class b implements IRoomGameListCallback {
        final /* synthetic */ com.yy.hiyo.game.service.i a;
        final /* synthetic */ RoomActivityListPresenter b;

        b(RoomActivityListPresenter r1, com.yy.hiyo.game.service.i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r2) {
            RoomActivityListPresenter.pf(this.b, this.a.getFloatGameInfoList());
            RoomActivityListPresenter.qf(this.b);
        }
    }

    class c implements com.yy.base.callback.a<GetGameInfoRes> {
        final /* synthetic */ RoomActivityListPresenter a;

        c(RoomActivityListPresenter r1) {
            this.a = r1;
        }

        public void a(GetGameInfoRes r2) {
            RoomActivityListPresenter.rf(this.a).clear();
            if (r2 == null) goto L5;
            RoomActivityListPresenter.rf(this.a).putAll(r2.game_label);
        L5:
            RoomActivityListPresenter.zf(this.a);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(GetGameInfoRes r1) {
            a(r1);
        }
    }

    class d implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ View.OnClickListener a;
        final /* synthetic */ RoomActivityListPresenter b;

        d(RoomActivityListPresenter r1, View.OnClickListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            this.a.onClick(null);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l(RoomActivityListPresenter.kf(), "shoeGameConfirmDialog cancel", new Object[0]);
        }
    }

    private static class e implements com.yy.base.callback.a<ActivityActionList> {
        private final WeakReference<RoomActivityListPresenter> a;

        e(RoomActivityListPresenter r2) {
            this.a = new WeakReference(r2);
        }

        public void a(ActivityActionList r3) {
            RoomActivityListPresenter r0 = this.a.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.isDestroyed() == false) goto L8;
            return;
        L8:
            if (r3 != null) goto L10;
            List<ActivityAction> r4 = Collections.emptyList();
        L11:
            RoomActivityListPresenter.uf(r0, r4);
            RoomActivityListPresenter.sf(r0, r0, RoomActivityListPresenter.tf(r0));
            return;
        L10:
            r4 = r3.list;
            goto L11
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
            a(r1);
        }
    }

    private static class f implements com.yy.base.callback.a<List<ActivityAction>> {
        private final WeakReference<RoomActivityListPresenter> a;

        f(RoomActivityListPresenter r2) {
            this.a = new WeakReference(r2);
        }

        public void a(List<ActivityAction> r5) {
            m.l(RoomActivityListPresenter.kf(), "requestFloatActivities size: %s", new Object[]{Integer.valueOf(r.t(r5))});
            RoomActivityListPresenter r0 = this.a.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.isDestroyed() == false) goto L9;
            return;
        L9:
            if (RoomActivityListPresenter.lf(r0) != null) goto L11;
            r5 = Collections.emptyList();
        L11:
            RoomActivityListPresenter.nf(r0, r5);
            RoomActivityListPresenter.sf(r0, r0, RoomActivityListPresenter.lf(r0));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(List<ActivityAction> r1) {
            a(r1);
        }
    }

    private static class g implements com.yy.base.callback.a<ActivityActionList> {
        private final WeakReference<RoomActivityListPresenter> a;

        g(RoomActivityListPresenter r2) {
            this.a = new WeakReference(r2);
        }

        public void a(ActivityActionList r5) {
            RoomActivityListPresenter r0 = this.a.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.isDestroyed() == false) goto L8;
            return;
        L8:
            if (r5 != null) goto L10;
            return;
        L10:
            if (r.f(r5.list) == true) goto L23;
            ArrayList r1 = new ArrayList();
            Iterator<ActivityAction> r6 = r5.list.iterator();
        L14:
            if (r6.hasNext() == false) goto L16;
            r1.add(new PrivilegeAction(r6.next()));
            goto L14
        L16:
            RoomActivityListPresenter.wf(r0, r1);
            RoomActivityListPresenter.xf(RoomActivityListPresenter.vf(r0));
            if (RoomActivityListPresenter.yf(r0) == null) goto L22;
            RoomActivityListPresenter.zf(r0);
            RoomActivityListPresenter.Af(r0, RoomActivityListPresenter.vf(r0), "privilege_id", "privilege_pannel_show");
            return;
        L22:
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
            a(r1);
        }
    }

    static {
    }

    public RoomActivityListPresenter() {
        this.h = -1;
        this.o = Integer.MIN_VALUE;
        this.p = new com.yy.base.event.kvo.helper.a(this);
        this.q = new HashMap();
        this.r = 0L;
        this.u = new e(this);
        this.v = new g(this);
        this.w = new f(this);
        this.x = new a(this);
    }

    static /* synthetic */ void Af(RoomActivityListPresenter r0, List r1, String r2, String r3) {
        r0.Pf(r1, r2, r3);
    }

    static /* synthetic */ void Bf(RoomActivityListPresenter r0, boolean r1) {
        r0.Rf(r1);
    }

    private void Cf(List<ActivityAction> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Iterator<ActivityAction> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L20;
        ActivityAction r0 = r6.next();
        if (r0 == null) goto L6;
        if (r0.linkType == ActivityAction.LinkShowType.APP) goto L6;
        if (Hf(r0) == true) goto L15;
        if (r0.hasShowRed == true) goto L18;
        ChannelRedPointManager.INSTANCE.setKey(r0.originType, true);
        r0.hasRead = true;
        goto L6
    L18:
        r0.hasRead = ChannelRedPointManager.INSTANCE.checkKey(r0.originType, false);
        goto L6
    L15:
        r0.hasRead = false;
        ChannelRedPointManager.INSTANCE.setKey(r0.originType, false);
        goto L6
    L20:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Vf();
    }

    private void Df() {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.game.service.i.class);
        List<GameInfo> r1 = r0.getFloatGameInfoList();
        if (r1 != null) goto L5;
    L7:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new b(this, r0));
        return;
    L5:
        if (r1.isEmpty() == true) goto L7;
        this.l = r1;
        Nf();
    }

    private static void Ef(List<ActivityAction> r3) {
        if (r.f(r3) == true) goto L12;
        s r0 = (s) ServiceManagerProxy.d().U(s.class);
        if (r0.Wx() == false) goto L18;
        Iterator<ActivityAction> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        if (r0.Cg(String.valueOf(r4.next().id)) == false) goto L8;
        r4.remove();
        goto L8
    L19:
        return;
    L18:
        return;
    }

    private void Gf(RoomActivityListPresenter r3, List<ActivityAction> r4) {
        Cf(r4);
        Ef(r4);
        if (r3.j == null) goto L5;
        r3.Xf();
        r3.Pf(r4, "activity_id", "revenue_act_pannel_show");
    L5:
        ((BottomPresenter) r3.getPresenter(BottomPresenter.class)).Pi();
    }

    private static boolean Hf(ActivityAction r4) {
        if (r4.linkUrl.contains("iscp=true") == true) goto L5;
        return false;
    L5:
        if (((com.yy.hiyo.cp.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.cp.base.a.class)).Iq().getCpApplyCount() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean If() {
        return true;
    }

    private boolean Kf() {
        int r0 = getChannel().T2().Eb(com.yy.appbase.account.b.n());
        if (r0 < 0) goto L7;
        this.h = r0;
        return true;
    L7:
        if (this.h < 0) goto L10;
        this.h = r0;
        return true;
    L10:
        return false;
    }

    private boolean Lf(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L17:
        return false;
    L5:
        if (r5.startsWith("hago://") == false) goto L17;
        String r6 = Uri.parse(r5).getQueryParameter("gameId");     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r6) == true) goto L17;
        if (com.yy.hiyo.channel.cbase.e.b.getBoolean("key_is_show_poker_game_dialog", false) == true) goto L20;
        if (GameCommonConfig.isUnityPokerGame(r6) == false) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L15:
        e = move-exception;
        m.d(y, "isPokerGameUrl Exception: %s", new Object[]{e.toString()});
        goto L17
    }

    private static /* synthetic */ void Mf(ActivityAction r0, View r1) {
        com.yy.hiyo.wallet.base.action.a.a().b(r0);
    }

    private void Nf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r.f(this.l) == true) goto L28;
        List<ActivityAction> r0 = this.m;
        if (r0 == null) goto L11;
        r0.clear();
    L11:
        if (this.m != null) goto L13;
        this.m = new ArrayList(this.l.size());
    L13:
        ArrayList r1 = new ArrayList();
        Iterator<GameInfo> r2 = this.l.iterator();
    L15:
        if (r2.hasNext() == false) goto L20;
        GameInfo r3 = r2.next();
        if (r3.isHide() == true) goto L15;
        ActivityAction r4 = new ActivityAction();
        r4.iconUrl = r3.getIconUrl();
        r4.title = r3.getGname();
        r4.activityType = ActivityAction.ActivityType.FLOAT_GAME.type;
        r4.linkType = ActivityAction.LinkShowType.FLOAT_GAME;
        r4.pictureType = ActivityAction.PictureType.IMAGE;
        r4.linkUrl = r3.gid;
        r4.hasShowRed = false;
        r4.hasRead = true;
        this.m.add(r4);
        r1.add(r3.gid);
        goto L15
    L20:
        Qf(r1);
        Xf();
        return;
    }

    private void Of() {
        this.i = null;
        fd(null);
    }

    private void Pf(List<ActivityAction> r6, String r7, String r8) {
        if (p1.G(getChannel().e()) == true) goto L5;
        return;
    L5:
        if (r.f(r6) == true) goto L23;
        Iterator<ActivityAction> r9 = r6.iterator();
    L8:
        if (r9.hasNext() == false) goto L24;
        ActivityAction r0 = r9.next();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.V4("" + r0.id, r8, r7, r0.linkUrl);
        if (r0.linkType != ActivityAction.LinkShowType.GAME_ROOM) goto L8;
        com.yy.hiyo.channel.cbase.channelhiido.b.a.o(((com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh(), cf());
        goto L8
    L24:
        return;
    }

    private void Qf(List<String> r6) {
        if ((System.currentTimeMillis() - this.r.longValue()) >= 10000) goto L5;
        return;
    L5:
        this.r = Long.valueOf(System.currentTimeMillis());
        ((com.yy.hiyo.wallet.base.e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).Pb(e(), r6, new c(this));
    }

    private void Rf(boolean r7) {
        com.yy.hiyo.wallet.base.action.c r2 = m3();
        if (getChannel() != null) goto L5;
    L9:
        int r3 = 5;
    L10:
        ((com.yy.hiyo.wallet.base.e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), r2, r3, this.u, r7);
        return;
    L5:
        if (getChannel().x() == null) goto L9;
        if (getChannel().x().z0() == false) goto L9;
        r3 = 40;
        goto L10
    }

    private void Sf() {
        ((com.yy.hiyo.wallet.base.floatplay.c) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).hg(getChannel().t3().d4(), true, this.w);
    }

    private void Tf(boolean r7) {
        com.yy.hiyo.wallet.base.action.c r2 = m3();
        if (getChannel() != null) goto L5;
    L9:
        int r3 = 7;
    L10:
        ((com.yy.hiyo.wallet.base.e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), r2, r3, this.v, r7);
        return;
    L5:
        if (getChannel().x() == null) goto L9;
        if (getChannel().x().z0() == false) goto L9;
        r3 = 41;
        goto L10
    }

    private void Vf(View.OnClickListener r3) {
        e0 r0 = new e0();
        r0.q(x0.k(R.string.bocai_dl_tips_confirm_dialog_title));
        r0.n(new d(this, r3));
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(r0);
        com.yy.hiyo.channel.cbase.e.b.putBoolean("key_is_show_poker_game_dialog", true);
    }

    private void Wf() {
        RoomTrack.INSTANCE.reportRouBtnClick(getChannel().e());
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    private void Xf() {
        if (this.j != null) goto L7;
        m.d(y, "updateActionList view is null", new Object[0]);
        return;
    L7:
        if (Jf() == true) goto L10;
        m.d(y, "updateActionList had no isHaveActivityList", new Object[0]);
        return;
    L10:
        ArrayList r0 = new ArrayList();
        if (r.f(this.k) == true) goto L14;
        r0.addAll(this.k);
    L14:
        if (r.f(this.n) == true) goto L17;
        r0.addAll(this.n);
    L17:
        if (r.f(this.m) == true) goto L23;
        Iterator<ActivityAction> r1 = this.m.iterator();
    L20:
        if (r1.hasNext() == false) goto L22;
        ActivityAction r2 = r1.next();
        r2.floatGameLabel = this.q.get(r2.linkUrl);
        goto L20
    L22:
        r0.addAll(this.m);
    L23:
        this.j.qa(r0, this.s);
    }

    private void Yf(ActivityAction r3) {
        if ((r3 instanceof PrivilegeAction) == true) goto L6;
        ChannelRedPointManager.INSTANCE.setKey(r3.originType, true);
    L6:
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).vf();
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Vf();
    }

    public static /* synthetic */ void jf(ActivityAction r0, View r1) {
        Mf(r0, r1);
    }

    static /* synthetic */ String kf() {
        return y;
    }

    static /* synthetic */ List lf(RoomActivityListPresenter r0) {
        return r0.n;
    }

    @NotNull
    private com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r1.m(getChannel().R2().yf().getMode());
        r1.k(getChannel().R2().yf().getPluginId());
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(getChannel().R2().yf()));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    static /* synthetic */ void mf(RoomActivityListPresenter r0, boolean r1) {
        r0.Tf(r1);
    }

    static /* synthetic */ List nf(RoomActivityListPresenter r0, List r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ List pf(RoomActivityListPresenter r0, List r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void qf(RoomActivityListPresenter r0) {
        r0.Nf();
    }

    static /* synthetic */ HashMap rf(RoomActivityListPresenter r0) {
        return r0.q;
    }

    static /* synthetic */ void sf(RoomActivityListPresenter r0, RoomActivityListPresenter r1, List r2) {
        r0.Gf(r1, r2);
    }

    static /* synthetic */ List tf(RoomActivityListPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ List uf(RoomActivityListPresenter r0, List r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ List vf(RoomActivityListPresenter r0) {
        return r0.s;
    }

    static /* synthetic */ List wf(RoomActivityListPresenter r0, List r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ void xf(List r0) {
        Ef(r0);
    }

    static /* synthetic */ h yf(RoomActivityListPresenter r0) {
        return r0.j;
    }

    static /* synthetic */ void zf(RoomActivityListPresenter r0) {
        r0.Xf();
    }

    public ActivityAction Ff(String r5) {
        List<ActivityAction> r0 = this.n;
        if (r0 == null) goto L10;
        Iterator<ActivityAction> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ActivityAction r2 = r1.next();
        if (r5.equals("" + r2.originType) == false) goto L6;
        return r2;
    L10:
        List<ActivityAction> r3 = this.m;
        if (r3 == null) goto L18;
        Iterator<ActivityAction> r4 = r3.iterator();
    L14:
        if (r4.hasNext() == false) goto L26;
        ActivityAction r6 = r4.next();
        if (r6.linkUrl.equals(r5) == false) goto L14;
        return r6;
    L26:
        return null;
    L18:
        return null;
    }

    public boolean Jf() {
        boolean r0 = If();
        int r1 = r.t(this.s);
        int r2 = (r.t(this.k) + r.t(this.n)) + r.t(this.m);
        m.l(y, "isHaveActivityList show: %b, privilegeActSize: %d, size: %d", new Object[]{Boolean.valueOf(r0), Integer.valueOf(r1), Integer.valueOf(r2)});
        if (r1 > 0) goto L6;
        if (r0 == false) goto L8;
        if (r2 > 0) goto L6;
        return false;
    L8:
        return false;
    L6:
        return true;
    }

    public void Uf(com.yy.hiyo.channel.component.play.activity.g.a r1) {
        this.t = r1;
    }

    @Override // com.yy.hiyo.channel.component.play.activity.g
    public void fd(h r4) {
        this.j = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.setOnItemClick(this);
        if (r.f(this.k) == false) goto L8;
        Rf(false);
    L10:
        if (r.f(this.n) == false) goto L12;
        Sf();
    L14:
        if (r.f(this.s) == false) goto L16;
        Tf(false);
    L18:
        if (r.f(this.m) == false) goto L20;
        Df();
    L20:
        Xf();
        return;
    L16:
        Pf(this.s, "privilege_id", "privilege_pannel_show");
        goto L18
    L12:
        Pf(this.k, "activity_id", "revenue_act_pannel_show");
        goto L14
    L8:
        Pf(this.k, "activity_id", "revenue_act_pannel_show");
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r3) {
        super.mo751if(r3);
        getChannel().T2().o2(this);
        this.h = getChannel().T2().Eb(com.yy.appbase.account.b.n());
        Rf(false);
        Sf();
        Tf(false);
        Df();
        CpModuleData r4 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.cp.base.a.class)).Iq();
        this.p.d(r4);
        if (ChannelDefine.n(getChannel().R2().yf().mode) == false) goto L6;
        getChannel().R2().Y2(this.x);
        return;
    }

    @Override // com.yy.hiyo.channel.component.play.activity.g
    public void j() {
        ef().getPanelLayer().jc(this.i, true);
        Of();
        this.t.onHide();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.x);
        getChannel().T2().Q6(this);
        this.k = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.p.a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r2, int r3) {
        super.onMyRoleChanged(r2, r3);
        int r4 = this.o;
        if (r4 == Integer.MIN_VALUE) goto L6;
        if (r4 == r3) goto L6;
        Rf(true);
        Sf();
        Tf(true);
    L6:
        this.o = r3;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r1) {
        if (Kf() == false) goto L6;
        Rf(true);
        Tf(true);
        return;
    }

    @Override // com.yy.hiyo.channel.component.play.activity.b
    public void p6(@Nullable final ActivityAction r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.linkType != null) goto L8;
        return;
    L8:
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L11;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.check_network_and_retry);
        return;
    L11:
        j();
        if ((r7 instanceof PrivilegeAction) == false) goto L14;
        String r1 = "privilege_id";
        String r2 = "privilege_pannel_click";
    L15:
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r3.U4(String.valueOf(r7.id), r1, r2, r7.linkUrl);
        r3.F5();
        Yf(r7);
        r7.hasRead = true;
        ActivityAction.LinkShowType r4 = r7.linkType;
        ActivityAction.LinkShowType r5 = ActivityAction.LinkShowType.APP;
        if (r4 == r5) goto L18;
    L21:
        ActivityAction.LinkShowType r6 = r7.linkType;
        if (r6 != ActivityAction.LinkShowType.FLOAT_GAME) goto L28;
        ((ChannelFloatPlayPresenter) getPresenter(ChannelFloatPlayPresenter.class)).pf(r7);
        r3.K3();
        if ("danzhu".equals(r7.linkUrl) == false) goto L42;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", com.yy.appbase.account.b.n() + "").p("game_id", "danzhu").p("exposure_position", "1").p("exposure_click", "1"));
        return;
    L42:
        return;
    L28:
        if (r6 != ActivityAction.LinkShowType.FLOAT_WEB) goto L32;
        ((ChannelFloatPlayPresenter) getPresenter(ChannelFloatPlayPresenter.class)).qf(r7);
        r3.K3();
        return;
    L32:
        if (r6 != ActivityAction.LinkShowType.GAME_ROOM) goto L35;
        ((GameRoomPresenter) getPresenter(GameRoomPresenter.class)).qf(r7.gameId);
        return;
    L35:
        if (r6 == r5) goto L37;
    L40:
        com.yy.hiyo.wallet.base.action.a.a().b(r7);
        return;
    L37:
        if (Lf(r7.linkUrl) == false) goto L40;
        Vf(new k(r7));
        return;
    L18:
        if (TextUtils.equals(r7.linkUrl, "dazhuanpan") == false) goto L21;
        Wf();
        return;
    L14:
        r1 = "activity_id";
        r2 = "revenue_act_pannel_click";
        goto L15
    }

    @KvoMethodAnnotation(name = "kvo_cp_apply_count", sourceClass = CpModuleData.class)
    public void updateCpApplyNumber(com.yy.base.event.kvo.b r1) {
        if (r1.i() == false) goto L5;
        return;
    L5:
        Cf(this.k);
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).vf();
    }
}
