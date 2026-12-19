package com.yy.hiyo.user.profile.leaderboard;

import android.os.Bundle;
import android.os.Message;
import com.hiyo.grace.g;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.callback.n;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.f;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.profile.leaderboard.bean.NewGameHistoryBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends k implements com.yy.hiyo.user.profile.leaderboard.a {
    private LeaderboardWindow a;
    private NewLeaderboardWindow b;
    private List<GameHistoryBean> c;

    class a implements n {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.n
        public void b(List<GameHistoryBean> r1, int r2) {
            if (e0.i() == false) goto L5;
            Collections.reverse(r1);
        L5:
            c.uO(this.a, r1);
            if (c.vO(this.a) == null) goto L9;
            c.vO(this.a).setWindowAdapter(c.tO(this.a));
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(g r2, Exception r3, int r4) {
            m.c("getGameHistory", "onError e=%s", r3, new Object[0]);
        }
    }

    public c(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ List tO(c r0) {
        return r0.c;
    }

    static /* synthetic */ List uO(c r0, List r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ LeaderboardWindow vO(c r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r7) {
        super.handleMessage(r7);
        int r0 = r7.what;
        if (r0 != e.p) goto L21;
        LeaderboardWindow r1 = this.a;
        if (r1 == null) goto L7;
        this.mWindowMgr.p(false, r1);
    L7:
        List r2 = new ArrayList();
        Object r3 = r7.obj;
        if ((r3 instanceof List) == false) goto L10;
        r2 = (List) r3;
        this.c = r2;
    L10:
        LeaderboardWindow r4 = new LeaderboardWindow(this.mContext, this);
        this.a = r4;
        r4.setWindowAdapter(this.c);
        if ((r7.obj instanceof Bundle) == true) goto L13;
    L18:
        f r8 = this.mWindowMgr;
        AbstractWindow r5 = this.a;
    L19:
        r8.r(r5, true);
        return;
    L13:
        if (r2.isEmpty() == false) goto L18;
        long r6 = ((Bundle) r7.obj).getLong("uid");
        if (r6 == 0) goto L17;
        wO(r6);
        goto L18
    L17:
        m.d("LeaczderboardWindowController", "uid is 0", new Object[0]);
        goto L18
    L21:
        if (r0 != e.q) goto L24;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    L24:
        if (r0 != e.x) goto L32;
        NewLeaderboardWindow r9 = this.b;
        if (r9 == null) goto L28;
        this.mWindowMgr.p(false, r9);
    L28:
        Object r10 = r7.obj;
        if ((r10 instanceof NewGameHistoryBean) == false) goto L37;
        NewLeaderboardWindow r11 = new NewLeaderboardWindow(this.mContext, this);
        this.b = r11;
        r11.setWindowAdapter((NewGameHistoryBean) r10);
        r8 = this.mWindowMgr;
        r5 = this.b;
        goto L19
    L37:
        return;
    L32:
        if (r0 != e.y) goto L38;
        this.mWindowMgr.p(true, this.b);
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.user.profile.leaderboard.a
    public void onBack() {
        sendMessage(e.q);
        sendMessage(e.y);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (this.a != r3) goto L6;
        this.a = null;
    L6:
        if (this.b != r3) goto L9;
        this.b = null;
        return;
    }

    public void wO(long r4) {
        m.l("LeaderboardWindowController", "start to get game history", new Object[0]);
        ((g0) getServiceManager().U(g0.class)).yx(r4, new a(this));
    }
}
