package com.yy.game.gamemodule.simplegame.single.list.request;

import android.os.SystemClock;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.kvomodule.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameListRsp;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.base.bean.SingleGameListItem;
import com.yy.hiyo.game.base.helper.ModifyJsGameHelper;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private com.yy.game.gamemodule.simplegame.single.list.request.a a;
    private volatile boolean b;
    private long c;
    private volatile String d;
    private boolean e;
    private boolean f;
    private List<GamePlayInfo> g;
    private String h;
    private CopyOnWriteArrayList<SingleGameListItem> i;
    private boolean j;
    private Comparator<SingleGameListItem> k;

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.game.gamemodule.simplegame.single.list.request.a b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.request.b$a$a, reason: collision with other inner class name */
        class C0922a extends com.google.gson.reflect.a<BaseResponseBean<SingleGameListRsp>> {
            final /* synthetic */ a a;

            C0922a(a r1) {
                this.a = r1;
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.request.b$a$b, reason: collision with other inner class name */
        class C0923b implements INetRespCallback<SingleGameListRsp> {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.request.b$a$b$a, reason: collision with other inner class name */
            class RunnableC0924a implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ C0923b b;

                RunnableC0924a(C0923b r1, String r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.yy.base.utils.filestorage.b.l().D(true, this.a, "singlegamelist");
                }
            }

            C0923b(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ long getCacheEffectiveTime() {
                return f.a(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ v1 getRetryStrategy() {
                return f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ boolean needToken() {
                return f.c(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(g r3, Exception r4, int r5) {
                StringBuilder r6 = new StringBuilder();
                r6.append("[requestSingleGameList] retryed:");
                if (this.a.a == false) goto L5;
                String r7 = "1";
            L6:
                r6.append(r7);
                m.c("SingleGameRequestManager", r6.toString(), r4, new Object[0]);
                if (this.a.a == false) goto L9;
            L12:
                com.yy.game.gamemodule.simplegame.single.list.request.a r8 = this.a.b;
                if (r8 == null) goto L15;
                r8.onError(r4);
            L15:
                b.d(this.a.c, false);
                return;
            L9:
                if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L12;
                b.d(this.a.c, false);
                a r9 = this.a;
                b.e(r9.c, r9.b, true);
                return;
            L5:
                r7 = "0";
                goto L6
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r5, BaseResponseBean<SingleGameListRsp> r6, int r7) {
                m.l("SingleGameRequestManager", "[requestSingleGameList] response: %s", new Object[]{r5});
                b.f(this.a.c, true);
                if (r6 != null) goto L5;
            L25:
                Object[] r8 = new Object[1];
                String r9 = "null res";
                if (r6 != null) goto L28;
                String r0 = "null res";
            L29:
                r8[0] = r0;
                m.d("SingleGameRequestManager", "[requestSingleGameList] request error, msg: %s", r8);
                com.yy.game.gamemodule.simplegame.single.list.request.a r10 = this.a.b;
                if (r10 == null) goto L36;
                StringBuilder r2 = new StringBuilder();
                r2.append("onResponse error:");
                if (r6 == null) goto L35;
                r9 = r6.message;
            L35:
                r2.append(r9);
                r10.onError(new RuntimeException(r2.toString()));
            L36:
                b.d(this.a.c, false);
                return;
            L28:
                r0 = r6.message;
                goto L29
            L5:
                if (r6.isSuccess() == false) goto L25;
                SingleGameListRsp r1 = r6.data;
                if (r1 == null) goto L25;
                if (r1.list == null) goto L25;
                b.g(this.a.c, SystemClock.uptimeMillis());
                if (this.a.b != null) goto L13;
            L17:
                a r11 = this.a;
                if (r11.b != null) goto L20;
            L22:
                com.yy.game.gamemodule.simplegame.single.list.request.a r12 = this.a.b;
                if (r12 == null) goto L36;
                r12.a();
                goto L36
            L20:
                if (b.a(r11.c) == null) goto L22;
                b.j(this.a.c);
                goto L36
            L13:
                if (r6.data.list.size() <= 0) goto L17;
                if (p1.k(b.h(this.a.c), r5) == true) goto L17;
                b.a(this.a.c).clear();
                b.a(this.a.c).addAll(r6.data.list);
                b.c(this.a.c, r6.data.version);
                b.j(this.a.c);
                b.i(this.a.c, r5);
                u.q(new RunnableC0924a(this, r5));
                goto L36
            }
        }

        a(b r1, boolean r2, com.yy.game.gamemodule.simplegame.single.list.request.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (b.a(this.c) != null) goto L5;
        L6:
            String r0 = com.yy.base.utils.filestorage.b.l().t(true, "singlegamelist");
            if (p1.G(r0) == false) goto L19;
            BaseResponseBean r1 = (BaseResponseBean) com.yy.base.utils.json.a.k(r0, new C0922a(this).getType());
            if (r1 == null) goto L19;
            if (r1.isSuccess() == false) goto L19;
            T r2 = r1.data;
            if (r2 == 0) goto L19;
            if (((SingleGameListRsp) r2).list == null) goto L19;
            b.a(this.c).clear();
            b.a(this.c).addAll(((SingleGameListRsp) r1.data).list);
            if (b.a(this.c).size() <= 0) goto L19;
            b.c(this.c, ((SingleGameListRsp) r1.data).version);
        L19:
            HashMap r3 = new HashMap(2);
            r3.put("gameMode", "3");
            r3.put("version", b.b(this.c));
            HttpUtil.httpReq(UriProvider.k("/gameMeta/go/getListByMode"), r3, 2, new C0923b(this));
            return;
        L5:
            if (b.a(this.c).size() > 0) goto L19;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.request.b$b, reason: collision with other inner class name */
    class C0925b implements Comparator<SingleGameListItem> {
        final /* synthetic */ b a;

        C0925b(b r1) {
            this.a = r1;
        }

        public int a(SingleGameListItem r6, SingleGameListItem r7) {
            if (r6 != null) goto L9;
            if (r7 == null) goto L28;
            return 1;
        L28:
            return 0;
        L9:
            if (r7 != null) goto L11;
            return -1;
        L11:
            GamePlayInfo r8 = r6.playInfo;
            GamePlayInfo r9 = r7.playInfo;
            if (r8 != null) goto L17;
            if (r9 == null) goto L29;
            return 1;
        L29:
            return 0;
        L17:
            if (r9 != null) goto L19;
            return -1;
        L19:
            int r0 = r8.getPlayCount();
            int r3 = r9.getPlayCount();
            if (r0 <= r3) goto L22;
            return -1;
        L22:
            if (r0 >= r3) goto L25;
            return 1;
        L25:
            if ((r8.getLatestPlayTs() - r9.getLatestPlayTs()) <= 0) goto L30;
            return -1;
        L30:
            return 1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(SingleGameListItem r1, SingleGameListItem r2) {
            return a(r1, r2);
        }
    }

    class c implements GameInfoModuleData.a {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.a
        public void a(List<GamePlayInfo> r6) {
            m.l("SingleGameRequestManager", "getLocalGamePlayInfo onGetResult game play info:%s", new Object[]{r6});
            b.k(this.a, true);
            if (r.f(r6) == true) goto L13;
            Iterator<GamePlayInfo> r7 = r6.iterator();
        L6:
            if (r7.hasNext() == false) goto L12;
            GamePlayInfo r0 = r7.next();
            if (r0 == null) goto L6;
            if (r0.getGameModel() != 3) goto L6;
            b.l(this.a).add(r0);
            goto L6
        L12:
            m.l("SingleGameRequestManager", "cache game play info list: " + b.l(this.a), new Object[0]);
        L13:
            b.j(this.a);
        }
    }

    public b(com.yy.game.gamemodule.simplegame.single.list.request.a r3) {
        this.c = -1;
        this.g = new ArrayList();
        this.h = "";
        this.i = new CopyOnWriteArrayList();
        this.j = false;
        this.k = new C0925b(this);
        this.a = r3;
    }

    static /* synthetic */ CopyOnWriteArrayList a(b r0) {
        return r0.i;
    }

    static /* synthetic */ String b(b r0) {
        return r0.h;
    }

    static /* synthetic */ String c(b r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ boolean d(b r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void e(b r0, com.yy.game.gamemodule.simplegame.single.list.request.a r1, boolean r2) {
        r0.r(r1, r2);
    }

    static /* synthetic */ boolean f(b r0, boolean r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ long g(b r0, long r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String h(b r0) {
        return r0.d;
    }

    static /* synthetic */ String i(b r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void j(b r0) {
        r0.p();
    }

    static /* synthetic */ boolean k(b r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ List l(b r0) {
        return r0.g;
    }

    private List<SingleGameListItem> n(List<SingleGameListItem> r4) {
        ArrayList r0 = new ArrayList(r4);
        CopyOnWriteArrayList r5 = new CopyOnWriteArrayList();
        Iterator r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        r5.add(((SingleGameListItem) r1.next()).dataItem);
        goto L4
    L14:
        ModifyJsGameHelper.Companion.modifyJsGame(r5, r0);     // Catch: Exception -> L8
    L11:
        return r0;
    L8:
        e = move-exception;
        if (com.yy.base.g.f == false) goto L11;
        throw new RuntimeException(e);
    }

    private void o() {
        m.l("SingleGameRequestManager", "notifyDataSortCompleted single game list: %s", new Object[]{this.i});
        List<SingleGameListItem> r0 = n(this.i);
        this.i.clear();
        this.i.addAll(r0);
        com.yy.game.gamemodule.simplegame.single.list.request.a r1 = this.a;
        if (r1 == null) goto L6;
        r1.onSuccess(this.i);
        return;
    }

    private void p() {
        if (this.f == true) goto L5;
        return;
    L5:
        if (this.e == true) goto L7;
        return;
    L7:
        if (r.f(this.g) == false) goto L10;
        m.l("SingleGameRequestManager", "notifyDataSortStart no record", new Object[0]);
    L9:
        o();
        return;
    L10:
        Iterator<GamePlayInfo> r0 = this.g.iterator();
    L12:
        if (r0.hasNext() == false) goto L9;
        GamePlayInfo r1 = r0.next();
        if (r1 == null) goto L12;
        Iterator<SingleGameListItem> r2 = this.i.iterator();
    L18:
        if (r2.hasNext() == false) goto L12;
        SingleGameListItem r3 = r2.next();
        if (r3 == null) goto L18;
        if (p1.G(r1.getGameId()) == false) goto L18;
        if (p1.G(r3.getGameId()) == false) goto L18;
        if (r1.getGameId().equals(r3.getGameId()) == false) goto L18;
        r3.playInfo = r1;
        goto L18
    }

    private void r(com.yy.game.gamemodule.simplegame.single.list.request.a r9, boolean r10) {
        if (this.b == false) goto L5;
        return;
    L5:
        long r0 = SystemClock.uptimeMillis();
        if (r0 <= 0) goto L14;
        long r4 = this.c;
        if (r4 <= 0) goto L14;
        if ((r0 - r4) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L14;
        if (r9 == null) goto L21;
        r9.a();
        return;
    L21:
        return;
    L14:
        m.l("SingleGameRequestManager", "[requestSingleGameList]", new Object[0]);
        this.b = true;
        if (com.yy.appbase.account.b.n() <= 0) goto L17;
        u.q(new a(this, r10, r9));
        return;
    L17:
        this.b = false;
        m.d("SingleGameRequestManager", "[requestSingleGameList] wrong uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        if (r9 == null) goto L23;
        r9.onError(new RuntimeException("not logined!"));
        return;
    }

    public void m() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        m.l("SingleGameRequestManager", "getLocalGamePlayInfo", new Object[0]);
        com.yy.hiyo.game.kvomodule.b r2 = (com.yy.hiyo.game.kvomodule.b) e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r2 == null) goto L8;
        r2.h0(3, new c(this));
        return;
    L8:
        if (com.yy.base.g.f == true) goto L11;
        m.l("SingleGameRequestManager", "getLocalGamePlayInfo GameInfoModule == null", new Object[0]);
        this.f = true;
        p();
        return;
    L11:
        throw new IllegalStateException("getLocalGamePlayInfo GameInfoModule == null");
    }

    public void q() {
        r(this.a, false);
    }
}
