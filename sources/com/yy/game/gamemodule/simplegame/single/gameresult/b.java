package com.yy.game.gamemodule.simplegame.single.gameresult;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamemodule.simplegame.single.gameresult.ui.SingleGameResultWindow;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultData;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultRankItem;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.r;
import com.yy.hiyo.share.base.p;
import com.yy.socialplatformbase.data.ShareData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k implements com.yy.game.gamemodule.simplegame.single.gameresult.a, com.yy.hiyo.share.base.f {
    private SingleGameResultWindow a;
    private String b;
    private SingleGameResultData c;
    private GameInfo d;
    private GameModel f;
    private String g;
    private com.yy.hiyo.game.service.bean.singlegame.a h;
    private boolean i;
    private boolean j;
    private com.yy.hiyo.game.service.protocol.c k;
    private Runnable l;
    private Runnable m;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r2, int r3) {
            m.l("SingleGameResultWindowController", "onGameExited", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(j r1, int r2, DefaultWindow r3) {
            m.l("SingleGameResultWindowController", "onLoadGameFinish finishType = " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(j r3, int r4) {
            m.l("SingleGameResultWindowController", "onPlayGameFinish finishType = " + r4, new Object[0]);
            if ((r3 instanceof com.yy.hiyo.game.service.bean.singlegame.a) == false) goto L6;
            b.vO(this.a, (com.yy.hiyo.game.service.bean.singlegame.a) r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(j r3) {
            m.l("SingleGameResultWindowController", "onPlayGameStart", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreGameExit(j r3) {
            m.l("SingleGameResultWindowController", "onPreGameExit", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(j r3) {
            m.l("SingleGameResultWindowController", "onPreloadGame", new Object[0]);
            b.tO(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.gameresult.b$b, reason: collision with other inner class name */
    class C0919b implements com.yy.socialplatformbase.callback.k {
        final /* synthetic */ b a;

        C0919b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void a(ShareData r3) {
            m.l("SingleGameResultWindowController", "onShareSuccess", new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void b(ShareData r2, Exception r3) {
            m.d("SingleGameResultWindowController", "onShareError e = " + r3.getMessage(), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void c(ShareData r3) {
            m.l("SingleGameResultWindowController", "onShareCanceled", new Object[0]);
        }
    }

    class c implements p {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.p
        public void a(int r2) {
            this.a.TO(r2);
        }
    }

    class d implements DialogInterface.OnDismissListener {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            this.a.PO();
        }
    }

    class e implements INetRespCallback<SingleGameResultData> {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ b d;

        e(b r1, String r2, boolean r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r3, Exception r4, int r5) {
            m.d("SingleGameResultWindowController", "uploadGameRecordToServer onError exception: %s", new Object[]{r4.getMessage()});
            if (com.yy.base.g.f == false) goto L5;
            ToastUtils.q(b.BO(this.d), r4.getMessage(), 0);
        L5:
            this.d.OO();
            u.Z(b.CO(this.d));
            if (b.DO(this.d) == true) goto L9;
            b.EO(this.d, this.a, this.b);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r5, BaseResponseBean<SingleGameResultData> r6, int r7) {
            m.l("SingleGameResultWindowController", "[uploadGameRecordToServer] response: %s", new Object[]{r5});
            this.d.OO();
            u.Z(b.CO(this.d));
            if (r6 == null) goto L21;
            if (r6.isSuccess() == false) goto L21;
            SingleGameResultData r0 = r6.data;
            if (r0 == null) goto L21;
            r0.gameId = this.c;
            if (m.o() == true) goto L11;
            m.o();
        L11:
            b.GO(this.d, r6.data);
            if (this.b == false) goto L15;
            b.HO(this.d);
        L15:
            if (b.IO(this.d) != null) goto L17;
        L19:
            z.i().l(new y(com.yy.appbase.notify.a.t, r6.data));
            return;
        L17:
            if (this.b == false) goto L19;
            b.IO(this.d).gd(b.FO(this.d));
        L21:
            if (com.yy.base.g.f == false) goto L24;
            ToastUtils.q(b.JO(this.d), p1.p("something error,please contact developer, error message: %s", new Object[]{r5}), 0);
        L24:
            if (b.DO(this.d) == true) goto L28;
            b.EO(this.d, this.a, this.b);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.uO(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.wO(this.a) == null) goto L6;
            b.xO(this.a).x(new m0());
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = this.a;
            b.EO(r0, b.yO(r0), b.zO(this.a));
        }
    }

    class i implements t {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            m.l("SingleGameResultWindowController", "[getUserInfo] onError: reason %s, code %d", new Object[]{r3, Long.valueOf(r4)});
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r4) {
            if (b.FO(this.a) != null) goto L5;
            return;
        L5:
            m.l("SingleGameResultWindowController", "[getUserInfo] onUISuccess: %s", new Object[]{r4});
            if (r4 == null) goto L12;
            Iterator<UserInfoKS> r5 = r4.iterator();
        L9:
            if (r5.hasNext() == false) goto L12;
            UserInfoKS r0 = r5.next();
            b r1 = this.a;
            b.AO(r1, b.FO(r1).ranks, r0);
        L12:
            if (b.IO(this.a) == null) goto L16;
            b.IO(this.a).od(b.FO(this.a));
            return;
        }
    }

    public b(com.yy.framework.core.m r1) {
        super(r1);
        this.g = "";
        this.k = new a(this);
        this.l = new g(this);
        this.m = new h(this);
    }

    static /* synthetic */ void AO(b r0, List r1, UserInfoKS r2) {
        r0.LO(r1, r2);
    }

    static /* synthetic */ Context BO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Runnable CO(b r0) {
        return r0.m;
    }

    static /* synthetic */ boolean DO(b r0) {
        return r0.j;
    }

    static /* synthetic */ void EO(b r0, String r1, boolean r2) {
        r0.QO(r1, r2);
    }

    static /* synthetic */ SingleGameResultData FO(b r0) {
        return r0.c;
    }

    static /* synthetic */ SingleGameResultData GO(b r0, SingleGameResultData r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void HO(b r0) {
        r0.NO();
    }

    static /* synthetic */ SingleGameResultWindow IO(b r0) {
        return r0.a;
    }

    static /* synthetic */ Context JO(b r0) {
        return r0.mContext;
    }

    private void KO() {
        this.j = false;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(null);
        sendMessage(com.yy.hiyo.game.framework.msg.a.m);
        SingleGameResultWindow r1 = this.a;
        if (r1 == null) goto L6;
        this.mWindowMgr.p(false, r1);
        return;
    }

    private void LO(List<SingleGameResultRankItem> r7, UserInfoKS r8) {
        if (r7 == null) goto L13;
        if (r8 == null) goto L21;
        Iterator<SingleGameResultRankItem> r9 = r7.iterator();
    L7:
        if (r9.hasNext() == false) goto L22;
        SingleGameResultRankItem r0 = r9.next();
        if (r0 == null) goto L7;
        if (r0.uid != r8.uid) goto L7;
        r0.avatar = r8.avatar;
        r0.name = r8.nick;
        goto L7
    L22:
        return;
    L21:
        return;
    }

    private String MO(int r2) {
        if (r2 != 2) goto L7;
        return "3";
    L7:
        if (r2 != 3) goto L11;
        return "4";
    L11:
        if (r2 != 1) goto L15;
        return "2";
    L15:
        if (r2 != 5) goto L19;
        return "1";
    L19:
        if (r2 != 9) goto L22;
        return "6";
    L22:
        return "5";
    }

    private void NO() {
        SingleGameResultData r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        List<SingleGameResultRankItem> r1 = r0.ranks;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.size() == 0) goto L30;
        ArrayList r2 = new ArrayList();
        Iterator<SingleGameResultRankItem> r3 = this.c.ranks.iterator();
    L12:
        if (r3.hasNext() == false) goto L17;
        SingleGameResultRankItem r4 = r3.next();
        if (r4 == null) goto L12;
        r2.add(Long.valueOf(r4.uid));
        goto L12
    L17:
        if (r2.isEmpty() == false) goto L19;
        return;
    L19:
        g0 r5 = (g0) getServiceManager().U(g0.class);
        if (r5 != null) goto L22;
        return;
    L22:
        r5.O6(r2, new i(this));
        return;
    }

    private void QO(String r6, boolean r7) {
        OO();
        if (p1.E(r6) == false) goto L25;
        if (r7 == false) goto L27;
        KO();
        return;
    L27:
        return;
    L25:
        JSONObject r8 = com.yy.base.utils.json.a.f(r6).getJSONObject("result");     // Catch: Exception -> L20
        if (r8 != null) goto L11;
        return;
    L11:
        JSONArray r9 = r8.getJSONArray("jifen");     // Catch: Exception -> L20
        if (r9 != null) goto L14;
        return;
    L14:
        String r10 = r9.getString(0);     // Catch: Exception -> L20
        SingleGameResultData r2 = new SingleGameResultData();     // Catch: Exception -> L20
        this.c = r2;     // Catch: Exception -> L20
        r2.score = p1.O(r10, 0);     // Catch: Exception -> L20
        SingleGameResultWindow r11 = this.a;     // Catch: Exception -> L20
        if (r11 == null) goto L18;
        if (r7 == false) goto L18;
        r11.gd(this.c);     // Catch: Exception -> L20
        this.j = true;     // Catch: Exception -> L20
    L18:
        z.i().l(new y(com.yy.appbase.notify.a.t, this.c));     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        e.printStackTrace();
        m.d("SingleGameResultWindowController", "parse json error: %s", new Object[]{e.getMessage()});
        if (r7 == false) goto L28;
        u.W(new f(this));
        return;
    }

    private void RO() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("room_id", this.g).p("gid", g5()).p("function_id", "show").p("page_id", "2").p("token", ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
    }

    private void SO() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.a = null;
    }

    private void UO() {
        u.X(this.l, 500);
    }

    private void VO(String r5, String r6, String r7, boolean r8) {
        if (m.o() == true) goto L6;
        m.o();
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L8;
    L23:
        if (r8 == false) goto L26;
        KO();
        return;
    L26:
        return;
    L8:
        if (TextUtils.isEmpty(r6) == true) goto L23;
        if (TextUtils.isEmpty(r7) == false) goto L13;
        r7 = "";
    L13:
        this.i = r8;
        if (r8 == false) goto L16;
        UO();
        u.X(this.m, 1500);
    L16:
        HashMap r0 = new HashMap(6);
        r0.put("result", r6);
        r0.put("gameId", r5);
        r0.put("isDay", "true");
        r0.put("roomId", r7);
        Object r9 = v.r().m(com.yy.hiyo.game.a.C1819a.a, this.f);
        if ((r9 instanceof Boolean) == true) goto L19;
    L21:
        HttpUtil.httpReq(UriProvider.d1(), r0, 2, new e(this, r6, r8, r5));
        return;
    L19:
        if (((Boolean) r9).booleanValue() == false) goto L21;
        r0.put("isActivity", "true");
        r0.put("activityMethodUri", (String) v.r().m(com.yy.hiyo.game.a.C1819a.b, this.f));
        goto L21
    }

    private String g5() {
        GameInfo r0 = this.d;
        if (r0 != null) goto L5;
    L8:
        return "";
    L5:
        if (r0.getGid() == null) goto L8;
        return this.d.getGid();
    }

    static /* synthetic */ void tO(b r0) {
        r0.SO();
    }

    static /* synthetic */ void uO(b r0) {
        r0.KO();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.singlegame.a vO(b r0, com.yy.hiyo.game.service.bean.singlegame.a r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h wO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h xO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ String yO(b r0) {
        return r0.b;
    }

    static /* synthetic */ boolean zO(b r0) {
        return r0.i;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.gameresult.a
    public void D3() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("room_id", this.g).p("function_id", "sharerecord_click").p("gid", g5()).p("page_id", "2").p("token", ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class);
        if (r0 == null) goto L6;
        r0.ib(this, new c(this), new d(this));
        return;
    }

    public void OO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        u.Z(this.l);
    }

    public void PO() {
        m.l("SingleGameResultWindowController", "onShareDialogDismiss", new Object[0]);
    }

    public void TO(int r12) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (this.c == null) goto L17;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "5").p("gid", g5()).p("share_channel", MO(r12)));
        if (this.d.getSingleGameShareBgUrl() == null) goto L11;
        String r0 = this.d.getSingleGameShareBgUrl();
    L9:
        String r5 = r0;
        r r1 = (r) getServiceManager().U(r.class);
        String r3 = this.d.getGid();
        String r4 = this.d.getGname();
        SingleGameResultData r2 = this.c;
        r1.Cf(r12, r3, r4, r5, r2.score, r2.bestHistoryScore, r2.bestDayScore, new C0919b(this), false);
        return;
    L11:
        if (this.d.getIconUrl() == null) goto L13;
        r0 = this.d.getIconUrl();
        goto L9
    L13:
        r0 = "";
        goto L9
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "single_game_result_page";
    }

    @Override // com.yy.game.gamemodule.simplegame.single.gameresult.a
    public void d() {
        KO();
    }

    @Override // com.yy.game.gamemodule.simplegame.single.gameresult.a
    public void gG() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.game.framework.msg.a.l;
        r0.obj = Boolean.TRUE;
        sendMessage(r0);
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20025737");
        GameInfo r2 = this.d;
        if (r2 == null) goto L5;
        String r3 = r2.getGid();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("gid", r3).p("function_id", "rank_click").p("page_id", "result_page"));
        return;
    L5:
        r3 = "";
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        if (r4.what != com.yy.hiyo.game.framework.msg.a.o) goto L8;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L9;
        String r0 = r5.getString("gameId");
        String r6 = r5.getString("record");
        this.b = r6;
        VO(r0, r6, this.g, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r9) {
        if (r9.what != com.yy.hiyo.game.framework.msg.a.j) goto L24;
        Object r0 = r9.obj;
        if ((r0 instanceof GameModel) == false) goto L7;
        this.f = (GameModel) r0;
    L7:
        Bundle r1 = r9.getData();
        this.b = r1.getString("single_game_result");
        this.g = r1.getString("single_game_room_id");
        String r2 = r1.getString("single_game_id");
        this.d = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2);
        if (r1.getInt("single_game_result_window_visibility") != 1) goto L10;
        VO(g5(), this.b, this.g, false);
    L15:
        if (com.yy.appbase.account.b.r() == false) goto L24;
        long r3 = d1.m("play_game_time");
        if (r3 > 0) goto L21;
        m.l("SingleGameResultWindowController", "KEY_PLAY_GAME lastTime <= 0", new Object[0]);
    L19:
        d1.r("play_game_count");
        goto L24
    L21:
        if ((System.currentTimeMillis() - r3) <= 86400000) goto L24;
        m.l("SingleGameResultWindowController", "KEY_PLAY_GAME >", new Object[0]);
        goto L19
    L10:
        if (this.a != null) goto L12;
        SingleGameResultWindow r4 = new SingleGameResultWindow(this.mContext, this);
        this.a = r4;
        r4.setSingleTop(false);
        this.a.setTransparent(true);
    L12:
        this.mWindowMgr.r(this.a, false);
        VO(g5(), this.b, this.g, true);
    L24:
        return super.handleMessageSync(r9);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.k);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        SO();
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).unRegisterGameLifecycle(this.k);
        u.Z(this.l);
        u.Z(this.m);
        this.j = false;
        super.onWindowDetach(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L7:
        return true;
    L5:
        if (r4.getAction() != 1) goto L7;
        KO();
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        this.mDeviceMgr.q();
        super.onWindowShown(r2);
        RO();
    }

    @Override // com.yy.game.gamemodule.simplegame.single.gameresult.a
    public void y() {
        if (this.d == null) goto L11;
        com.yy.hiyo.game.service.bean.singlegame.a r0 = this.h;
        if (r0 == null) goto L12;
        r0.setGameResult("");
        this.h.addExtendValue("first_ent_type", 17);
        this.h.addExtendValue("second_ent_type", 1);
        this.h.addExtendValue("third_ent_type", 1);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).kL(this.d, this.h);
        SingleGameResultWindow r1 = this.a;
        if (r1 == null) goto L9;
        this.mWindowMgr.p(false, r1);
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "play_again").p("gid", g5()).p("page_id", "2").p("token", ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
        return;
    L12:
        return;
    }
}
