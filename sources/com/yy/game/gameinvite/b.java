package com.yy.game.gameinvite;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameProDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private Handler a;
    private InterfaceC0867b b;
    private List<GameInviteData> c;

    class a extends Handler {
        final /* synthetic */ b a;

        a(b r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            super.handleMessage(r4);
            if (r4.what == 0) goto L6;
            return;
        L6:
            if (b.a(this.a) <= 0) goto L9;
            b.b(this.a).removeMessages(0);
            b.b(this.a).sendEmptyMessageDelayed(0, 1000);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gameinvite.b$b, reason: collision with other inner class name */
    public interface InterfaceC0867b {
        void UA(GameInviteData r1);
    }

    public b() {
        this.a = new a(this, Looper.getMainLooper());
        this.c = new ArrayList();
    }

    static /* synthetic */ int a(b r0) {
        return r0.f();
    }

    static /* synthetic */ Handler b(b r0) {
        return r0.a;
    }

    private synchronized void d(GameInfo r17, long r18, long r20, String r22, int r23, long r24, int r26, boolean r27, String r28, int r29, int r30) {
        monitor-enter(this);
        if (r17 != null) goto L22;
    L20:
        monitor-exit(this);
        return;
    L22:
    L17:
        th = move-exception;
        throw th;
    L6:
        if (TextUtils.isEmpty(r22) == true) goto L20;
        if (r18 <= 0) goto L20;
        if (r20 <= 0) goto L12;
    L14:
        m.l("GameInviteListManager", "addGameInvite pkId=%s, gameId=%s", new Object[]{r22, r17.getGid()});     // Catch: Throwable -> L17
        GameInviteData r0 = new GameInviteData(r17, r18, r20, r22, r24, r23, r26, r29, r28, r30);     // Catch: Throwable -> L17
        r0.isGoldGame = r27;     // Catch: Throwable -> L17
        this.c.add(r0);     // Catch: Throwable -> L17
        this.a.removeMessages(0);     // Catch: Throwable -> L17
        this.a.sendEmptyMessageDelayed(0, 1000);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L12:
        if (p1.E(r28) == false) goto L14;
        goto L14
    }

    private synchronized int f() {
        monitor-enter(this);
        int r0 = this.c.size() - 1;     // Catch: Throwable -> L22
    L4:
        if (r0 < 0) goto L19;
        GameInviteData r2 = this.c.get(r0);     // Catch: Throwable -> L22
        int r3 = r2.mState;     // Catch: Throwable -> L22
        if (r3 == 2) goto L8;
        if (r3 != 1) goto L18;
        if ((((int) (System.currentTimeMillis() - r2.mInviteTime)) / 1000) <= 30) goto L18;
        GameInviteData r4 = this.c.remove(r0);     // Catch: Throwable -> L22
        m.l("GameInviteListManager", "checkTimeoutInvite STATE_SEND_INVITE", new Object[]{r4.mPkId});     // Catch: Throwable -> L22
        InterfaceC0867b r5 = this.b;     // Catch: Throwable -> L22
        if (r5 == null) goto L18;
    L11:
        r5.UA(r4);     // Catch: Throwable -> L22
    L18:
        r0 = r0 - 1;     // Catch: Throwable -> L22
        goto L4
    L8:
        if ((((int) (com.yy.hiyo.game.framework.utils.b.a() - r2.mInviteTime)) / 1000) <= 30) goto L18;
        r4 = this.c.remove(r0);     // Catch: Throwable -> L22
        m.l("GameInviteListManager", "checkTimeoutInvite STATE_RECEIVE_INVITE", new Object[]{r4.mPkId});     // Catch: Throwable -> L22
        r5 = this.b;     // Catch: Throwable -> L22
        if (r5 == null) goto L18;
    L19:
        int r1 = this.c.size();     // Catch: Throwable -> L22
        monitor-exit(this);
        return r1;
    L22:
        th = move-exception;
        throw th;
    }

    public synchronized void c(GameInfo r17, long r18, long r20, String r22, int r23, long r24, int r26, boolean r27, int r28) {
        monitor-enter(this);
        d(r17, r18, r20, r22, r23, r24, r26, r27, "", GameProDef.IM_PK_REQ, r28);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void e(GameInfo r17, long r18, String r20, int r21, long r22, int r24, boolean r25, String r26, int r27) {
        monitor-enter(this);
        d(r17, r18, 0, r20, r21, r22, r24, r25, r26, GameProDef.GROUP_PK_REQ, r27);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized ArrayList<GameInviteData> g(long r7, long r9) {
        monitor-enter(this);
        ArrayList<GameInviteData> r8 = h(r7, r9, 2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r8;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized ArrayList<GameInviteData> h(long r6, long r8, int r10) {
        monitor-enter(this);
        ArrayList<GameInviteData> r11 = new ArrayList();     // Catch: Throwable -> L18
        if (r6 > 0) goto L6;
    L16:
        monitor-exit(this);
        return r11;
    L6:
        if (r8 <= 0) goto L16;
        int r0 = 0;
    L9:
        if (r0 >= this.c.size()) goto L16;
        GameInviteData r1 = this.c.get(r0);     // Catch: Throwable -> L18
        if (r1.mSelfUid != r6) goto L15;
        if (r1.mTargetUid != r8) goto L15;
        r11.add(r1);     // Catch: Throwable -> L18
    L15:
        r0 = r0 + 1;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized boolean i(String r4) {
        monitor-enter(this);
        boolean r1 = false;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        int r0 = 0;
    L7:
        if (r0 >= this.c.size()) goto L12;
        if (r4.equals(this.c.get(r0).mPkId) == true) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        r1 = true;
    L12:
        monitor-exit(this);
        return r1;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized void j(String r4) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        int r0 = 0;
    L9:
        if (r0 >= this.c.size()) goto L15;
        GameInviteData r1 = this.c.get(r0);     // Catch: Throwable -> L17
        if (r4.equals(r1.mPkId) == true) goto L12;
        r0 = r0 + 1;
        goto L9
    L12:
        this.c.remove(r1);     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
    }

    public void k(InterfaceC0867b r1) {
        this.b = r1;
    }
}
