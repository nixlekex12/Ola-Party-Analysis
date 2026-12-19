package com.yy.game.main.moudle;

import android.app.ActivityManager;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.b;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.protocol.c;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k {
    private static final List<String> c = null;
    private static volatile long d;
    static boolean f;
    private long a;
    private c b;

    /* JADX INFO: renamed from: com.yy.game.main.moudle.a$a, reason: collision with other inner class name */
    class C0972a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ a a;

        C0972a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameViewAttach(j r17) {
            super.onGameViewAttach(r17);
            if (r17 != null) goto L6;
            m.d("GameReportController", "report game start error !!!!!!", new Object[0]);
            return;
        L6:
            long r7 = ((Long) r17.getExtendValue("session_id", 0L)).longValue();
            if (r7 != a.tO()) goto L9;
            return;
        L9:
            a.uO(r7);
            a.wO(this.a, SystemClock.elapsedRealtime());
            String r5 = r17.getPlayerSessionId();
            if (r17.getGameInfo() == null) goto L12;
            String r9 = r17.getGameInfo().getGid();
        L13:
            String r12 = r17.getExtendValue("comment_field", "").toString();
            if (((Integer) r17.getExtendValue("first_ent_type", 0)).intValue() <= 0) goto L16;
        L20:
            m.l("GameReportController", "onGameViewAttach session_id: " + r7, new Object[0]);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "game_open").p("room_id", r5).p("gid", r9).p("gid_ver", r17.getGameInfo().getModulerVer()).p("first_ent_type", r17.getExtendValue("first_ent_type", 0).toString()).p("second_ent_type", r17.getExtendValue("second_ent_type", 0).toString()).p("third_ent_type", r17.getExtendValue("third_ent_type", 0).toString()).p("comment_field", r12).p("session_id", r7 + "").q(b.a(r17)));
            m.l("GameReportController", "start game report,gid:%s, ts:%d, roomId:%s", new Object[]{r9, Long.valueOf(a.vO(this.a)), r5});
            l.O(r17.getGameInfo().gid, r17.getGameInfo().getModulerVer());
            a.yO(r17, "game_open_detail");
            return;
        L16:
            if (a.xO().contains(r17.getGameInfo().gid) == true) goto L20;
            if (TextUtils.isEmpty(r12) == false) goto L20;
            r12 = r17.getExtendValue("game_ent_deep_uri", "").toString();
            goto L20
        L12:
            r9 = "";
            goto L13
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameViewDetach(j r15) {
            super.onGameViewDetach(r15);
            if (r15 != null) goto L7;
            m.d("GameReportController", "report game stop error !!!!!!", new Object[0]);
            return;
        L7:
            if (a.vO(this.a) == 0) goto L16;
            m.l("GameReportController", "onGameViewDetach session_id: " + r15.getExtendValue("session_id", 0L), new Object[0]);
            long r2 = SystemClock.elapsedRealtime() - a.vO(this.a);
            String r7 = r15.getPlayerSessionId();
            if (r15.getGameInfo() == null) goto L11;
            String r8 = r15.getGameInfo().getGid();
        L12:
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("room_id", r7).p("function_id", "game_close").p("gid", r8).p("game_dr", String.valueOf(r2)).p("gid_ver", r15.getGameInfo().getModulerVer()).p("session_id", r15.getExtendValue("session_id", 0L).toString());
            UserInfoKS r10 = r15.getPkOtherUInfo();
            if (r10 == null) goto L15;
            r6.p("uid_invite", r10.uid + "");
        L15:
            r6.q(b.a(r15));
            i.O(r6);
            m.l("GameReportController", "stop game report,gid:%s, dr:%d, roomId:%s", new Object[]{r8, Long.valueOf(r2), r7});
            goto L16
        L11:
            r8 = "";
        L16:
            a.wO(this.a, 0);
            l.P();
            com.yy.hiyo.gamelist.base.service.gamegrowth.b r16 = (com.yy.hiyo.gamelist.base.service.gamegrowth.b) this.a.getServiceManager().U(com.yy.hiyo.gamelist.base.service.gamegrowth.b.class);
            if (r16 == null) goto L20;
            r16.x2();
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(j r6, int r7, @Nullable DefaultWindow r8) {
            super.onLoadGameFinish(r6, r7, r8);
            if (r7 != 0) goto L16;
            long r9 = a.vO(this.a);
            long r0 = SystemClock.elapsedRealtime();
            if (r9 <= 0) goto L13;
            if (r0 <= r9) goto L13;
            int r2 = 1;
            if (r6 == null) goto L11;
            r2 = r6.getEngineProcessType();
        L11:
            a.zO(r6.getGameInfo(), (int) (r0 - r9), r6.gameHasDownload, r2);
        L13:
            if (r6.getGameInfo() == null) goto L17;
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "load_game_pack").p("gid", r6.getGameInfo().gid).p("gid_ver", GameVersion.a.H(r6.getGameInfo().gid)).p("gid_ver_new", r6.getGameInfo().getModulerVer()));
            return;
        L17:
            return;
        }
    }

    static {
        c = Arrays.asList(new String[]{"camp_unity_3d", "cafe_unity_3d", "ktv_unity_3d", "puasa_unity_3d", "soloshow_unity", "soloshow", "com_unity_engine", "com_unity_3d_1", "com_unity_3d", "cafe", "cafe_space_room_50300_50399", "cafe_space_room_50400", "cafe_space_room", "cafe_feature", "ktv_3d", "ktv_unity_3d", "ktv", "puasa"});
        d = -1;
        f = false;
    }

    public a(com.yy.framework.core.m r2) {
        super(r2);
        this.b = new C0972a(this);
        ((f) getServiceManager().U(f.class)).registerGameLifecycle(this.b);
        CO();
    }

    private static void AO(int r3, int r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "engine_support_ext");
        r0.f("ifield", r3);
        r0.f("ifieldtwo", r4);
        i.M(r0);
    }

    private static void BO(GameInfo r3, int r4, boolean r5, int r6) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "game_load");
        r0.f("ifield", r4);
        r0.f("ifieldtwo", r5 ? 1 : 0);
        r0.f("ifieldthree", l.C0 ? 1 : 0);
        r0.f("ifieldfour", f ? 1 : 0);
        r0.f("ifieldfive", r6);
        r0.h("sfield", r3.gid);
        i.M(r0);
        if (f == false) goto L5;
        return;
    L5:
        if (r3.isUnityGame() == false) goto L9;
        f = true;
        return;
    }

    private void CO() {
        int r1 = 0;
    L13:
        e = move-exception;
        m.e("GameReportController", e);
        return;
    L4:
        if (d1.g("hasreportgameext", false) == true) goto L18;
        boolean r2 = this.mContext.getPackageManager().hasSystemFeature("android.hardware.opengles.aep");     // Catch: Exception -> L13
        ActivityManager r3 = (ActivityManager) this.mContext.getSystemService("activity");     // Catch: Exception -> L13
        if (r3 != null) goto L8;
    L11:
        AO(r2 ? 1 : 0, r1);     // Catch: Exception -> L13
        d1.u("hasreportgameext", true);     // Catch: Exception -> L13
        return;
    L8:
        if (r3.getDeviceConfigurationInfo().reqGlEsVersion < 196608) goto L10;
        r1 = 3;
        goto L11
    L10:
        r1 = 2;
        goto L11
    }

    private static void DO(j r8, String r9) {
        String r1 = "";
        if ((r8.getExtendValue("game_from", "") instanceof String) == false) goto L5;
        String r0 = (String) r8.getExtendValue("game_from", "");
    L7:
        if ((r8.getExtendValue("h5_detail", "") instanceof String) == false) goto L9;
        String r3 = (String) r8.getExtendValue("h5_detail", "");
    L11:
        if (p1.k(r0, GameContextDef$GameFrom.ACTIVITY_PAGE_GAME.getId()) == false) goto L15;
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", r9).p("game_open_source", r0).p("h5_detail", r3);
    L13:
        i.O(r10);
        return;
    L15:
        if (r8.getGameInfo() == null) goto L17;
        String r2 = r8.getGameInfo().getGid();
    L19:
        if (r8.getGameInfo() == null) goto L21;
        r1 = r8.getGameInfo().getModulerVer();
    L21:
        r10 = com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", r9).p("gid", r2).p("gid_ver", r1).p("room_id", r8.getPlayerSessionId()).p("game_open_source", r0);
        goto L13
    L17:
        r2 = "";
        goto L19
    L9:
        r3 = "";
        goto L11
    L5:
        r0 = "";
        goto L7
    }

    static /* synthetic */ long tO() {
        return d;
    }

    static /* synthetic */ long uO(long r0) {
        d = r0;
        return r0;
    }

    static /* synthetic */ long vO(a r2) {
        return r2.a;
    }

    static /* synthetic */ long wO(a r0, long r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ List xO() {
        return c;
    }

    static /* synthetic */ void yO(j r0, String r1) {
        DO(r0, r1);
    }

    static /* synthetic */ void zO(GameInfo r0, int r1, boolean r2, int r3) {
        BO(r0, r1, r2, r3);
    }
}
