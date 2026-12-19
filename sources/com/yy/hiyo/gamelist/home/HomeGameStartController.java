package com.yy.hiyo.gamelist.home;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.PushNotificationData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.DownloadGameErrorInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IGameDownloadCallback;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.webservice.WebEnvSettings;
import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class HomeGameStartController extends com.yy.framework.core.k implements com.yy.appbase.floatnotice.b {
    private SparseBooleanArray a;
    private HashMap<String, IGameDownloadCallback> b;
    private GameExtraInfo c;
    private boolean d;
    private boolean f;
    private HashMap<String, c> g;
    private Queue<GameInfo> h;

    private static class StartGameException extends RuntimeException {
        StartGameException(String r1) {
            super(r1);
        }
    }

    class a implements Runnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ boolean b;
        final /* synthetic */ GameExtraInfo c;
        final /* synthetic */ IGameDownloadCallback d;
        final /* synthetic */ HomeGameStartController f;

        a(HomeGameStartController r1, GameInfo r2, boolean r3, GameExtraInfo r4, IGameDownloadCallback r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = GameInfo.isNewGameLoadSupport(this.a);
            if (r0 == false) goto L5;
        L8:
            boolean r6 = true;
        L9:
            com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "isCheckGameType=%b, isDownloaded=%b", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r6)});
            HomeGameStartController.uO(this.f, this.b);
            HomeGameStartController.vO(this.f, this.a, r6, this.c, this.b, this.d);
            return;
        L5:
            if (((IGameService) this.f.getServiceManager().U(IGameService.class)).ry(this.a) == true) goto L8;
            r6 = false;
            goto L9
        }
    }

    class b implements Runnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ boolean b;
        final /* synthetic */ GameExtraInfo c;
        final /* synthetic */ boolean d;
        final /* synthetic */ IGameDownloadCallback f;
        final /* synthetic */ HomeGameStartController g;

        b(HomeGameStartController r1, GameInfo r2, boolean r3, GameExtraInfo r4, boolean r5, IGameDownloadCallback r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HomeGameStartController.wO(this.g).get(this.a.getGameMode(), true) == false) goto L13;
            GameReportV1.Companion r0 = GameReportV1.Companion;
            GameInfo r1 = this.a;
            r0.newEmpty(r1.gid, r1.getModulerVer());
            if (this.b == false) goto L7;
        L12:
            HomeGameStartController.xO(this.g, this.a, this.c);
            return;
        L7:
            if (GameInfo.isSupportRoomGame(this.a) == true) goto L12;
            if (GameInfo.isUnnecessaryDownload(this.a) == true) goto L12;
            HomeGameStartController.yO(this.g, this.a, this.c, this.d, this.f);
            return;
        L13:
            HomeGameStartController.zO(this.g, this.a, this.b);
        }
    }

    private static class c {
        public GameExtraInfo a;
        public boolean b;

        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }
    }

    public static class d implements IGameDownloadCallback {
        static final IGameDownloadCallback a = null;

        static {
            a = new d();
        }

        public d() {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadBegin(BasicGameInfo r1) {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadError(BasicGameInfo r1, int r2, String r3) {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadSucceed(BasicGameInfo r1) {
        }
    }

    public HomeGameStartController(com.yy.framework.core.m r4) {
        super(r4);
        this.a = new SparseBooleanArray(5);
        this.d = false;
        this.f = true;
        this.g = new HashMap();
        this.h = new LinkedList();
        AO(1, true);
        AO(4, true);
        AO(5, true);
        AO(6, true);
        AO(3, false);
        AO(2, false);
        UO(com.yy.appbase.notify.a.j);
        UO(com.yy.appbase.notify.a.k);
        UO(com.yy.framework.core.e.e);
    }

    private void AO(int r2, boolean r3) {
        this.a.put(r2, r3);
    }

    private void BO(String r3, IGameDownloadCallback r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.b != null) goto L7;
        this.b = new HashMap(4);
    L7:
        this.b.put(r3, r4);
    }

    private boolean CO(View r6, Rect r7) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r6.getGlobalVisibleRect(r7) == true) goto L8;
    L14:
        boolean r8 = false;
    L15:
        if (r8 == false) goto L26;
        int r9 = w0.f() - w0.d(56.0f);
        int[] r1 = new int[2];
        r6.getLocationOnScreen(r1);
        int r3 = r1[0];
        if (r3 <= 0) goto L26;
        if ((r3 + r6.getWidth()) >= com.yy.hiyo.gamelist.home.ui.k.d()) goto L26;
        int r2 = r1[1];
        if (r2 <= 0) goto L26;
        if ((r2 + r6.getHeight()) >= r9) goto L26;
        return this.f;
    L26:
        return false;
    L8:
        if (r6.getHeight() <= 0) goto L14;
        int r4 = r7.top;
        if (r4 < 0) goto L14;
        if (r7.bottom < (r4 + r6.getHeight())) goto L14;
        r8 = true;
        goto L15
    }

    private void EO(GameInfo r6, GameExtraInfo r7, boolean r8, IGameDownloadCallback r9) {
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "downloadGame gid: %s", new Object[]{r6.gid});
        this.c = r7;
        if (r7 == null) goto L5;
        r7.setGameId(r6.getGid());
    L5:
        BO(r6.getGid(), r9);
        c r10 = new c(null);
        r10.a = r7;
        r10.b = r8;
        this.g.put(r6.gid, r10);
        int r11 = r6.getGameMode();
        if (r11 != 1) goto L8;
    L18:
        FO(r6);
        return;
    L8:
        if (r11 != 2) goto L10;
        PO(r6, true, false);
        return;
    L10:
        if (r11 != 3) goto L12;
        if (r8 == true) goto L18;
        RO(r6, true);
        return;
    L12:
        if (r11 == 4) goto L18;
        goto L18
    }

    private void FO(GameInfo r3) {
        HO(r3.getGid()).onDownloadBegin(r3);
        r3.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.home);
        IGameService r0 = (IGameService) getServiceManager().U(IGameService.class);
        if (r0 == null) goto L6;
        r0.Jk(r3);
        r0.SD(r3.getGid());
        return;
    }

    private void GO(GameInfo r3, boolean r4) {
        int r5 = r3.getGameMode();
        if (r5 != 2) goto L5;
        PO(r3, true, false);
        return;
    L5:
        if (r5 != 3) goto L11;
        RO(r3, true);
        return;
    }

    @Nonnull
    private IGameDownloadCallback HO(String r2) {
        if (com.yy.base.utils.r.e(r2) == true) goto L15;
        HashMap<String, IGameDownloadCallback> r0 = this.b;
        if (r0 == null) goto L15;
        if (r0.get(r2) == null) goto L15;
        IGameDownloadCallback r3 = this.b.get(r2);
        if (r3 == null) goto L13;
        return r3;
    L13:
        return d.a;
    L15:
        return d.a;
    }

    private void IO(@Nonnull GameInfo r7, @Nullable GameExtraInfo r8) {
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "internalStart gid: %s", new Object[]{r7.gid});
        this.g.remove(r7.gid);
        if (r7.isGoldGame() == false) goto L5;
    L6:
        v.r().a(com.yy.appbase.growth.l.s);
    L7:
        if (r8 != null) goto L9;
        String r1 = "";
    L11:
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if (r7.getGameMode() == 8) goto L16;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.mixmodule.base.b.z;
        r4.obj = r1;
        sendMessage(r4);
    L16:
        switch(r7.getGameMode()) {
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L41;
            case 6: goto L37;
            case 7: goto L41;
            case 8: goto L36;
            case 9: goto L21;
            case 10: goto L17;
            case 11: goto L20;
            default: goto L17;
        };
    L17:
        com.yy.base.logger.m.d("FTHomePage.List HomeGameStartController", "unknown game mode %d", new Object[]{Integer.valueOf(r7.getGameMode())});
        if (r7.gid.equals("secretcall") == false) goto L43;
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).r0(r7.gid, r7);
        WebEnvSettings r9 = new WebEnvSettings();
        r9.originUrl = UriProvider.U0();
        r9.url = UriProvider.U0();
        r9.isShowBackBtn = false;
        r9.usePageTitle = false;
        r9.isFullScreen = true;
        r9.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r9);
    L44:
        this.c = null;
        return;
    L43:
        if (com.yy.base.env.l.F() == false) goto L44;
        throw new StartGameException("unknown game mode " + r7.getGameMode() + ", gameInfo " + r7.toString());
    L20:
        aP(r7, r8);
        goto L44
    L21:
        com.yy.hiyo.game.service.bean.j r0 = new com.yy.hiyo.game.service.bean.j(GameContextDef$JoinFrom.FROM_HOME);
        String r2 = "game_from";
        if (r8 == null) goto L34;
        r0.addExtendValue("first_ent_type", Integer.valueOf(r8.getGameFirstEntType()));
        r0.addExtendValue("second_ent_type", Integer.valueOf(r8.getGameSecondEntType()));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r8.getGameThirdEntType()));
        r0.addExtendValue("game_ent_deep_uri", r8.getGameEntDeepUri());
        if (TextUtils.isEmpty(r8.getGameEntCommentField()) == true) goto L26;
        r0.addExtendValue("comment_field", r8.getGameEntCommentField());
    L26:
        String r3 = r8.getExtend();
        if (p1.G(r3) == false) goto L30;
        r0.addExtendValue("extend_from_h5", r3);
    L30:
        if (r8.getOpenGameSource() == null) goto L32;
        String r5 = r8.getOpenGameSource();
    L33:
        r0.addExtendValue("game_from", r5);
        r0.addExtendValue("new_algo_token", r8.recommendToken);
        String r10 = r8.getOpenGameSource();
        r2 = "game_open_source";
    L35:
        r0.addExtendValue(r2, r10);
        r0.setGameInfo(r7);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r7, r0);
        goto L44
    L32:
        r5 = GameContextDef$GameFrom.HOME_PAGE_GAME.getId();
        goto L33
    L34:
        r10 = GameContextDef$GameFrom.HOME_PAGE_GAME.getId();
        goto L35
    L36:
        cP(r7, r8);
        goto L44
    L37:
        WO(r7, r8);
        goto L44
    L38:
        eP(r7, r8);
        goto L44
    L39:
        XO(r7, r8);
        goto L44
    L40:
        dP(r7, r8);
        goto L44
    L41:
        bP(r7, r8);
        goto L44
    L9:
        r1 = r8.getBackHandleUri();
        goto L11
    L5:
        if (r7.isGoldMode() == false) goto L7;
        goto L6
    }

    private boolean JO(GameInfo r4) {
        Iterator<GameInfo> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (p1.k(r0.next().gid, r4.gid) == false) goto L4;
        return true;
    L8:
        return false;
    }

    private /* synthetic */ void KO() {
        if (this.h.size() <= 0) goto L14;
        Object r0 = sendMessageSync(com.yy.framework.core.d.CHANNEL_NEED_FORBID_TOAST);
        if ((r0 instanceof Boolean) == false) goto L11;
        if (((Boolean) r0).booleanValue() == false) goto L11;
        com.yy.base.logger.m.d("FTHomePage.List HomeGameStartController", "channel is playing game,block float bar", new Object[0]);
        return;
    L11:
        if (this.f == true) goto L15;
        LO(false);
        return;
    L15:
        return;
    }

    private void LO(boolean r21) {
        Rect r0 = new Rect();
        ArrayList r2 = new ArrayList(0);
        View r4 = null;
        c r5 = null;
    L3:
        GameInfo r6 = this.h.poll();
        if (r6 == null) goto L15;
        r5 = this.g.get(r6.gid);
        if (r5 == null) goto L10;
        this.g.remove(r6.gid);
        GameExtraInfo r7 = r5.a;
        if (r7 == null) goto L10;
        r4 = r7.getEntranceView();
    L10:
        if (r21 == false) goto L13;
        if (CO(r4, r0) == true) goto L3;
    L13:
        r2.add(r6);
        goto L3
    L15:
        if (r2.isEmpty() == false) goto L17;
        return;
    L17:
        if (this.f == false) goto L36;
        GameInfo r1 = (GameInfo) r2.get(r2.size() - 1);
        String r3 = r1.getIconUrl();
        if (p1.E(r3) == false) goto L21;
        r3 = r1.getImIconUrl();
    L21:
        com.yy.appbase.floatnotice.c r10 = new com.yy.appbase.floatnotice.c(R.drawable.single_game_icon, r3);
        com.yy.appbase.floatnotice.d r12 = new com.yy.appbase.floatnotice.d(x0.k(R.string.home_game_download_toast_title));
        com.yy.appbase.floatnotice.d r13 = new com.yy.appbase.floatnotice.d(x0.l(R.string.home_game_download_toast_content, new Object[]{r1.getGname()}));
        com.yy.appbase.floatnotice.d r14 = new com.yy.appbase.floatnotice.d(x0.k(R.string.short_tips_btn_play));
        r14.b(x0.e(R.drawable.bg_download_toast_action));
        com.yy.appbase.floatnotice.a r8 = new com.yy.appbase.floatnotice.a(r10, null, r12, r13, r14, 5000);
        if (r5 == null) goto L24;
        r8.u("game_bundle", r5);
    L24:
        r8.u("game_info", r1);
        r8.y(this);
        r8.h(new String[]{"HomePageNew", "HomePage"});
        Message r9 = Message.obtain();
        r9.what = com.yy.hiyo.im.m.s;
        r9.obj = r8;
        r9.arg1 = 0;
        v.r().v(r9);
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "notifyDownloadFinish showFloatNotice gameId: %s", new Object[]{r1.gid});
        return;
    L36:
        Iterator r11 = r2.iterator();     // Catch: Exception -> L33
    L26:
        if (r11.hasNext() == false) goto L49;
        GameInfo r15 = (GameInfo) r11.next();     // Catch: Exception -> L33
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "notifyDownloadFinish showPush gameId: %s", new Object[]{r15.gid});     // Catch: Exception -> L33
        String r16 = r15.getIconUrl();     // Catch: Exception -> L33
        if (p1.E(r16) == false) goto L31;
        r16 = r15.getImIconUrl();     // Catch: Exception -> L33
    L31:
        JSONObject r17 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L33
        JSONObject r18 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L33
        r18.put("gameid", r15.gid);     // Catch: Exception -> L33
        r17.put("jump", r18);     // Catch: Exception -> L33
        r17.put("type", String.valueOf(PushPayloadType.kPushPayloadGamePublic.getValue()));     // Catch: Exception -> L33
        NotificationManager.Instance.showNotification(this.mContext, new PushNotificationData(0, "512", PushSourceType.kPushSourceGameDownloadFinish, r17).c0(x0.l(R.string.home_game_download_toast_content, new Object[]{r15.getGname()}), x0.k(R.string.home_game_download_toast_title), r16).d0(true, false).h0(com.yy.appbase.account.b.n()));     // Catch: Exception -> L33
        goto L26
    L49:
        return;
    L33:
        e = move-exception;
        com.yy.base.logger.m.c("FTHomePage.List HomeGameStartController", "showPush error", e, new Object[0]);
    }

    private void MO() {
        com.yy.base.taskexecutor.u.X(new j(this), 1000);
    }

    private void OO(GameInfo r6) {
        HO(r6.getGid()).onDownloadSucceed(r6);
        VO(r6.getGid());
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "onDownloadSucceed gid: %s", new Object[]{r6.gid});
        if (this.g.containsKey(r6.gid) == true) goto L7;
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "onDownloadSucceed ignore, game: %s not contain bundle", new Object[]{r6.gid});
        return;
    L7:
        if (JO(r6) == true) goto L9;
        this.h.offer(r6);
    L11:
        if (this.f == true) goto L13;
        LO(false);
        return;
    L13:
        String r7 = getCurrentWindow().getName();
        com.yy.hiyo.newhome.v5.d r1 = (com.yy.hiyo.newhome.v5.d) getServiceManager().U(com.yy.hiyo.newhome.v5.d.class);
        if (r1 != null) goto L16;
        return;
    L16:
        if (com.yy.appbase.constant.b.c(r7) == true) goto L18;
        return;
    L18:
        if (r1.M().getCurrentNaviType() != HomeNaviType.GAME) goto L24;
        LO(true);
        return;
    L24:
        return;
    L9:
        com.yy.base.logger.m.w("FTHomePage.List HomeGameStartController", "onDownloadSucceed gameInfo: %s is already in queue", new Object[]{r6.gid});
        goto L11
    }

    private void TO(GameInfo r9, boolean r10, GameExtraInfo r11, boolean r12, IGameDownloadCallback r13) {
        com.yy.base.taskexecutor.u.W(new b(this, r9, r10, r11, r12, r13));
    }

    private void VO(String r2) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.e(r2) == true) goto L9;
        this.b.remove(r2);
        return;
    }

    private void WO(GameInfo r5, GameExtraInfo r6) {
        if (r6 == null) goto L4;
        String r0 = r6.getRoomId();
        boolean r1 = r6.isCreateNewIfNoRoom();
    L5:
        IndieGamePlayContext r2 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_HOME).roomId(r0).build();
        if (r6 == null) goto L23;
        r2.addExtendValue("first_ent_type", Integer.valueOf(r6.getGameFirstEntType()));
        r2.addExtendValue("second_ent_type", Integer.valueOf(r6.getGameSecondEntType()));
        r2.addExtendValue("third_ent_type", Integer.valueOf(r6.getGameThirdEntType()));
        r2.addExtendValue("game_ent_deep_uri", r6.getGameEntDeepUri());
        if (TextUtils.isEmpty(r6.getGameEntCommentField()) == true) goto L10;
        r2.addExtendValue("comment_field", r6.getGameEntCommentField());
    L10:
        String r3 = r6.getExtend();
        if (p1.G(r3) == false) goto L14;
        r2.addExtendValue("extend_from_h5", r3);
    L14:
        if ("ludo".equals(r6.getGameSource()) == false) goto L19;
        GameContextDef$GameFrom r4 = GameContextDef$GameFrom.OFFICIAL_NO_Game;
    L16:
        String r7 = r4.getId();
    L17:
        r2.addExtendValue("game_from", r7);
        r2.addExtendValue("createNewIfNoRoom", Boolean.valueOf(r1));
        r2.addExtendValue("new_algo_token", r6.recommendToken);
        r2.addExtendValue("game_open_source", r6.getOpenGameSource());
        goto L23
    L19:
        if (r6.getOpenGameSource() == null) goto L21;
        r7 = r6.getOpenGameSource();
        goto L17
    L21:
        r4 = GameContextDef$GameFrom.HOME_PAGE_GAME;
    L23:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r5, r2);
        return;
    L4:
        r0 = "";
        r1 = false;
        goto L5
    }

    private void XO(GameInfo r4, GameExtraInfo r5) {
        if (this.d == false) goto L6;
        if (r4 == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.game.a.f;
        r0.obj = r4.getGid();
        sendMessageSync(r0);
        this.d = false;
    L6:
        com.yy.hiyo.game.service.bean.singlegame.a r1 = new com.yy.hiyo.game.service.bean.singlegame.a.b(GameContextDef$JoinFrom.FROM_HOME).e("").d();
        r1.addExtendValue("game_from", GameContextDef$GameFrom.HOME_PAGE_GAME.getId());
        if (r5 == null) goto L12;
        r1.addExtendValue("first_ent_type", Integer.valueOf(r5.getGameFirstEntType()));
        r1.addExtendValue("second_ent_type", Integer.valueOf(r5.getGameSecondEntType()));
        r1.addExtendValue("third_ent_type", Integer.valueOf(r5.getGameThirdEntType()));
        r1.addExtendValue("game_ent_deep_uri", r5.getGameEntDeepUri());
        if (TextUtils.isEmpty(r5.getGameEntCommentField()) == true) goto L11;
        r1.addExtendValue("comment_field", r5.getGameEntCommentField());
    L11:
        r1.addExtendValue("new_algo_token", r5.recommendToken);
        r1.addExtendValue("game_open_source", r5.getOpenGameSource());
    L12:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r4, r1);
    }

    private void aP(GameInfo r4, GameExtraInfo r5) {
        com.yy.hiyo.game.service.bean.j r0 = new com.yy.hiyo.game.service.bean.j(GameContextDef$JoinFrom.FROM_HOME);
        if (r5 == null) goto L20;
        r0.addExtendValue("first_ent_type", Integer.valueOf(r5.getGameFirstEntType()));
        r0.addExtendValue("second_ent_type", Integer.valueOf(r5.getGameSecondEntType()));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r5.getGameThirdEntType()));
        r0.addExtendValue("game_ent_deep_uri", r5.getGameEntDeepUri());
        if (TextUtils.isEmpty(r5.getGameEntCommentField()) == true) goto L7;
        r0.addExtendValue("comment_field", r5.getGameEntCommentField());
    L7:
        String r1 = r5.getExtend();
        if (p1.G(r1) == false) goto L11;
        r0.addExtendValue("extend_from_h5", r1);
    L11:
        if ("ludo".equals(r5.getGameSource()) == false) goto L16;
        GameContextDef$GameFrom r2 = GameContextDef$GameFrom.OFFICIAL_NO_Game;
    L13:
        String r3 = r2.getId();
    L14:
        r0.addExtendValue("game_from", r3);
        r0.addExtendValue("new_algo_token", r5.recommendToken);
        r0.addExtendValue("game_open_source", r5.getOpenGameSource());
        goto L20
    L16:
        if (r5.getOpenGameSource() == null) goto L18;
        r3 = r5.getOpenGameSource();
        goto L14
    L18:
        r2 = GameContextDef$GameFrom.HOME_PAGE_GAME;
    L20:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r4, r0);
    }

    private void bP(GameInfo r5, GameExtraInfo r6) {
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HOME);
        if (r5.getExt() == null) goto L5;
        r0.addAllKV(r5.getExt());
    L5:
        if (r6 == null) goto L22;
        r0.addExtendValue("first_ent_type", Integer.valueOf(r6.getGameFirstEntType()));
        r0.addExtendValue("second_ent_type", Integer.valueOf(r6.getGameSecondEntType()));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r6.getGameThirdEntType()));
        r0.addExtendValue("game_ent_deep_uri", r6.getGameEntDeepUri());
        if (TextUtils.isEmpty(r6.getGameEntCommentField()) == true) goto L9;
        r0.addExtendValue("comment_field", r6.getGameEntCommentField());
    L9:
        r0.addExtendValue("isMatchAi", Boolean.valueOf(r6.isMatchAi()));
        r0.addExtendValue("matchAiSex", Integer.valueOf(r6.getMatchAiSex()));
        r0.addExtendValue("coin_grade", r6.getCoinGradeInfo());
        r0.addExtendValue("matchTargetUid", Long.valueOf(r6.getTargetUid()));
        String r1 = r6.getExtend();
        r0.addExtendValue("sourceGame", r6.getGameSourceGid());
        if (p1.G(r1) == false) goto L12;
        r0.addExtendValue("extend_from_h5", r1);
    L12:
        r0.addExtendValue("extend_from_h5", r1);
        if ("ludo".equals(r6.getGameSource()) == false) goto L18;
        GameContextDef$GameFrom r2 = GameContextDef$GameFrom.OFFICIAL_NO_Game;
    L15:
        String r3 = r2.getId();
    L16:
        r0.addExtendValue("game_from", r3);
        r0.addExtendValue("new_algo_token", r6.recommendToken);
        r0.addExtendValue("game_open_source", r6.getOpenGameSource());
        goto L22
    L18:
        if (r6.getOpenGameSource() == null) goto L20;
        r3 = r6.getOpenGameSource();
        goto L16
    L20:
        r2 = GameContextDef$GameFrom.HOME_PAGE_GAME;
    L22:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r5, r0, null);
    }

    private void cP(GameInfo r8, GameExtraInfo r9) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.e.a;
        r0.obj = r8;
        Bundle r10 = new Bundle();
        boolean r1 = false;
        if (r9 == null) goto L5;
        int r2 = r9.getFrom();
    L7:
        if (r2 != 1) goto L10;
        r10.putInt(RemoteMessageConst.FROM, 1);
    L23:
        if (r9 == null) goto L27;
        r10.putParcelable("entry_info", new EntryInfo(FirstEntType.getByValue(r9.getFirstEntType()), r9.getSecEntType(), r9.getThirdEntType()));
        r10.putString("first_ent_type", r9.getGameFirstEntType() + "");
        r10.putString("second_ent_type", r9.getGameSecondEntType() + "");
        r10.putString("third_ent_type", r9.getGameThirdEntType() + "");
        r10.putString("game_ent_deep_uri", r9.getGameEntDeepUri() + "");
        if (TextUtils.isEmpty(r9.getGameEntCommentField()) == true) goto L27;
        r10.putString("comment_field", r9.getGameEntCommentField());
    L27:
        if (r9 != null) goto L29;
    L31:
        r10.putBoolean("back_to_list", r1);
        if (r9 != null) goto L34;
        String r11 = null;
    L35:
        r10.putString("back_handle_uri", r11);
        r0.setData(r10);
        sendMessage(r0);
        return;
    L34:
        r11 = r9.getBackHandleUri();
        goto L35
    L29:
        if (r9.getBackToChannelList() == false) goto L31;
        r1 = true;
        goto L31
    L10:
        if (r2 != 3) goto L13;
        int r3 = 4;
    L12:
        r10.putInt(RemoteMessageConst.FROM, r3);
        goto L23
    L13:
        int r5 = 2;
        if (r2 != 2) goto L16;
    L15:
        r10.putInt(RemoteMessageConst.FROM, r5);
        goto L23
    L16:
        r5 = 6;
        if (r2 != 6) goto L20;
        r3 = 5;
        goto L12
    L20:
        if (r2 == 7) goto L15;
        r10.putInt(RemoteMessageConst.FROM, 0);
        goto L23
    L5:
        r2 = 0;
        goto L7
    }

    private void dP(GameInfo r4, GameExtraInfo r5) {
        com.yy.hiyo.game.service.bean.j r0 = new com.yy.hiyo.game.service.bean.j(GameContextDef$JoinFrom.FROM_HOME);
        r0.addExtendValue("game_from", GameContextDef$GameFrom.HOME_PAGE_GAME.getId());
        if (r5 == null) goto L8;
        r0.addExtendValue("first_ent_type", Integer.valueOf(r5.getGameFirstEntType()));
        r0.addExtendValue("second_ent_type", Integer.valueOf(r5.getGameSecondEntType()));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r5.getGameThirdEntType()));
        r0.addExtendValue("game_ent_deep_uri", r5.getGameEntDeepUri());
        if (TextUtils.isEmpty(r5.getGameEntCommentField()) == true) goto L7;
        r0.addExtendValue("comment_field", r5.getGameEntCommentField());
    L7:
        r0.addExtendValue("new_algo_token", r5.recommendToken);
        r0.addExtendValue("game_open_source", r5.getOpenGameSource());
    L8:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r4, r0);
    }

    private void eP(GameInfo r4, GameExtraInfo r5) {
        com.yy.hiyo.game.service.bean.l r0 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_HOME);
        r0.setGameInfo(r4);
        if (r5 == null) goto L12;
        r0.addExtendValue("first_ent_type", Integer.valueOf(r5.getGameFirstEntType()));
        r0.addExtendValue("second_ent_type", Integer.valueOf(r5.getGameSecondEntType()));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r5.getGameThirdEntType()));
        r0.addExtendValue("game_ent_deep_uri", r5.getGameEntDeepUri());
        if (TextUtils.isEmpty(r5.getGameEntCommentField()) == true) goto L7;
        r0.addExtendValue("comment_field", r5.getGameEntCommentField());
    L7:
        r0.p(r5.isAutoMatch());
        if (r5.getOpenGameSource() == null) goto L10;
        String r1 = r5.getOpenGameSource();
    L11:
        r0.addExtendValue("game_from", r1);
        r0.addExtendValue("new_algo_token", r5.recommendToken);
        r0.addExtendValue("game_open_source", r5.getOpenGameSource());
        goto L12
    L10:
        r1 = GameContextDef$GameFrom.HOME_PAGE_GAME.getId();
    L12:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r4, r0);
    }

    private void onDownloadError(BasicGameInfo r2, int r3, String r4) {
        HO(r2.getGid()).onDownloadError(r2, r3, r4);
        VO(r2.getGid());
    }

    public static /* synthetic */ void tO(HomeGameStartController r0) {
        r0.KO();
    }

    static /* synthetic */ boolean uO(HomeGameStartController r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void vO(HomeGameStartController r0, GameInfo r1, boolean r2, GameExtraInfo r3, boolean r4, IGameDownloadCallback r5) {
        r0.TO(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ SparseBooleanArray wO(HomeGameStartController r0) {
        return r0.a;
    }

    static /* synthetic */ void xO(HomeGameStartController r0, GameInfo r1, GameExtraInfo r2) {
        r0.IO(r1, r2);
    }

    static /* synthetic */ void yO(HomeGameStartController r0, GameInfo r1, GameExtraInfo r2, boolean r3, IGameDownloadCallback r4) {
        r0.EO(r1, r2, r3, r4);
    }

    static /* synthetic */ void zO(HomeGameStartController r0, GameInfo r1, boolean r2) {
        r0.GO(r1, r2);
    }

    @Override // com.yy.appbase.floatnotice.b
    public void BE(@NotNull com.yy.appbase.floatnotice.a r4) {
        Object r5 = r4.m("game_info");
        if ((r5 instanceof GameInfo) == false) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p(RemoteMessageConst.MSGTYPE, "game_downloaded_pop").p("gid", ((GameInfo) r5).gid).p("location", "1"));
        return;
    }

    public void DO(BasicGameInfo r2) {
        GameExtraInfo r0 = this.c;
        if (r0 == null) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (p1.k(r0.getGameId(), r2.getGid()) == false) goto L11;
        this.c = null;
        return;
    L11:
        return;
    }

    @Override // com.yy.appbase.floatnotice.b
    public void Lx(@NotNull com.yy.appbase.floatnotice.a r1) {
    }

    @Override // com.yy.appbase.floatnotice.b
    public void NC(@NotNull com.yy.appbase.floatnotice.a r4) {
        Object r0 = r4.m("game_info");
        if ((r0 instanceof GameInfo) == false) goto L10;
        GameInfo r1 = (GameInfo) r0;
        Object r5 = r4.m("game_bundle");
        if ((r5 instanceof c) == false) goto L7;
        c r6 = (c) r5;
        ZO(r1, r6.a, r6.b, null);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "game_downloaded_pop").p("gid", r1.gid).p("location", "1"));
        return;
    L7:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Bn(r1, GameContextDef$JoinFrom.FROM_HOME);
        goto L8
    }

    public void NO() {
        LO(false);
    }

    public void PO(GameInfo r3, boolean r4, boolean r5) {
        DO(r3);
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_HOME);
        r0.e(r3.gid);
        if (r4 == false) goto L6;
        if (r5 == false) goto L6;
        String r6 = "selectDownloadAndOpen";
    L8:
        r0.f(r6);
    L11:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 2);
        return;
    L6:
        if (r4 == false) goto L9;
        r6 = "selectDownloadGame";
        goto L8
    L9:
        if (r5 == false) goto L11;
        r6 = "selectOpenGame";
        goto L8
    }

    public void QO(GameInfo r4, boolean r5, boolean r6, int r7, int r8) {
        DO(r4);
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_HOME);
        r0.addExtendValue("first_ent_type", 12);
        r0.addExtendValue("second_ent_type", Integer.valueOf(r7));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r8));
        r0.e(r4.gid);
        if (r5 == false) goto L6;
        if (r6 == false) goto L6;
        String r9 = "selectDownloadAndOpen";
    L8:
        r0.f(r9);
    L11:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 2);
        return;
    L6:
        if (r5 == false) goto L9;
        r9 = "selectDownloadGame";
        goto L8
    L9:
        if (r6 == false) goto L11;
        r9 = "selectOpenGame";
        goto L8
    }

    public void RO(GameInfo r3, boolean r4) {
        DO(r3);
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_HOME);
        r0.e(r3.gid);
        if (r4 == false) goto L5;
        String r5 = "selectDownloadAndOpen";
    L6:
        r0.f(r5);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
        return;
    L5:
        r5 = "default";
        goto L6
    }

    public void SO(GameInfo r4, boolean r5, int r6, int r7) {
        DO(r4);
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_HOME);
        r0.addExtendValue("first_ent_type", 12);
        r0.addExtendValue("second_ent_type", Integer.valueOf(r6));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r7));
        r0.e(r4.gid);
        if (r5 == false) goto L5;
        String r8 = "selectDownloadAndOpen";
    L6:
        r0.f(r8);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
        return;
    L5:
        r8 = "default";
        goto L6
    }

    protected void UO(int r2) {
        z.i().p(r2, this);
    }

    public void YO(GameInfo r2, GameExtraInfo r3, IGameDownloadCallback r4) {
        ZO(r2, r3, false, r4);
    }

    public void ZO(GameInfo r10, GameExtraInfo r11, boolean r12, IGameDownloadCallback r13) {
        if (r10 == null) goto L5;
        com.yy.base.logger.m.l("FTHomePage.List HomeGameStartController", "start %s", new Object[]{r10.getGid()});
        com.yy.base.taskexecutor.u.q(new a(this, r10, r12, r11, r13));
        return;
    L5:
        com.yy.base.logger.m.d("FTHomePage.List HomeGameStartController", "GameInfo is null", new Object[0]);
    }

    @Override // com.yy.appbase.floatnotice.b
    public void Zr(@NotNull com.yy.appbase.floatnotice.a r1) {
    }

    @Override // com.yy.appbase.floatnotice.b
    public void j6(@NotNull com.yy.appbase.floatnotice.a r1) {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        if (r0 != com.yy.appbase.notify.a.j) goto L15;
        Object r4 = r3.b;
        if ((r4 instanceof GameInfo) == false) goto L27;
        GameInfo r5 = (GameInfo) r4;
        GameExtraInfo r1 = this.c;
        if (r1 != null) goto L9;
    L13:
        OO(r5);
        return;
    L9:
        if (r1.isAutoStart() == false) goto L13;
        if (p1.k(this.c.getGameId(), r5.getGid()) == false) goto L13;
        IO(r5, this.c);
        goto L13
    L27:
        return;
    L15:
        if (r0 != com.yy.appbase.notify.a.k) goto L20;
        Object r6 = r3.b;
        if ((r6 instanceof DownloadGameErrorInfo) == false) goto L29;
        DownloadGameErrorInfo r7 = (DownloadGameErrorInfo) r6;
        onDownloadError(r7.gameInfo, r7.code, r7.msg);
        return;
    L29:
        return;
    L20:
        if (r0 != com.yy.framework.core.e.e) goto L31;
        Object r8 = r3.b;
        if ((r8 instanceof Boolean) == false) goto L32;
        boolean r9 = ((Boolean) r8).booleanValue();
        this.f = r9;
        if (r9 == true) goto L33;
        MO();
        return;
    L33:
        return;
    L32:
        return;
    }
}
