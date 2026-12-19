package com.yy.game.gamemodule.simplegame.samescreen.list;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.ui.toast.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.e;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.MsgGameDefProvider;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.SameScreenDataItem;
import com.yy.hiyo.game.base.bean.SameScreenGameBean;
import com.yy.hiyo.game.base.bean.SameScreenGameListRsp;
import com.yy.hiyo.game.base.helper.ModifyJsGameHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.j;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a extends l {
    public static List<GameInfo> k;
    private List<SameScreenGameBean> a;
    private List<GameInfo> b;
    private SelectSameScreenWindow c;
    private String d;
    String f;
    private String g;
    private String h;
    private String i;
    private boolean j;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.samescreen.list.a$a, reason: collision with other inner class name */
    class RunnableC0915a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0915a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024421").p("function_id", "start_game").p("gid", this.a));
        }
    }

    class b implements INetRespCallback<SameScreenGameListRsp> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.samescreen.list.a$b$a, reason: collision with other inner class name */
        class RunnableC0916a implements Runnable {
            final /* synthetic */ b a;

            RunnableC0916a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20027427").p("function_id", "2").p("event_time", String.valueOf(System.currentTimeMillis())).p("error_code", "0").p("game_type", "2");
                m.l("SelectSameScreenController", com.yy.base.utils.json.a.o(r0), new Object[0]);
                i.O(r0);
            }
        }

        b(a r1) {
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
        public void onError(g r2, Exception r3, int r4) {
            m.c("SelectSameScreenController", "querySameScreenGames onError ", r3, new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<SameScreenGameListRsp> r2, int r3) {
            if (m.o() == true) goto L6;
            m.o();
        L6:
            if (p1.k(a.tO(this.a), r1) == false) goto L9;
            m.l("SelectSameScreenController", "is the same response", new Object[0]);
            return;
        L9:
            a.uO(this.a, r1);
            if (r2 != null) goto L12;
            return;
        L12:
            if (r2.isSuccess() == false) goto L30;
            SameScreenGameListRsp r4 = r2.data;
            if (r4 == null) goto L31;
            List r5 = a.vO(this.a, r4.list);
            if (r5 != null) goto L18;
            return;
        L18:
            if (r5.size() <= 0) goto L33;
            a.wO(this.a).clear();
            Iterator r6 = r5.iterator();
        L21:
            if (r6.hasNext() == false) goto L23;
            SameScreenDataItem r7 = (SameScreenDataItem) r6.next();
            a.wO(this.a).add(r7.gameBean);
            goto L21
        L23:
            a r8 = this.a;
            a.xO(r8, a.wO(r8));
            if (a.yO(this.a) == null) goto L26;
            a.yO(this.a).bd(a.wO(this.a));
        L26:
            a r9 = this.a;
            a.zO(r9, a.wO(r9));
            a.AO(this.a);
            u.q(new RunnableC0916a(this));
            return;
        L33:
            return;
        L31:
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(a.BO(this.a)) == true) goto L17;
            int r0 = 0;
            Iterator r1 = a.wO(this.a).iterator();
        L6:
            if (r1.hasNext() == false) goto L11;
            SameScreenGameBean r2 = (SameScreenGameBean) r1.next();
            if (r2.id.equals(a.BO(this.a)) == false) goto L6;
            r0 = a.wO(this.a).indexOf(r2);
        L11:
            if (a.yO(this.a) == null) goto L18;
            a.yO(this.a).setCurrentPosition(r0);
            return;
        L18:
            return;
        }
    }

    static {
    }

    public a(com.yy.framework.core.m r2) {
        super(r2);
        z.i().p(com.yy.appbase.notify.a.j, this);
        z.i().p(com.yy.appbase.notify.a.k, this);
        z.i().p(e.i, this);
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    static /* synthetic */ void AO(a r0) {
        r0.KO();
    }

    static /* synthetic */ String BO(a r0) {
        return r0.g;
    }

    private void CO(List<SameScreenGameBean> r6) {
        HashMap r1 = new HashMap();
        if (r.f(r6) == true) goto L14;
        int r2 = 0;
    L6:
        if (r2 >= r6.size()) goto L14;
        SameScreenGameBean r3 = r6.get(r2);
        if (r3 == null) goto L12;
        if (r3.isWaitingOffline == false) goto L12;
        r1.put(r3.id, Integer.valueOf(r2));
    L12:
        r2 = r2 + 1;
    L14:
        if (r.g(r1) == true) goto L28;
        Iterator r4 = r1.entrySet().iterator();
    L17:
        if (r4.hasNext() == false) goto L45;
        Map.Entry r5 = (Map.Entry) r4.next();
        if (r5 == null) goto L17;
        int r7 = ((Integer) r5.getValue()).intValue();
        if (getServiceManager() == null) goto L17;
        if (getServiceManager().U(com.yy.hiyo.game.service.i.class) == null) goto L17;
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).isOftenPlayUser((String) r5.getKey()) == true) goto L26;
        r6.remove(r7);
        goto L17
    L26:
        r6.add(r6.remove(r7));
        goto L17
    L45:
        return;
    }

    public static GameInfo DO(@NonNull SameScreenGameBean r2) {
        return GameInfo.newBuilder(GameInfoSource.SAMESCEEN).gid(r2.id).gname(r2.name).desc(r2.desc).iconUrl(r2.iconUrl).modulerUrl(r2.modulerUrl).modulerMd5(r2.modulerMd5).modulerVer(r2.modulerVer).modulerVerName(r2.modulerVerName).fixing(r2.fixing).defLang(r2.defLang).langList(r2.langList).screenDire(r2.screenDire).gameMode(r2.gameMode).gameType(r2.gameType).isFull(r2.isFull).minSupportAppVersion(r2.minSupportApp).isBetaTest(r2.isBetaTest).isWaitingOffline(r2.isWaitingOffline).socketType(r2.socketType).moduleGray(r2.moduleGray).build();
    }

    private int GO(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L9;
        if (r3.equals(this.b.get(r0).getGid()) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private GameInfo IO(String r2) {
        int r3 = GO(r2);
        if (r3 != (-1)) goto L5;
        return null;
    L5:
        return this.b.get(r3);
    }

    private boolean JO(GameDownloadInfo r2) {
        if (r2.downloadType != GameDownloadInfo.DownloadType.silent) goto L5;
        return true;
    L5:
        return false;
    }

    private void KO() {
        u.X(new c(this), 400);
    }

    private List<SameScreenDataItem> LO(List<SameScreenDataItem> r4) {
        ArrayList r0 = new ArrayList(r4);
        CopyOnWriteArrayList r5 = new CopyOnWriteArrayList();
        Iterator r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r5.add(((SameScreenDataItem) r1.next()).gameBean);
        goto L4
    L6:
        ModifyJsGameHelper.Companion.modifyJsSameScreenGame(r5, r0);
        return r0;
    }

    private void MO() {
        if (r.f(this.b) == false) goto L5;
    L9:
        this.j = true;
        return;
    L5:
        if (getServiceManager() == null) goto L9;
        if (getServiceManager().U(com.yy.hiyo.game.service.i.class) == null) goto L9;
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).updateSameScreenGameInfo(this.b);
    }

    private void OO(List<SameScreenGameBean> r3) {
        this.b.clear();
        k = new ArrayList();
        Iterator<SameScreenGameBean> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        GameInfo r0 = DO(r4.next());
        this.b.add(r0);
        k.add(r0);
        goto L4
    L7:
        if (r.e(this.h) == true) goto L9;
        EO(this.h, false, null);
    L9:
        MO();
    }

    private void QO(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025783").p("gid", r3).p("game_type", "3"));
    }

    private void TO(GameInfo r4) {
        if (getServiceManager() != null) goto L5;
        return;
    L5:
        if (getServiceManager().U(com.yy.hiyo.game.service.f.class) == null) goto L9;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r4, new j(GameContextDef$JoinFrom.FROM_DEFAULT));
        this.h = null;
        return;
    }

    private void UO(GameInfo r1) {
        if (r1 == null) goto L5;
        com.yy.base.event.kvo.a.e(r1.downloadInfo, this);
        return;
    }

    private void VO(String r2, long r3, long r5) {
        SelectSameScreenWindow r0 = this.c;
        if (r0 == null) goto L6;
        r0.cd(GO(r2), (r5 * 1.0f) / r3);
        return;
    }

    private void WO(GameDownloadInfo r7) {
        if (r7 == null) goto L5;
        VO(r7.gameId, r7.getTotalBytes(), r7.getProgress());
        return;
    }

    static /* synthetic */ String tO(a r0) {
        return r0.i;
    }

    static /* synthetic */ String uO(a r0, String r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ List vO(a r0, List r1) {
        return r0.LO(r1);
    }

    static /* synthetic */ List wO(a r0) {
        return r0.a;
    }

    static /* synthetic */ void xO(a r0, List r1) {
        r0.CO(r1);
    }

    static /* synthetic */ SelectSameScreenWindow yO(a r0) {
        return r0.c;
    }

    static /* synthetic */ void zO(a r0, List r1) {
        r0.OO(r1);
    }

    public void EO(String r7, boolean r8, Runnable r9) {
        GameInfo r3 = IO(r7);     // Catch: Exception -> L40
        if (r3 != null) goto L7;
        return;
    L7:
        if (getServiceManager() != null) goto L9;
        return;
    L9:
        if (getServiceManager().U(IGameService.class) != null) goto L12;
        return;
    L12:
        if (((IGameService) getServiceManager().U(IGameService.class)).ax(r7) == true) goto L14;
        return;
    L14:
        boolean r4 = RemoteGameDebugService.k.f(r7);     // Catch: Exception -> L40
        if (r4 == false) goto L18;
        com.yy.hiyo.game.framework.download.j.c();     // Catch: Exception -> L40
    L18:
        if (r4 == false) goto L20;
    L22:
        boolean r5 = false;
    L23:
        RO(GO(r7));     // Catch: Exception -> L40
        if (r5 == false) goto L30;
        if (r8 == false) goto L37;
        TO(r3);     // Catch: Exception -> L40
        if (r9 == null) goto L37;
        r9.run();     // Catch: Exception -> L40
    L37:
        m.l("SelectSameScreenController", "onSameScreenGameItemClick isValid %s", new Object[]{Boolean.valueOf(r5)});     // Catch: Exception -> L40
        return;
    L30:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L33;
        h.c(x0.k(R.string.str_network_not_capable), 0);     // Catch: Exception -> L40
        return;
    L33:
        String r10 = r3.getGid();     // Catch: Exception -> L40
        this.d = r10;     // Catch: Exception -> L40
        SelectSameScreenWindow r11 = this.c;     // Catch: Exception -> L40
        if (r11 == null) goto L36;
        r11.cd(GO(r10), 0.0f);     // Catch: Exception -> L40
    L36:
        com.yy.base.event.kvo.a.c(r3.downloadInfo, this);     // Catch: Exception -> L40
        r3.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.sameScreen);     // Catch: Exception -> L40
        ((IGameService) getServiceManager().U(IGameService.class)).Jk(r3);     // Catch: Exception -> L40
        com.yy.hiyo.game.framework.module.common.f.e().i(this.d);     // Catch: Exception -> L40
        goto L37
    L20:
        if (((IGameService) getServiceManager().U(IGameService.class)).ry(r3) == false) goto L22;
        r5 = true;
    L40:
        m.l("SelectSameScreenController", "onSameScreenGameItemClick error %s", new Object[0]);
    }

    public void FO() {
        this.mWindowMgr.p(true, this.c);
        this.c = null;
    }

    public List<SameScreenGameBean> HO() {
        return this.a;
    }

    public void NO(String r3) {
        this.h = null;
        EO(r3, true, new RunnableC0915a(this, r3));
    }

    public void PO() {
        HashMap r0 = new HashMap(2);
        r0.put("gameMode", "2");
        HttpUtil.httpReq(UriProvider.k("/gameMeta/go/getListByMode"), r0, 2, new b(this));
    }

    void RO(int r2) {
        if (this.b.size() <= r2) goto L6;
        String r3 = this.b.get(r2).getGid();
        this.f = r3;
        QO(r3);
        return;
    }

    public void SO() {
        if (this.c != null) goto L5;
        this.c = new SelectSameScreenWindow(this.mContext, this);
    L5:
        this.mWindowMgr.r(this.c, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != MsgGameDefProvider.SELECT_SAMESCREEN) goto L17;
        this.g = (String) r5.obj;
        SO();
        m.l("SelectSameScreenController", "samescreen data is empty ,try query ", new Object[0]);
        PO();
        if (r.f(this.a) == true) goto L7;
        KO();
    L7:
        Bundle r6 = r5.getData();
        if (r6 == null) goto L20;
        boolean r1 = r6.getBoolean("KEY_AUTO_DOWNLOAD", false);
        boolean r7 = r6.getBoolean("KEY_AUTO_START", false);
        if (r1 == true) goto L12;
        return;
    L12:
        if (r.e(this.g) == true) goto L22;
        String r2 = this.g;
        this.h = r2;
        if (IO(r2) == null) goto L23;
        EO(this.h, r7, null);
        return;
    L23:
        return;
    L22:
        return;
    L20:
        return;
    L17:
        if (r0 != MsgGameDefProvider.QUERY_SAMESCREEN_GAMES) goto L25;
        PO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        int r0 = r5.a;
        if (r0 != com.yy.appbase.notify.a.j) goto L17;
        Object r1 = r5.b;
        if ((r1 instanceof GameInfo) == false) goto L27;
        GameInfo r2 = (GameInfo) r1;
        String r3 = r2.getGid();
        if (r3.equals(this.f) == true) goto L9;
    L21:
        UO(r2);
        goto L27
    L9:
        if (r3.equals(this.d) == false) goto L21;
        if (this.c == null) goto L21;
        if (this.f.equals(this.h) == true) goto L15;
        TO((GameInfo) r5.b);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024421").p("function_id", "start_game").p("gid", this.f));
    L15:
        this.h = null;
    L27:
        super.notify(r5);
        return;
    L17:
        if (r0 != com.yy.appbase.notify.a.k) goto L23;
        Object r4 = r5.b;
        if ((r4 instanceof GameInfo) == false) goto L27;
        r2 = (GameInfo) r4;
        goto L21
    L23:
        if (r0 != e.i) goto L27;
        if (this.j == false) goto L27;
        MO();
        goto L27
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onUpdateProgress(com.yy.base.event.kvo.b r3) {
        GameDownloadInfo r4 = (GameDownloadInfo) r3.t();
        m.o();
        if (r4.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        if (JO(r4) == true) goto L10;
        WO(r4);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.c != r2) goto L6;
        this.c = null;
        return;
    }
}
