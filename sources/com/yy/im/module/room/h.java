package com.yy.im.module.room;

import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.a6;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    private a a;
    private String b;
    private ConcurrentHashMap<String, Integer> c;
    private ConcurrentHashMap<String, Integer> d;
    private List<String> e;
    private HashMap<String, b> f;
    private final com.yy.base.event.kvo.helper.a g;

    public interface a {
        void a(GameInfo r1);
    }

    public class b implements Runnable {
        private String a;
        final /* synthetic */ h b;

        public b(h r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(long r3) {
            h.a(this.b).put(this.a, this);
            com.yy.base.taskexecutor.u.X(this, r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            h.a(this.b).remove(this.a);
        }
    }

    public h(a r2) {
        this.f = new HashMap();
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.a = r2;
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
    }

    static /* synthetic */ HashMap a(h r0) {
        return r0.f;
    }

    private boolean d(com.yy.im.model.a r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        ImMessageDBBean r5 = r4.a;
        if (this.f.get(r5.getGameId()) != null) goto L9;
        new b(this, r5.getGameId()).a(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return true;
    L9:
        return false;
    }

    private com.yy.im.model.a e(String r4, long r5, String r7, String r8, long r9, int r11) {
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return null;
    L5:
        if (r5 > 0) goto L7;
        return null;
    L7:
        if (com.yy.base.utils.r.e(r8) == false) goto L9;
        return null;
    L9:
        if (com.yy.base.utils.r.e(r7) == false) goto L12;
        return null;
    L12:
        return com.yy.im.module.room.utils.b.i(r4, r5, r7, r8, r9, r11);
    }

    private com.yy.im.model.a f(String r4, long r5) {
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return null;
    L5:
        if (r5 > 0) goto L8;
        return null;
    L8:
        return com.yy.im.module.room.utils.b.k(r4, r5);
    }

    private List<String> h() {
        List<String> r0 = this.e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_INVITE_CONFIG);
        if ((r1 instanceof a6) == false) goto L24;
        a6 r2 = (a6) r1;
        if (r2.a() == null) goto L24;
        List<a6.a> r3 = r2.a().a();
        if (r3 != null) goto L13;
        return null;
    L13:
        Iterator<a6.a> r4 = r3.iterator();
    L15:
        if (r4.hasNext() == false) goto L24;
        a6.a r5 = r4.next();
        if (r5 == null) goto L15;
        if (r5.b() == null) goto L15;
        if (TextUtils.equals(SystemUtils.f(), r5.a()) == false) goto L15;
        this.e = r5.b();
    L24:
        return this.e;
    }

    private void j(com.yy.im.model.a r4) {
        ((com.yy.hiyo.im.r) ServiceManagerProxy.d().U(com.yy.hiyo.im.r.class)).wx().f(r4.a);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, r4.a));
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.f, r4.a));
    }

    private boolean k(boolean r2, int r3) {
        if (r2 == false) goto L6;
        if (r3 != 1) goto L6;
        return true;
    L6:
        if (r2 == true) goto L9;
        if (r3 != 0) goto L11;
        return true;
    L11:
        return false;
    L9:
        return false;
    }

    private void m(GameInfo r4) {
        if (this.a == null) goto L6;
        com.yy.base.logger.m.l("IMGameInvitePresenter", "onReadyToInvite start invite gid: %s", new Object[]{r4.gid});
        this.a.a(r4);
        return;
    }

    private String o() {
        if (h() != null) goto L5;
    L13:
        com.yy.base.logger.m.l("IMGameInvitePresenter", "randImContent  is null", new Object[0]);
        return "";
    L5:
        if (this.e.size() <= 0) goto L13;
        int r0 = (int) (Math.random() * ((double) this.e.size()));
        if (r0 >= this.e.size()) goto L12;
        return this.e.get(r0);
    L12:
        return this.e.get(0);
    }

    public void b(String r2, int r3) {
        this.c.put(r2, Integer.valueOf(r3));
    }

    public void c(String r2, int r3) {
        this.d.put(r2, Integer.valueOf(r3));
    }

    public int g(String r3) {
        if (com.yy.base.utils.r.e(r3) == true) goto L12;
        ConcurrentHashMap<String, Integer> r0 = this.c;
        if (r0 == null) goto L12;
        Integer r4 = r0.get(r3);
        if (r4 != null) goto L11;
        return 99;
    L11:
        return r4.intValue();
    L12:
        return 99;
    }

    public int i(String r3) {
        if (com.yy.base.utils.r.e(r3) == true) goto L12;
        ConcurrentHashMap<String, Integer> r0 = this.d;
        if (r0 == null) goto L12;
        Integer r4 = r0.get(r3);
        if (r4 != null) goto L11;
        return 0;
    L11:
        return r4.intValue();
    L12:
        return 0;
    }

    public void l(String r7, int r8) {
        com.yy.base.logger.m.l("IMGameInvitePresenter", "onClickInvite gid: %s", new Object[]{r7});
        GameInfo r2 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7);
        if (r2 != null) goto L6;
        com.yy.base.logger.m.d("IMGameInvitePresenter", "onClickInvite gameInfo is null gid: %s", new Object[]{r7});
        return;
    L6:
        r2.setPrecipitationSource(r8);
        this.b = r7;
        boolean r9 = ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(r2);
        com.yy.base.logger.m.l("IMGameInvitePresenter", "onClickInvite gid: %s  isDownLoad: %s", new Object[]{r7, Boolean.valueOf(r9)});
        if (r9 == true) goto L9;
        r2.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.home);
        ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).Jk(r2);
        this.g.d(r2.downloadInfo);
        return;
    L9:
        m(r2);
    }

    public void n() {
        this.g.a();
        this.b = null;
        this.a = null;
        this.c.clear();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onState(com.yy.base.event.kvo.b r7) {
        GameDownloadInfo r0 = (GameDownloadInfo) r7.t();
        if (r7.o() != GameDownloadInfo.DownloadState.download_finish) goto L8;
        com.yy.base.logger.m.l("IMGameInvitePresenter", "download finish gid: %s  mLastClickGid: %s", new Object[]{r0.gameId, this.b});
        if (p1.k(r0.gameId, this.b) == false) goto L11;
        m(((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.b));
        return;
    L11:
        return;
    L8:
        if (r0.getState() != GameDownloadInfo.DownloadState.download_fail) goto L13;
        com.yy.base.logger.m.l("IMGameInvitePresenter", "download gid: %s fail msg: %s", new Object[]{r0.gameId, p1.p("{\"errorCode\": %d, \"errorInfo\": %s}", new Object[]{Integer.valueOf(r0.downloadErrCode), r0.downloadErrInfo})});
        return;
    }

    public void p(GameMessageModel r18, boolean r19, int r20) {
        if (r18 != null) goto L6;
        return;
    L6:
        if (r18.getGameTimeLimitType() != 2) goto L8;
        return;
    L8:
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r18.getGameId());
        if (r0 == null) goto L14;
        if (r0.getGameMode() != 6) goto L14;
        return;
    L14:
        if (r18.getFrom() != 0) goto L16;
        boolean r1 = true;
    L17:
        int r3 = r18.getType();
        com.yy.base.logger.m.l("IMGameInvitePresenter", "sendLocalGameInviteMsg gid: %s  isSelf: %s  opt: %s toUserUid: %s  toUserName: %s  content: %s", new Object[]{r18.getGameId(), Boolean.valueOf(r1), Integer.valueOf(r3), Long.valueOf(r18.getToUserId()), r18.getToUserName(), r18.getContent()});
        com.yy.im.model.a r14 = null;
        if (k(r1, r3) == true) goto L21;
        com.yy.im.model.a r2 = f(r18.getContent(), r18.getToUserId());
        com.yy.im.model.a r4 = null;
    L20:
        r14 = r2;
    L35:
        if (ServiceManagerProxy.d() == null) goto L48;
        if (r14 != null) goto L38;
        return;
    L38:
        if (r20 != 1) goto L41;
        if (r4 == null) goto L41;
        com.yy.base.logger.m.l("IMGameInvitePresenter", "insertMsg  is imInviteMsg", new Object[0]);
        j(r4);
    L41:
        j(r14);
        if (r4 == null) goto L45;
        if (r20 == 1) goto L45;
        com.yy.base.logger.m.l("IMGameInvitePresenter", "insertMsg  is imInviteMsg", new Object[0]);
        j(r4);
    L45:
        if (r19 == false) goto L50;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, r14.a));
        return;
    L50:
        return;
    L48:
        return;
    L21:
        long r15 = System.currentTimeMillis();
        r2 = e(r18.getToUserName(), r18.getToUserId(), r18.getGameName(), r18.getGameId(), r15, r20);
        if (r20 != 1) goto L25;
        r4 = f(x0.k(R.string.tips_precipitation_im_game_invite_sys_text), r18.getToUserId());
    L33:
        if (d(r2) == true) goto L20;
    L25:
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.y.getTest()) == false) goto L31;
        String r5 = o();
        if (TextUtils.isEmpty(r5) == true) goto L29;
        com.yy.im.model.a r6 = com.yy.im.module.room.utils.b.l(r18.getToUserId(), r5, r15 + 1, 0);
    L30:
        com.yy.base.logger.m.l("IMGameInvitePresenter", "textContent = %s mMessageListener is null %s", new Object[]{r5});
        r4 = r6;
        goto L33
    L29:
        r6 = null;
        goto L30
    L31:
        r4 = null;
        goto L33
    L16:
        r1 = false;
        goto L17
    }
}
