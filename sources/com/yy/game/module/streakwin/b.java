package com.yy.game.module.streakwin;

import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.f;
import com.yy.game.module.streakwin.ui.StreakWinWindow;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.helper.GameResultHelper;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.gameresult.PKWinStreakPush;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b extends l implements com.yy.game.module.streakwin.a {
    private StreakWinWindow a;
    private PKWinStreakPush b;
    private InterfaceC0988b c;
    private GameResultBean d;
    private int f;
    private int g;
    com.yy.hiyo.voice.base.roomvoice.b h;
    com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> i;
    String j;

    class a implements Runnable {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ b b;

        a(b r1, AbstractWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            m.l("StreakWinController", "onWindowHidden_popWindow", new Object[0]);
            b.uO(this.b).p(false, b.tO(this.b));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.module.streakwin.b$b, reason: collision with other inner class name */
    public interface InterfaceC0988b {
        void a();
    }

    public b(com.yy.framework.core.m r1, InterfaceC0988b r2) {
        super(r1);
        this.c = r2;
        this.h = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
    }

    static /* synthetic */ StreakWinWindow tO(b r0) {
        return r0.a;
    }

    static /* synthetic */ f uO(b r0) {
        return r0.mWindowMgr;
    }

    private void vO(AbstractWindow r2) {
        StreakWinWindow r0 = this.a;
        if (r2 != r0) goto L6;
        u.W(new a(this, r0));
        return;
    }

    private static boolean xO(int r1) {
        if (r1 != 3) goto L5;
    L10:
        return true;
    L5:
        if (r1 == 5) goto L10;
        if ((r1 % 10) == 0) goto L10;
        return false;
    }

    @Override // com.yy.game.module.streakwin.a
    public int a2() {
        PKWinStreakPush r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.win_streak_count.intValue();
    }

    @Override // com.yy.game.module.streakwin.a
    public void c6(int r2, int r3) {
        sendMessage(com.yy.framework.core.d.MSG_SHARE_GAME_MASTER, r3, r2);
    }

    @Override // com.yy.game.module.streakwin.a
    public GameResultBean cD() {
        return this.d;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r1) {
        super.handleMessage(r1);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r1) {
        return null;
    }

    @Override // com.yy.game.module.streakwin.a
    public void ix() {
        InterfaceC0988b r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if (this.b != null) goto L8;
        return;
    L8:
        if (this.d == null) goto L12;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024413").p("function_id", "continue_click").p("gid", this.d.getGameID()).p("win_times", String.valueOf(this.b.win_streak_count.longValue() + 1)));
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r6) {
        super.onWindowAttach(r6);
        if (this.a == null) goto L24;
        UserInfoKS r7 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r7 != null) goto L7;
    L9:
        int r8 = this.f;
        if (r8 != 2) goto L15;
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        ArrayList r0 = new ArrayList();
        if (r9 == null) goto L14;
        r0.add(r9.getGameInfoByGid("yangyangdazuozhan_yn"));
        r0.add(r9.getGameInfoByGid("feidao_yn"));
        r0.add(r9.getGameInfoByGid("ludoduliyouxi_yn"));
    L14:
        this.a.Cc(3, r0);
    L21:
        if (p1.G(this.j) == false) goto L25;
        this.i = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(this.j, 1, null);
        return;
    L25:
        return;
    L15:
        if (r8 != 3) goto L17;
        this.a.Bc(this.g);
        goto L21
    L17:
        PKWinStreakPush r10 = this.b;
        if (r10 == null) goto L21;
        this.a.Mc(r10);
        goto L21
    L7:
        if (r7.ver <= 0) goto L9;
        this.a.Kc(r7);
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        this.a = null;
        if (this.i == null) goto L5;
        ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(this.i, 5);
        this.j = "";
    L5:
        unregisterFromMsgDispatcher();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowExitEvent(boolean r1) {
        InterfaceC0988b r2 = this.c;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r2) {
        super.onWindowHidden(r2);
        if (r2 != this.a) goto L6;
        vO(r2);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r5) {
        super.onWindowShown(r5);
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L9;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024413").p("function_id", "show").p("gid", this.d.getGameID()).p("win_times", String.valueOf(this.b.win_streak_count.longValue() + 1)));
        return;
    }

    @Override // com.yy.game.module.streakwin.a
    public void uv(int r2, boolean r3, int r4) {
        int r0 = com.yy.framework.core.d.MSG_SHARE_STREAK_WIN;
        Integer r5 = Integer.valueOf(r2);
        sendMessage(r0, r4, r3 ? 1 : 0, r5);
    }

    public void wO(GameResultBean r2, int r3) {
        if ((getCurrentWindow() instanceof StreakWinWindow) == false) goto L5;
        return;
    L5:
        this.f = r3;
        if (r2 != null) goto L8;
        return;
    L8:
        this.d = r2;
        this.j = r2.getSessionId();
        if (this.a != null) goto L11;
        e r4 = new e((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class));
        this.a = new StreakWinWindow(this.mContext, r4, this);
    L11:
        this.mWindowMgr.r(this.a, true);
    }

    public boolean yO(GameResultBean r6) {
        GameDataModel r0 = GameDataModel.instance;
        if (r0.getWinStreakData() != null) goto L5;
        return false;
    L5:
        PKWinStreakPush r1 = r0.getWinStreakData();
        this.b = r1;
        int r2 = (int) (r1.win_streak_count.longValue() + 1);
        if (r6 != null) goto L8;
    L13:
        return false;
    L8:
        if (GameResultHelper.imWin(r6) == false) goto L13;
        if (xO(r2) == false) goto L13;
        return true;
    }
}
