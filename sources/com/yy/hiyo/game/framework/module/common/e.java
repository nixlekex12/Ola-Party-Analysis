package com.yy.hiyo.game.framework.module.common;

import android.content.DialogInterface;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.util.x;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.AddFriendResBean;
import com.yy.hiyo.game.framework.bean.FriendBean;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.game.framework.bean.IsFriendResBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.socialplatformbase.data.AdvertiseType;
import ikxd.msg.MsgInnerType;
import ikxd.msg.PushPayloadType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import kotlin.Unit;
import net.ihago.room.srv.follow.EPath;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class e extends k implements com.yy.appbase.service.cocosproxy.b {
    private com.yy.hiyo.game.service.b a;
    private m0 b;
    private com.yy.hiyo.game.framework.module.share.c c;
    private com.yy.hiyo.game.framework.module.share.h d;
    private com.yy.hiyo.game.service.c f;
    private String g;
    private long h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ e d;

        a(e r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = e.xO(this.d, this.a);
            if (r0 == null) goto L5;
            String r1 = r0.optString("gameId");
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.isLoginGuestCallback, e.EO(this.d, new Object[]{"gameId", r1, "isGuest", Boolean.valueOf(com.yy.appbase.account.b.r())}));
            return;
        L5:
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.isLoginGuestCallback, e.EO(this.d, new Object[]{"code", -1, RemoteMessageConst.MessageBody.MSG, "call recharge param is illegal"}));
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ e d;

        b(e r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = e.xO(this.d, this.a);
            if (r0 == null) goto L5;
            String r1 = r0.optString("gameId");
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.rechargeSwitchCallback, e.EO(this.d, new Object[]{"gameId", r1, "isOpen", Boolean.TRUE}));
            return;
        L5:
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.rechargeSwitchCallback, e.EO(this.d, new Object[]{"code", -1, RemoteMessageConst.MessageBody.MSG, "param is illegal"}));
        }
    }

    class c implements DialogInterface.OnDismissListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            e.zO(this.a, null);
        }
    }

    class d implements Runnable {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.yO(this.a) != null) goto L5;
            return;
        L5:
            if (e.AO(this.a) == null) goto L9;
            e.BO(this.a).a();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.e$e, reason: collision with other inner class name */
    class RunnableC1842e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        RunnableC1842e(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.SINGLE_GAME_RELIVE_SHARE;
            r0.obj = this.a;
            this.b.sendMessage(r0);
            this.b.MO().b();
        }
    }

    class f implements com.yy.hiyo.game.framework.bean.b.c {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ e c;

        f(e r1, String r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.framework.bean.b.c
        public void a() {
            m.d("GameCallAppController", "requestFriendList failed", new Object[0]);
        }

        @Override // com.yy.hiyo.game.framework.bean.b.c
        public void onSuccess(List<FriendBean> r8) {
            e.wO(this.c).Pf(this.a, this.b, CocosProxyType.getFriendListCallBack, r8);
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ Map b;
            final /* synthetic */ g c;

            /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.e$g$a$a, reason: collision with other inner class name */
            class C1843a implements com.yy.hiyo.game.service.callback.m {
                final /* synthetic */ a a;

                C1843a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.game.service.callback.m
                public void a(GameInfo r4, com.yy.hiyo.game.service.bean.j r5) {
                    a r0 = this.a;
                    e.CO(r0.c.b, r4, r5, r0.a, r0.b);
                }
            }

            a(g r1, GameInfo r2, Map r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((com.yy.hiyo.game.service.f) this.c.b.getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(new C1843a(this));
            }
        }

        g(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = e.xO(this.b, this.a);
            if (r0 == null) goto L14;
            String r1 = r0.optString("gameId");
            String r4 = r0.optString("sourceGame", "");
            String r2 = r0.optString("exitgameAction", "");
            HashMap r3 = new HashMap();
            r3.put("sourceGame", r4);
            r3.put("exitgameAction", r2);
            if (p1.E(r1) == false) goto L8;
            m.d("GameCallAppController", "handleJumpToGame game id is null!!!", new Object[0]);
            return;
        L8:
            GameInfo r5 = ((com.yy.hiyo.game.service.i) this.b.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1);
            if (r5 != null) goto L12;
            m.d("GameCallAppController", "handleJumpToGame gameInfo:%s is null!!!", new Object[]{r1});
            return;
        L12:
            u.W(new a(this, r5, r3));
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ Map b;
        final /* synthetic */ e c;

        h(e r1, GameInfo r2, Map r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = true;
            m.l("GameCallAppController", "handleJumpToGame has leave! join gameInfo:%s", new Object[]{this.a});
            if (this.a != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == false) goto L10;
            ((com.yy.hiyo.game.service.f) this.c.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Qs(this.a, GameContextDef$JoinFrom.FROM_GAME, this.b);
            return;
        L10:
            ((com.yy.hiyo.newhome.v5.d) this.c.getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).ZK(null);
            return;
        L5:
            if (((IGameService) this.c.getServiceManager().U(IGameService.class)).ry(this.a) == false) goto L7;
            goto L7
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ GameMsgBean a;
            final /* synthetic */ i b;

            a(i r1, GameMsgBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.DO(this.b.b, this.a);
            }
        }

        i(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("GameCallAppController", "sendImMsg reqJson=%s", new Object[]{this.a});
            GameMsgBean r0 = (GameMsgBean) com.yy.base.utils.json.a.j(this.a, GameMsgBean.class);
            if (r0 == null) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "6").p("gid", r0.getGameId()).p("act_uid", String.valueOf(r0.getToUserId())));
        L5:
            u.W(new a(this, r0));
        }
    }

    class j implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ e d;

        class a extends u.i {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((getArg() instanceof Boolean) == true) goto L5;
                return;
            L5:
                if (((Boolean) getArg()).booleanValue() == false) goto L9;
                e.FO(this.a.d);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ u.i b;
            final /* synthetic */ String c;
            final /* synthetic */ j d;

            class a implements com.yy.socialplatformbase.callback.c {
                final /* synthetic */ b a;

                a(b r1) {
                    this.a = r1;
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void a() {
                    com.yy.socialplatformbase.callback.b.i(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
                    com.yy.socialplatformbase.callback.b.k(this, r1);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void c(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.d(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void d() {
                    com.yy.socialplatformbase.callback.b.e(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void e(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.f(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void f(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.h(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ Map g() {
                    return com.yy.socialplatformbase.callback.b.c(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void h() {
                    m.l("GameCallAppController", "showAd onLoggingImpression", new Object[0]);
                    this.a.b.setArg(Boolean.FALSE);
                    e.GO(this.a.d.d);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ String i() {
                    return com.yy.socialplatformbase.callback.b.b(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void j() {
                    com.yy.socialplatformbase.callback.b.o(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
                    com.yy.socialplatformbase.callback.b.g(this, r1);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ int l() {
                    return com.yy.socialplatformbase.callback.b.a(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void m() {
                    com.yy.socialplatformbase.callback.b.m(this);
                }

                @Override // com.yy.socialplatformbase.callback.e
                public void n(com.yy.socialplatformbase.data.a r3) {
                    m.l("GameCallAppController", "showAd onAdLoadSuccess", new Object[0]);
                    this.a.b.setArg(Boolean.FALSE);
                    e.GO(this.a.d.d);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void onAdClicked() {
                    com.yy.socialplatformbase.callback.b.j(this);
                }

                @Override // com.yy.socialplatformbase.callback.e
                public void onError(int r13, String r14) {
                    b r0 = this.a;
                    String r11 = e.EO(r0.d.d, new Object[]{"gid", r0.c, "localAdId", Integer.valueOf(r0.a), "result", 0, RemoteMessageConst.MessageBody.MSG, r13 + r14});
                    m.l("GameCallAppController", "showAd onError res: %s", new Object[]{r11});
                    com.yy.hiyo.game.service.c r6 = e.wO(this.a.d.d);
                    j r15 = this.a.d;
                    r6.y8(r15.b, r15.c, CocosProxyType.showAdCallback, r11);
                    this.a.b.setArg(Boolean.FALSE);
                    e.GO(this.a.d.d);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void onInterstitialDismissed() {
                    b r0 = this.a;
                    String r11 = e.EO(r0.d.d, new Object[]{"gid", r0.c, "localAdId", Integer.valueOf(r0.a), "result", 1, RemoteMessageConst.MessageBody.MSG, "success"});
                    m.l("GameCallAppController", "showAd onInterstitialDismissed res: %s", new Object[]{r11});
                    com.yy.hiyo.game.service.c r6 = e.wO(this.a.d.d);
                    j r1 = this.a.d;
                    r6.y8(r1.b, r1.c, CocosProxyType.showAdCallback, r11);
                    this.a.b.setArg(Boolean.FALSE);
                    e.GO(this.a.d.d);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void onRewardedVideoClosed() {
                    b r0 = this.a;
                    String r11 = e.EO(r0.d.d, new Object[]{"gid", r0.c, "localAdId", Integer.valueOf(r0.a), "result", 1, RemoteMessageConst.MessageBody.MSG, "success"});
                    m.l("GameCallAppController", "showAd onRewardedVideoClosed res: %s", new Object[]{r11});
                    com.yy.hiyo.game.service.c r6 = e.wO(this.a.d.d);
                    j r1 = this.a.d;
                    r6.y8(r1.b, r1.c, CocosProxyType.showAdCallback, r11);
                    this.a.b.setArg(Boolean.FALSE);
                    e.GO(this.a.d.d);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void onRewardedVideoCompleted() {
                    com.yy.socialplatformbase.callback.b.q(this);
                }
            }

            b(j r1, int r2, u.i r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((com.yy.hiyo.wallet.base.h) this.d.d.getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).cx(this.a, new a(this));
            }
        }

        j(e r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r1 = e.xO(this.d, this.a);
            if (r1 == null) goto L9;
            String r11 = r1.optString("gid");
            int r2 = r1.optInt("localAdId");
            if (r2 != 0) goto L8;
            String r20 = e.EO(this.d, new Object[]{"gid", r11, "localAdId", Integer.valueOf(r2), "result", 0, RemoteMessageConst.MessageBody.MSG, "localAdId is illegal, please  check again"});
            m.l("GameCallAppController", "showAd error res: %s", new Object[]{r20});
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.showAdCallback, r20);
            return;
        L8:
            a r3 = new a(this);
            r3.setArg(Boolean.TRUE);
            u.W(new b(this, r2, r3, r11));
            u.X(r3, 50);
            return;
        L9:
            e.wO(this.d).y8(this.b, this.c, CocosProxyType.showAdCallback, e.EO(this.d, new Object[]{"result", 0, RemoteMessageConst.MessageBody.MSG, "call showAd param is illegal"}));
        }
    }

    public e(com.yy.framework.core.m r1, com.yy.hiyo.game.service.b r2, com.yy.hiyo.game.service.c r3) {
        super(r1);
        this.a = r2;
        this.f = r3;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h AO(e r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h BO(e r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ void CO(e r0, GameInfo r1, com.yy.hiyo.game.service.bean.j r2, GameInfo r3, Map r4) {
        r0.OO(r1, r2, r3, r4);
    }

    static /* synthetic */ void DO(e r0, GameMsgBean r1) {
        r0.aP(r1);
    }

    static /* synthetic */ String EO(e r0, Object[] r1) {
        return r0.KO(r1);
    }

    static /* synthetic */ void FO(e r0) {
        r0.dP();
    }

    static /* synthetic */ void GO(e r0) {
        r0.JO();
    }

    private void HO(String r18, long r19, String r21) {
        m.l("GameCallAppController", "checkAdCache context: %s, seqId: %d, reqJson: %s", new Object[]{r18, Long.valueOf(r19), r21});
        JSONObject r1 = WO(r21);
        if (r1 == null) goto L9;
        String r12 = r1.optString("gid");
        int r2 = r1.optInt("localAdId");
        if (r2 != 0) goto L8;
        String r10 = KO(new Object[]{"gid", r12, "localAdId", Integer.valueOf(r2), "result", -1, RemoteMessageConst.MessageBody.MSG, "localAdId is illegal, please  check again"});
        m.l("GameCallAppController", "checkAdCache error res: %s", new Object[]{r10});
        LO().y8(r18, r19, CocosProxyType.checkAdCacheCallback, r10);
        return;
    L8:
        String r11 = KO(new Object[]{"gid", r12, "localAdId", Integer.valueOf(r2), "result", Integer.valueOf(((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).z6(r2) ? 1 : 0), RemoteMessageConst.MessageBody.MSG, "success"});
        m.l("GameCallAppController", "checkAdCache res: %s", new Object[]{r11});
    L10:
        LO().y8(r18, r19, CocosProxyType.checkAdCacheCallback, r11);
        return;
    L9:
        r11 = KO(new Object[]{"result", -1, RemoteMessageConst.MessageBody.MSG, "call checkAdCache param is illegal"});
        goto L10
    }

    private void JO() {
        if (this.mDialogLinkManager != null) goto L5;
        return;
    L5:
        if (this.b == null) goto L10;
        u.W(new d(this));
        return;
    }

    private String KO(Object... r7) {
        if (r7 != null) goto L5;
    L21:
        return "{}";
    L5:
        if (r7.length == 0) goto L21;
        if ((r7.length % 2) != 0) goto L20;
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L16
        int r3 = 0;
    L12:
        if (r3 >= (r7.length - 1)) goto L14;
        r2.put(String.valueOf(r7[r3]), r7[r3 + 1]);     // Catch: JSONException -> L16
        r3 = r3 + 2;     // Catch: JSONException -> L16
        goto L12
    L14:
        return r2.toString();
    L16:
        e = move-exception;
        m.c("GameCallAppController", "formatJson", e, new Object[0]);
        return "{}";
    L20:
        throw new IllegalArgumentException("format json params is illegal");
    }

    private com.yy.hiyo.game.service.c LO() {
        return this.f;
    }

    private void OO(GameInfo r1, com.yy.hiyo.game.service.bean.j r2, GameInfo r3, Map<String, Object> r4) {
        u.W(new h(this, r3, r4));
    }

    private void PO(String r4) {
        m.l("GameCallAppController", "handleJumpToGame json:%s", new Object[]{r4});
        if (p1.G(r4) == false) goto L6;
        u.q(new g(this, r4));
        return;
    }

    private void QO(String r5) {
        m.l("GameCallAppController", "show share json:%s", new Object[]{r5});
        sendMessage(com.yy.hiyo.game.framework.module.share.share.b.a, 0, 0, r5);
    }

    private void SO(String r10, long r11, String r13) {
        m.l("GameCallAppController", "isLoginGuest context: %s, seqId: %d, reqJson: %s", new Object[]{r10, Long.valueOf(r11), r13});
        u.q(new a(this, r13, r10, r11));
    }

    private /* synthetic */ Unit TO(long r7, String r9, long r10, RelationInfo r12) {
        AddFriendResBean r5 = new AddFriendResBean();
        r5.code = 1;
        r5.uid = r7;
        LO().Pf(r9, r10, CocosProxyType.addFriendCallBack, r5);
        return Unit.a;
    }

    private /* synthetic */ Unit UO(long r7, String r9, long r10, Long r12, String r13) {
        AddFriendResBean r5 = new AddFriendResBean();
        r5.code = r12.intValue();
        r5.uid = r7;
        LO().Pf(r9, r10, CocosProxyType.addFriendCallBack, r5);
        return Unit.a;
    }

    private /* synthetic */ void VO(GameMsgBean r10, String r11, String r12, JSONObject r13, UserInfoKS r14) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r15 = n.a.t(r10.getToUserId(), MsgInnerType.kMsgInnerIMJump.getValue(), r11, r12, r13.toString(), x.a(r14.nick, 7) + r10.getContent());
        if (getServiceManager() == null) goto L6;
        ((r) getServiceManager().U(r.class)).wx().c((com.yy.hiyo.im.base.m) r15.first, (ImMessageDBBean) r15.second, null);
        return;
    }

    @Nullable
    private JSONObject WO(String r4) {
        return com.yy.base.utils.json.a.f(r4);
    L4:
        e = move-exception;
        m.c("GameCallAppController", "parseJson ", e, new Object[0]);
        return null;
    }

    private void XO(String r8, long r9) {
        Object r6 = sendMessageSync(com.yy.hiyo.game.framework.msg.a.w);
        if (r6 == null) goto L6;
        LO().Pf(r8, r9, CocosProxyType.queryUserGoldInfoCallback, r6);
        return;
    }

    private void YO(String r10, long r11, String r13) {
        m.l("GameCallAppController", "rechargeSwitch context: %s, seqId: %d, reqJson: %s", new Object[]{r10, Long.valueOf(r11), r13});
        u.q(new b(this, r13, r10, r11));
    }

    private void ZO(String r4, long r5, String r7) {
        m.l("GameCallAppController", "requestAd context: %s, seqId: %d, reqJson: %s", new Object[]{r4, Long.valueOf(r5), r7});
        JSONObject r6 = WO(r7);
        if (r6 == null) goto L12;
        int r8 = r6.optInt("localAdId");
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(this.mContext, "requestAd=" + r8, 0);
    L7:
        if (r8 != 0) goto L10;
        m.l("GameCallAppController", "requestAd error LocalAdId: %s", new Object[]{Integer.valueOf(r8)});
        return;
    L10:
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).el(r8, AdvertiseType.motivation.getValue(), null);
        return;
    }

    private void aP(final GameMsgBean r17) {
        if (r17 != null) goto L6;
        return;
    L6:
        if (getServiceManager() != null) goto L9;
        return;
    L9:
        if (getServiceManager().U(g0.class) != null) goto L11;
        return;
    L11:
        final UserInfoKS r13 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        final String r10 = com.yy.hiyo.game.framework.utils.d.c(com.yy.appbase.account.b.n(), r17.getToUserId());
        JSONObject r5 = com.yy.base.utils.json.a.e();
        final JSONObject r12 = com.yy.base.utils.json.a.e();
        String r7 = "";
        r5.put("gameId", r17.getGameId());     // Catch: Exception -> L18
        r5.put(RemoteMessageConst.Notification.CONTENT, r17.getContent());     // Catch: Exception -> L18
        r5.put("toUserId", r17.getToUserId());     // Catch: Exception -> L18
        r5.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L18
        r5.put("roomId", r17.getRoomId());     // Catch: Exception -> L18
        r5.put("infoPayload", r17.getInfoPayload());     // Catch: Exception -> L18
        r5.put("isShow", true);     // Catch: Exception -> L18
        r12.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L18
        r12.put("msgType", 1);     // Catch: Exception -> L18
        r12.put("type", PushPayloadType.kPushPayloadIm.getValue());     // Catch: Exception -> L18
        r12.put("gameId", r17.getGameId());     // Catch: Exception -> L18
        r12.put(RemoteMessageConst.Notification.CONTENT, r17.getContent());     // Catch: Exception -> L18
        r12.put("toUserId", r17.getToUserId());     // Catch: Exception -> L18
        r12.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L18
        r12.put("roomId", r17.getRoomId());     // Catch: Exception -> L18
        r7 = RO(r17.getContent(), r5.toString());     // Catch: Exception -> L16
        m.l("GameCallAppController", "sendImMsg payloadJson=%s", new Object[]{r5.toString()});     // Catch: Exception -> L16
    L21:
        final String r11 = r7;
        u.q(new com.yy.hiyo.game.framework.module.common.d(this, r17, r10, r11, r12, r13));
        return;
    L16:
        e = e;
    L20:
        m.l("GameCallAppController", e.toString(), new Object[0]);
    L18:
        e = e;
        goto L20
    }

    private void bP(String r2) {
        u.q(new i(this, r2));
    }

    private void cP(String r10, long r11, String r13) {
        m.l("GameCallAppController", "showAd context: %s, seqId: %d, reqJson: %s", new Object[]{r10, Long.valueOf(r11), r13});
        u.q(new j(this, r13, r10, r11));
    }

    private void dP() {
        if (this.mDialogLinkManager != null) goto L6;
        return;
    L6:
        if (this.b != null) goto L8;
        this.b = new m0("", false, false, new c(this));
    L8:
        this.mDialogLinkManager.x(this.b);
    }

    public static /* synthetic */ void tO(e r0, GameMsgBean r1, String r2, String r3, JSONObject r4, UserInfoKS r5) {
        r0.VO(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit uO(e r0, long r1, String r3, long r4, Long r6, String r7) {
        return r0.UO(r1, r3, r4, r6, r7);
    }

    public static /* synthetic */ Unit vO(e r0, long r1, String r3, long r4, RelationInfo r6) {
        return r0.TO(r1, r3, r4, r6);
    }

    static /* synthetic */ com.yy.hiyo.game.service.c wO(e r0) {
        return r0.LO();
    }

    static /* synthetic */ JSONObject xO(e r0, String r1) {
        return r0.WO(r1);
    }

    static /* synthetic */ m0 yO(e r0) {
        return r0.b;
    }

    static /* synthetic */ m0 zO(e r0, m0 r1) {
        r0.b = r1;
        return r1;
    }

    public void IO() {
        m.l("GameCallAppController", "destory", new Object[0]);
        z.i().t(com.yy.framework.core.e.e, this);
        z.i().t(a0.f890J, this);
    }

    public com.yy.hiyo.game.framework.module.share.h MO() {
        if (this.d != null) goto L6;
        this.d = new com.yy.hiyo.game.framework.module.share.h(this.f);
    L6:
        return this.d;
    }

    @NonNull
    public CocosProxyType[] NO() {
        return new CocosProxyType[]{CocosProxyType.getRelationShip, CocosProxyType.addFriend, CocosProxyType.gameScrenShotShare, CocosProxyType.singleGameReliveShare, CocosProxyType.getFriendList, CocosProxyType.isLoginGuest, CocosProxyType.rechargeSwitch, CocosProxyType.queryUserGoldInfo, CocosProxyType.showShareMenu, CocosProxyType.hideShareMenu, CocosProxyType.jumpToGame, CocosProxyType.commonShare};
    }

    public String RO(String r4, String r5) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r1.put("txt", r4);     // Catch: JSONException -> L5
        r2.put("txt", r4);     // Catch: JSONException -> L5
        r1.put("imjump", r2);     // Catch: JSONException -> L5
        r1.put("payload", r5);     // Catch: JSONException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        m.l("GameCallAppController", "initImMsgContent=%s", new Object[]{e.toString()});
        goto L8
    }

    @Override // com.yy.appbase.service.cocosproxy.b
    public String Tu(final String r21, final long r22, int r24, Vector<String> r25) {
        this.g = r21;
        this.h = r22;
        if (r25 != null) goto L5;
    L7:
        String r2 = "";
    L9:
        if (CocosProxyType.getRelationShip.getEvent() != r24) goto L15;
        long r1 = ((GetRelationBean) com.yy.base.utils.json.a.j(r2, GetRelationBean.class)).getUid();     // Catch: Throwable -> L12
        RelationInfo r3 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).zE(r1);     // Catch: Throwable -> L12
        IsFriendResBean r6 = new IsFriendResBean();     // Catch: Throwable -> L12
        r6.relation = r3.getRelation().getValue();     // Catch: Throwable -> L12
        r6.uid = r1;     // Catch: Throwable -> L12
        LO().Pf(r21, r22, CocosProxyType.getRelationShipCallBack, r6);     // Catch: Throwable -> L12
    L62:
        return "";
    L12:
        th = move-exception;
        m.e("GameCallAppController", th);
        goto L62
    L15:
        if (CocosProxyType.addFriend.getEvent() != r24) goto L18;
        final long r18 = ((GetRelationBean) new com.google.gson.e().l(r2, GetRelationBean.class)).getUid();
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Bd(r18, EPath.PATH_OLD_FRIENDS.getValue(), new com.yy.hiyo.game.framework.module.common.b(this, r18, r21, r22), new com.yy.hiyo.game.framework.module.common.c(this, r18, r21, r22));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "5").p("act_uid", String.valueOf(r18)));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Add_Friend_Request"));
        goto L62
    L18:
        if (CocosProxyType.gameScrenShotShare.getEvent() != r24) goto L21;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_GAME_SCREEN_SHOT_SHARE;
        r0.obj = r2;
        sendMessage(r0);
        goto L62
    L21:
        if (CocosProxyType.singleGameReliveShare.getEvent() != r24) goto L24;
        u.W(new RunnableC1842e(this, r2));
        goto L62
    L24:
        if (CocosProxyType.getFriendList.getEvent() != r24) goto L27;
        com.yy.hiyo.game.framework.bean.b.d().h(new f(this, r21, r22));
        goto L62
    L27:
        if (CocosProxyType.sendImMsg.getEvent() != r24) goto L30;
        bP(r2);
        goto L62
    L30:
        if (CocosProxyType.showAd.getEvent() != r24) goto L33;
        cP(r21, r22, r2);
        goto L62
    L33:
        if (CocosProxyType.checkAdCache.getEvent() != r24) goto L36;
        HO(r21, r22, r2);
        goto L62
    L36:
        if (CocosProxyType.requestAd.getEvent() != r24) goto L39;
        ZO(r21, r22, r2);
        goto L62
    L39:
        if (CocosProxyType.isLoginGuest.getEvent() != r24) goto L42;
        SO(r21, r22, r2);
        goto L62
    L42:
        if (CocosProxyType.rechargeSwitch.getEvent() != r24) goto L45;
        YO(r21, r22, r2);
        goto L62
    L45:
        if (CocosProxyType.queryUserGoldInfo.getEvent() != r24) goto L48;
        XO(r21, r22);
        goto L62
    L48:
        if (CocosProxyType.showShareMenu.getEvent() != r24) goto L51;
        QO(r2);
        goto L62
    L51:
        if (CocosProxyType.hideShareMenu.getEvent() != r24) goto L54;
        sendMessage(com.yy.hiyo.game.framework.module.share.share.b.b);
        goto L62
    L54:
        if (CocosProxyType.jumpToGame.getEvent() != r24) goto L57;
        PO(r2);
        goto L62
    L57:
        if (CocosProxyType.commonShare.getEvent() != r24) goto L62;
        if (this.c != null) goto L61;
        this.c = new com.yy.hiyo.game.framework.module.share.c(this.f);
    L61:
        this.c.e(r21, r22, r2);
        goto L62
    L5:
        if (r25.size() <= 0) goto L7;
        r2 = r25.get(0);
        goto L9
    }

    public void init() {
        if (com.yy.base.utils.r.j(NO()) == true) goto L7;
        CocosProxyType[] r0 = NO();
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        CocosProxyType r3 = r0[r2];
        this.f.Py(r3, this);
        r2 = r2 + 1;
    L7:
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(a0.f890J, this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        int r0 = r3.a;
        super.notify(r3);
        if (r0 != a0.f890J) goto L8;
        boolean r4 = ((Boolean) r3.b).booleanValue();
        if (r4 == false) goto L13;
        MO().a(r4);
        return;
    L13:
        return;
    L8:
        if (r0 == com.yy.framework.core.e.e) goto L10;
        return;
    L10:
        if (((Boolean) r3.b).booleanValue() == false) goto L16;
        m.l("GameCallAppController", "need relive game", new Object[0]);
        MO().a(true);
        return;
    }
}
