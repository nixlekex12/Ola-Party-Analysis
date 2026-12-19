package com.yy.hiyo.game.framework.engine.cocos;

import android.app.Activity;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import com.hiyo.gamebase.log.ILogger;
import com.hiyo.grace.Grace;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.appbase.unifyconfig.config.q4;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r1;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public class e implements com.yy.hiyo.game.framework.engine.e {
    private static volatile boolean E;
    private static com.yy.hiyo.game.framework.engine.h F;
    private static volatile boolean G;
    private static volatile boolean H;
    private final com.hiyo.gamebase.launcher.a.InterfaceC0482a A;
    private final com.hiyo.gamebase.launcher.a.b B;
    private final IGameMessageInterface C;
    private final IGameDownloadInterface D;
    private String a;
    private com.hiyo.gamebase.launcher.a b;
    private Activity c;
    private com.yy.hiyo.game.framework.engine.g d;
    private View e;
    private View f;
    private ViewGroup g;
    private boolean h;
    private int i;
    private boolean j;
    private volatile Grace k;
    private final Object l;
    private boolean m;
    private boolean n;
    private final Object o;
    private boolean p;
    private com.yy.hiyo.game.framework.engine.a q;
    private final com.yy.hiyo.game.service.bean.c r;
    private final Set<IGameMessageInterface.IGameMessageNotify> s;
    private final HashMap<Integer, com.yy.hiyo.game.framework.net.c> t;
    private boolean u;
    private final Set<String> v;
    private Runnable w;
    private final View.OnLayoutChangeListener x;
    private final com.hiyo.gamebase.launcher.a.d y;
    private final com.hiyo.gamebase.launcher.a.c z;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.C(this.a) == true) goto L5;
            return;
        L5:
            long r9 = SystemClock.uptimeMillis();
            float r0 = (a1.f().m() / 10) * (((int) (System.currentTimeMillis() % 9)) + 1);
            float r11 = (a1.f().e() / 5) * (((int) (System.currentTimeMillis() % 5)) + 1);
            MotionEvent r12 = MotionEvent.obtain(r9, r9, 0, r0, r11, 0);
            Random r1 = new Random();
            if (r1.nextBoolean() == false) goto L8;
            float r2 = ((r1.nextFloat() * 200.0f) + r0) - 100.0f;
            float r3 = ((r1.nextFloat() * 200.0f) + r11) - 100.0f;
        L10:
            if (r2 == 0.0f) goto L12;
        L14:
            r11 = r3;
            r0 = r2;
        L15:
            float r6 = r0;
            float r7 = r11;
            MotionEvent r14 = MotionEvent.obtain(r9, r9, 1, r6, r7, 0);
            MotionEvent r4 = MotionEvent.obtain(r9, r9, 2, r6, r7, 0);
            if (e.B(this.a) == null) goto L23;
            e.B(this.a).onTouchEvent(r12);
            if (r0 != 0.0f) goto L20;
        L22:
            e.B(this.a).onTouchEvent(r14);
            goto L23
        L20:
            if (r11 == 0.0f) goto L22;
            e.B(this.a).onTouchEvent(r4);
        L23:
            r12.recycle();
            r4.recycle();
            r14.recycle();
            e.J(this.a);
            return;
        L12:
            if (r3 != 0.0f) goto L14;
        L8:
            r3 = 0.0f;
            r2 = 0.0f;
            goto L10
        }
    }

    class b implements View.OnLayoutChangeListener {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            e.f(this.a);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            e.f(this.a);
            if (e.g(this.a) != null) goto L6;
            e.i(this.a, new com.yy.hiyo.game.framework.engine.cocos.d(this));
            u.X(e.g(this.a), 1000);
            return;
        }
    }

    class c implements com.hiyo.gamebase.launcher.a.d {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0, int r1, String r2) {
            r0.b(r1, r2);
        }

        private /* synthetic */ void b(int r2, String r3) {
            if (e.G(this.a) == null) goto L6;
            e.G(this.a).H1(r2, r3);
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.d
        public void onStartRuntimeFailure(final int r5, final String r6) {
            m.d(e.t(this.a), "onStartRuntimeFailure %s, errorCode: %d, message: %s", new Object[]{e.E(this.a), Integer.valueOf(r5), r6});
            e.I(this.a, r5, r6);
            if (e.G(this.a) == null) goto L5;
            GameReportV1.Companion.reportRuntime(e.G(this.a).r().getGameInfo().gid, String.valueOf(r5));
        L5:
            u.W(new com.yy.hiyo.game.framework.engine.cocos.f(this, r5, r6));
        }

        @Override // com.hiyo.gamebase.launcher.a.d
        public void onStartRuntimeSuccess() {
            m.l(e.t(this.a), "onRuntimeReady " + e.E(this.a), new Object[0]);
            e.F(this.a);
            if (e.G(this.a) == null) goto L6;
            GameReportV1.Companion.reportRuntime(e.G(this.a).r().getGameInfo().gid, "0");
            e.G(this.a).o();
            return;
        }
    }

    class d implements com.hiyo.gamebase.launcher.a.c {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d r0, int r1, String r2) {
            r0.d(r1, r2);
        }

        public static /* synthetic */ void b(d r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            if (e.G(this.a) == null) goto L6;
            e.G(this.a).onGameReady();
            return;
        }

        private /* synthetic */ void d(int r2, String r3) {
            if (e.G(this.a) == null) goto L6;
            e.G(this.a).J2(r2, r3);
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.c
        public void onGameReady() {
            m.l(e.t(this.a), "onGameReady " + e.E(this.a), new Object[0]);
            if (e.G(this.a) == null) goto L6;
            u.W(new com.yy.hiyo.game.framework.engine.cocos.g(this));
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.c
        public void onStartGameFailure(final int r5, final String r6) {
            m.d(e.t(this.a), "onStartGameFailure %s, errorCode: %d, message: %s", new Object[]{e.E(this.a), Integer.valueOf(r5), r6});
            e.I(this.a, r5, r6);
            u.W(new com.yy.hiyo.game.framework.engine.cocos.h(this, r5, r6));
        }

        @Override // com.hiyo.gamebase.launcher.a.c
        public void onStartGameSuccess() {
            m.l(e.t(this.a), "onStartGameSuccess " + e.E(this.a), new Object[0]);
            if (e.G(this.a) == null) goto L5;
            e.G(this.a).onStartGameSuccess();
        L5:
            e.J(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.engine.cocos.e$e, reason: collision with other inner class name */
    class C1831e implements com.hiyo.gamebase.launcher.a.InterfaceC0482a {
        final /* synthetic */ e a;

        C1831e(e r1) {
            this.a = r1;
        }

        @Override // com.hiyo.gamebase.launcher.a.InterfaceC0482a
        public void onExitGameFailure(int r5, String r6) {
            m.d(e.t(this.a), "onExitGameFailure %s, errorCode: %d, message: %s", new Object[]{e.E(this.a), Integer.valueOf(r5), r6});
            e.I(this.a, r5, r6);
            e.K(this.a);
            if (e.G(this.a) == null) goto L5;
            e.G(this.a).onExitGameFailure(r5, r6);
            e.H(this.a, null);
        L5:
            e.L(this.a).clear();
        }

        @Override // com.hiyo.gamebase.launcher.a.InterfaceC0482a
        public void onExitGameSuccess() {
            m.l(e.t(this.a), "onExitGameSuccess " + e.E(this.a), new Object[0]);
            e.K(this.a);
            if (e.G(this.a) == null) goto L5;
            e.G(this.a).onExitGameSuccess();
            e.H(this.a, null);
        L5:
            e.L(this.a).clear();
        }
    }

    class f implements Runnable {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l(e.t(this.a), "cleanupAllNetworkConnections", new Object[0]);
            e.h(this.a);
            e.j(this.a);
        }
    }

    class g implements com.hiyo.gamebase.launcher.a.b {
        final /* synthetic */ e a;

        class a implements com.yy.hiyo.game.framework.net.d {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ g d;

            a(g r1, int r2, String r3, long r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // com.yy.hiyo.game.framework.net.d
            public void a(String r3) {
                if (e.s(this.d.a) == null) goto L6;
                e.s(this.d.a).notifyWebSocketOnStringMessage(r3, this.a);
                return;
            }

            @Override // com.yy.hiyo.game.framework.net.d
            public void b(String r7, com.yy.hiyo.game.framework.net.a r8) {
                m.l(e.t(this.d.a), "onWebSocketOpen: %d, selectedProtocol: %s", new Object[]{Integer.valueOf(this.a), r7});
                e.q(this.d.a).b(this.b);
                if (e.s(this.d.a) == null) goto L5;
                e.s(this.d.a).notifyWebSocketOnOpen(r7, this.a);
            L5:
                e.u(this.d.a, this.b, "ws", "0", this.c);
            }

            @Override // com.yy.hiyo.game.framework.net.d
            public void c(String r7, Throwable r8, int r9) {
                m.l(e.t(this.d.a), "onWebSocketError: %d, errorInfo: %s", new Object[]{Integer.valueOf(this.a), r7});
                if (e.s(this.d.a) == null) goto L6;
                e.s(this.d.a).notifyWebSocketOnError(r7, this.a);
            L6:
                if (e.v(this.d.a) == true) goto L9;
                e.u(this.d.a, this.b, "ws", "-1", this.c);
                return;
            }

            @Override // com.yy.hiyo.game.framework.net.d
            public void d(String r6, int r7) {
                if (e.s(this.d.a) == null) goto L5;
                e.s(this.d.a).notifyWebSocketOnClose(r6, this.a);
            L5:
                HashMap r8 = e.p(this.d.a);
                monitor-enter(r8);
                com.yy.hiyo.game.framework.net.c r0 = (com.yy.hiyo.game.framework.net.c) e.p(this.d.a).get(Integer.valueOf(this.a));     // Catch: Throwable -> L13
                if (r0 == null) goto L10;
                r0.b();     // Catch: Throwable -> L13
            L10:
                e.p(this.d.a).remove(Integer.valueOf(this.a));     // Catch: Throwable -> L13
                m.l(e.t(this.d.a), "onWebSocketClose: %d, reason: %s, mWebSocketMap size: %d", new Object[]{Integer.valueOf(this.a), r6, Integer.valueOf(e.p(this.d.a).size())});     // Catch: Throwable -> L13
                monitor-exit(r8);     // Catch: Throwable -> L13
                return;
            L13:
                th = move-exception;
                throw th;
            }

            @Override // com.yy.hiyo.game.framework.net.d
            public void e(byte[] r3) {
                if (e.s(this.d.a) == null) goto L6;
                e.s(this.d.a).notifyWebSocketOnBinaryMessage(r3, this.a);
                return;
            }
        }

        g(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(g r0, int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8, String r9) {
            r0.c(r1, r2, r3, r4, r5, r6, r7, r8, r9);
        }

        public static /* synthetic */ void b(g r0, String r1, String r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void c(int r13, String r14, byte[] r15, String r16, int r17, int r18, int r19, int r20, String r21) {
            com.yy.hiyo.game.framework.net.http.a.b(r13, r14, r15, r16, r17, r18, r19, r20, e.s(this.a), r21);
        }

        private /* synthetic */ void d(String r3, String r4) {
        L14:
            e = move-exception;
            m.e(e.t(this.a), e);
            return;
        L4:
            if (p1.E(r3) == true) goto L19;
            Map<String, String> r5 = (Map) com.yy.base.utils.json.a.j(r3, Map.class);     // Catch: Exception -> L14
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d(r4);     // Catch: Exception -> L14
            r6.q(r5);     // Catch: Exception -> L14
            r6.p("gid", com.yy.hiyo.game.framework.msg.gamemsgproxy.a.f);     // Catch: Exception -> L14
            if (e.G(this.a) == null) goto L8;
            com.yy.hiyo.game.service.bean.j r7 = e.G(this.a).r();     // Catch: Exception -> L14
            r6.p("gid", r7.getGameInfo().gid);     // Catch: Exception -> L14
            r6.p("roomid", r7.getPlayerSessionId());     // Catch: Exception -> L14
        L8:
            r6.p("deviceLevel", String.valueOf(com.yy.base.g.e));     // Catch: Exception -> L14
            if (e.A(this.a) == false) goto L11;
            String r0 = "2";
        L12:
            r6.p("game_process", r0);     // Catch: Exception -> L14
            m.l(e.t(this.a), com.yy.base.utils.json.a.o(r6.i()), new Object[0]);     // Catch: Exception -> L14
            com.yy.yylite.commonbase.hiido.i.O(r6);     // Catch: Exception -> L14
            return;
        L11:
            r0 = "1";
            goto L12
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onExitGameError(int r6) {
            m.d(e.t(this.a), "on exit exception: %d, game: %s", new Object[]{Integer.valueOf(r6), e.E(this.a)});
            Object r7 = e.w(this.a);
            monitor-enter(r7);
            e.y(this.a, false);     // Catch: Throwable -> L11
            monitor-exit(r7);     // Catch: Throwable -> L11
            e.K(this.a);
            if (e.G(this.a) == null) goto L9;
            e.G(this.a).M0();
            e.H(this.a, null);
        L9:
            e.L(this.a).clear();
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onHttpConnectionAbort(int r2) {
            if (e.z(this.a) == null) goto L6;
            e.z(this.a).h(Integer.valueOf(r2));
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onHttpConnectionSend(final int r15, final String r16, final byte[] r17, final String r18, final int r19, final int r20, final int r21, final int r22) {
            Object r1 = e.w(this.a);
            monitor-enter(r1);
        L17:
            th = move-exception;
            throw th;
        L5:
            if (e.x(this.a) == true) goto L8;
            monitor-exit(r1);     // Catch: Throwable -> L17
            return;
        L8:
            monitor-exit(r1);     // Catch: Throwable -> L17
            String r0 = null;
            if (e.G(this.a) == null) goto L13;
            r0 = e.G(this.a).r().getGameInfo().gid;
        L13:
            if (ThreadProxyConfig.h().f() == false) goto L15;
            final String r11 = r0;
            u.q(new com.yy.hiyo.game.framework.engine.cocos.i(this, r15, r16, r17, r18, r19, r20, r21, r22, r11));
            return;
        L15:
            com.yy.hiyo.game.framework.net.http.a.b(r15, r16, r17, r18, r19, r20, r21, r22, e.s(this.a), r0);
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onNotifyNetProxySendData(String r3, byte[] r4, byte[] r5) {
            HashMap r0 = new HashMap();
            r0.put("context", r3);
            r0.put("header", r4);
            r0.put("body", r5);
            boolean r6 = com.yy.base.g.a;
            Iterator r7 = e.L(this.a).iterator();
        L4:
            if (r7.hasNext() == false) goto L6;
            ((IGameMessageInterface.IGameMessageNotify) r7.next()).onReceiveMessage("gameSendData", r0, com.yy.hiyo.game.framework.msg.gamemsgproxy.i.a);
            goto L4
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public boolean onPreHandleTouchEvent(MotionEvent r2) {
            if (e.G(this.a) != null) goto L5;
            return true;
        L5:
            return e.G(this.a).onPreHandleTouchEvent(r2);
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onReceiveMessage(String r3, Map<String, ?> r4, int r5) {
            boolean r0 = com.yy.base.g.a;
            Iterator r1 = e.L(this.a).iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((IGameMessageInterface.IGameMessageNotify) r1.next()).onReceiveMessage(r3, r4, r5);
            goto L4
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public Object onReceiveMessageSync(String r3, Map<String, ?> r4, int r5) {
            Iterator r0 = e.L(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            IGameMessageInterface.IGameMessageNotify r1 = (IGameMessageInterface.IGameMessageNotify) r0.next();
            if (r1 == null) goto L4;
            return r1.onReceiveMessageSync(r3, r4, r5);
        L9:
            return "";
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onReportException(int r8, String r9, String r10, String r11, String r12) {
            if (e.k(this.a).contains(r10) == true) goto L8;
            m.d(e.t(this.a), "onReportScriptException location:" + r9 + ", message:" + r10 + ", stack:" + r11, new Object[0]);
            e.k(this.a).add(r10);
            if (e.G(this.a) == null) goto L9;
            e.G(this.a).R0(r8, r9, r10, r11, r12);
            return;
        L9:
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onSetCrashExtensionField(String r3) {
            if (p1.E(r3) == false) goto L6;
            return;
        L6:
            if (r3.length() <= 500) goto L8;
            r3 = r3.substring(0, 500);
        L8:
            CrashSdk.INSTANCE.addExtend("cocosCrashInfo", r3);
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onStatisticEvent(final String r5, final String r6) {
            m.l(e.t(this.a), "sendHiddoEventToApp  event=%s jsonData=%s", new Object[]{r5, r6});
            if (e.l(this.a) != null) goto L6;
            m.d(e.t(this.a), "sendHiddoEventToApp  mEngineConfig is null", new Object[0]);
            return;
        L6:
            u.y(new com.yy.hiyo.game.framework.engine.cocos.j(this, r6, r5));
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onTryDownloadFile(String r6, int r7) {
            String r0 = e.t(this.a);
            Object[] r1 = new Object[3];
            boolean r2 = false;
            r1[0] = r6;
            r1[1] = Integer.valueOf(r7);
            if (e.G(this.a) != null) goto L5;
            r2 = true;
        L5:
            r1[2] = Boolean.valueOf(r2);
            m.b(r0, "onTryDownloadFile url: %s, tag: %d, iGameViewCallback == null: %b", r1);
            if (e.G(this.a) == null) goto L9;
            e.G(this.a).onTryDownloadFile(r6, r7);
            return;
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onWebSocketRequestClose(int r6) {
            m.l(e.t(this.a), "onWebSocketRequestClose: %d", new Object[]{Integer.valueOf(r6)});
            HashMap r0 = e.p(this.a);
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (e.p(this.a).containsKey(Integer.valueOf(r6)) == false) goto L7;
            ((com.yy.hiyo.game.framework.net.c) e.p(this.a).get(Integer.valueOf(r6))).close();     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onWebSocketRequestOpen(String r16, String r17, int r18) {
            com.yy.hiyo.game.framework.engine.g r0 = e.G(this.a);
            if (r0 == null) goto L26;
            int r1 = !e.l(this.a).g() ? 1 : 0;
            if (e.m(this.a) == false) goto L7;
            Grace r3 = e.n(this.a);
        L8:
            String r4 = "direct";
            if (r1 == 0) goto L11;
            r4 = "proxy";
        L11:
            com.yy.hiyo.game.service.bean.j r2 = r0.r();
            String r5 = r2.getPlayerSessionId();
            String r8 = r2.getGameInfo().gid;
            if (r5 != null) goto L14;
            r5 = "";
        L14:
            com.yy.hiyo.game.framework.net.b r9 = new com.yy.hiyo.game.framework.net.b(new com.yy.hiyo.game.framework.net.moitor.a(r8, r4, r5), com.yy.hiyo.game.framework.net.e.a(r1, r3, e.m(this.a)));
            HashMap r6 = e.p(this.a);
            monitor-enter(r6);
            e.p(this.a).put(Integer.valueOf(r18), r9);     // Catch: Throwable -> L23
            String r7 = e.t(this.a);     // Catch: Throwable -> L23
            Object[] r10 = new Object[4];     // Catch: Throwable -> L23
            r10[0] = Integer.valueOf(r18);     // Catch: Throwable -> L23
            r10[1] = r17;     // Catch: Throwable -> L23
            r10[2] = Integer.valueOf(e.p(this.a).size());     // Catch: Throwable -> L23
            if (r1 == 0) goto L19;
            String r11 = "true";
        L20:
            r10[3] = r11;     // Catch: Throwable -> L23
            m.l(r7, "onWebSocketRequestOpen: %d, protocols: %s, mWebSocketMap size: %d, useWebsocketProxy: %s", r10);     // Catch: Throwable -> L23
            monitor-exit(r6);     // Catch: Throwable -> L23
            r9.c(r16, r17, new a(this, r18, r16, System.currentTimeMillis()), r2.getPlayerSessionId(), r2.getGameInfo().gid);
            return;
        L19:
            r11 = "false";
        L23:
            th = move-exception;
            throw th;
        L7:
            r3 = e.o(this.a);
            goto L8
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onWebSocketRequestSendBinary(byte[] r4, int r5) {
            HashMap r0 = e.p(this.a);
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (e.p(this.a).containsKey(Integer.valueOf(r5)) == false) goto L7;
            ((com.yy.hiyo.game.framework.net.c) e.p(this.a).get(Integer.valueOf(r5))).a(r4);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }

        @Override // com.hiyo.gamebase.launcher.a.b
        public void onWebSocketRequestSendString(String r4, int r5) {
            HashMap r0 = e.p(this.a);
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (e.p(this.a).containsKey(Integer.valueOf(r5)) == false) goto L7;
            ((com.yy.hiyo.game.framework.net.c) e.p(this.a).get(Integer.valueOf(r5))).d(r4);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }
    }

    class h implements IGameMessageInterface {
        final /* synthetic */ e a;

        h(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public int getLogMinLevel() {
            if (com.yy.base.utils.g.d() == false) goto L7;
            return m.j();
        L7:
            return m.h();
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public void registerGameMessageNotify(IGameMessageInterface.IGameMessageNotify r2) {
            e.L(this.a).add(r2);
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public void sendMessage(String r3, Map<String, Object> r4, int r5) {
            com.hiyo.gamebase.launcher.a r0 = e.s(this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r3.equals("appReceiveData") == false) goto L19;
            r0.notifyReceiveDataFromNetProxy((String) r4.get("context"), (byte[]) r4.get("header"), (byte[]) r4.get("body"));
            return;
        L19:
            r0.sendMessage(r3, r4, r5);     // Catch: Throwable -> L9 NullPointerException -> L14
        L25:
            return;
        L14:
            e = move-exception;
            m.e(e.t(this.a), e);
            if (com.yy.base.g.f == false) goto L24;
            r1.c(e);
            return;
        L24:
            return;
        L9:
            th = move-exception;
            if (com.yy.base.utils.g.e() == true) goto L13;
            m.e(e.t(this.a), th);
            return;
        L13:
            throw th;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public void sendMessageToGameProcess(String r2, Message r3) {
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public Object sendMessageToGameProcessSync(String r2, Message r3) {
            if (e.s(this.a) != null) goto L5;
            return null;
        L5:
            return e.s(this.a).b(r2, r3);
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface
        public void unRegisterGameMessageNotify(IGameMessageInterface.IGameMessageNotify r2) {
            e.L(this.a).remove(r2);
        }
    }

    class i implements IGameDownloadInterface {
        final /* synthetic */ e a;

        i(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameDownloadInterface
        public void fileNotInManifest(int r2) {
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).notifyNotDownloadFileRequest(r2);
            return;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameDownloadInterface
        public void onGetFileFail(@NotNull String r1, int r2, int r3, @Nullable String r4) {
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).notifyDownloadFileFailure(r2);
            return;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameDownloadInterface
        public void onGetFileSuccess(@NotNull String r1, @NotNull String r2, int r3, boolean r4) {
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).notifyDownloadFileSuccess(r2, true, r3);
            return;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameDownloadInterface
        public void onProgress(String r7, int r8, int r9, byte[] r10, int r11) {
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).e(r8, r9, r10, r11);
            return;
        }
    }

    private static class j implements ILogger {
        private j() {
        }

        /* synthetic */ j(b r1) {
            this();
        }

        @Override // com.hiyo.gamebase.log.ILogger
        public void onMessage(int r3, String r4, String r5) {
            if (r3 != 3) goto L5;
            com.yy.hiyo.game.framework.k.a(r4, r5, new Object[0]);
        L15:
            if (r5 == null) goto L18;
            RemoteGameDebugService.k.g(r5);
        L18:
            if (e.D() == null) goto L21;
            e.D().a(r3, r5);
            return;
        L21:
            return;
        L5:
            if (r3 != 4) goto L7;
            com.yy.hiyo.game.framework.k.h(r4, r5, new Object[0]);
            goto L15
        L7:
            if (r3 != 5) goto L9;
            com.yy.hiyo.game.framework.k.i(r4, r5, new Object[0]);
            goto L15
        L9:
            if (r3 != 6) goto L15;
            com.yy.hiyo.game.framework.k.b(r4, r5);
            goto L15
        }

        @Override // com.hiyo.gamebase.log.ILogger
        public void onMessage(int r4, String r5, String r6, Throwable r7) {
            if (r4 != 6) goto L5;
            m.c(r5, r6, r7, new Object[0]);
        L6:
            RemoteGameDebugService.k.g(r6);
            if (e.D() == null) goto L10;
            e.D().a(r4, r6);
            return;
        L10:
            return;
        L5:
            m.l("cocosLua", "日志接口使用，抛出异常必须使用error级别日志", new Object[0]);
            m.l(r5, r6, new Object[0]);
            goto L6
        }
    }

    static {
    }

    public e(Activity r7, com.yy.hiyo.game.service.bean.a r8) {
        this.a = "CocosGameView_";
        boolean r0 = true;
        this.h = true;
        this.i = 500;
        this.j = true;
        this.l = new Object();
        this.m = false;
        this.n = true;
        this.o = new Object();
        this.p = true;
        this.q = new com.yy.hiyo.game.framework.engine.a();
        this.r = new com.yy.hiyo.game.service.bean.c();
        this.s = new HashSet();
        this.t = new HashMap(1);
        this.u = false;
        this.v = new HashSet();
        this.x = new b(this);
        this.y = new c(this);
        this.z = new d(this);
        this.A = new C1831e(this);
        g r2 = new g(this);
        this.B = r2;
        this.C = new h(this);
        this.D = new i(this);
        this.a += System.currentTimeMillis();
        if (com.yy.base.g.f == true) goto L5;
    L7:
        this.p = d1.g("game_ws_use_same_client", true);
        this.c = r7;
        if (r8.getEngineProcessType() == 2) goto L11;
        r0 = false;
    L11:
        this.u = r0;
        com.hiyo.engine.game.b r9 = new com.hiyo.engine.game.b(this.u);
        this.b = r9;
        r9.f(r2);
        return;
    L5:
        if (F != null) goto L7;
        F = new com.yy.hiyo.game.framework.engine.h();
        goto L7
    }

    static /* synthetic */ boolean A(e r0) {
        return r0.u;
    }

    static /* synthetic */ View B(e r0) {
        return r0.f;
    }

    static /* synthetic */ boolean C(e r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.engine.h D() {
        return F;
    }

    static /* synthetic */ String E(e r0) {
        return r0.T();
    }

    static /* synthetic */ void F(e r0) {
        r0.b0();
    }

    static /* synthetic */ com.yy.hiyo.game.framework.engine.g G(e r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.engine.g H(e r0, com.yy.hiyo.game.framework.engine.g r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void I(e r0, int r1, String r2) {
        r0.N(r1, r2);
    }

    static /* synthetic */ void J(e r0) {
        r0.M();
    }

    static /* synthetic */ void K(e r0) {
        r0.P();
    }

    static /* synthetic */ Set L(e r0) {
        return r0.s;
    }

    private void M() {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (this.q.d() == 10) goto L17;
        boolean r0 = d1.g("gameautofirstpage", false);
        this.h = r0;
        if (r0 == false) goto L10;
        int r1 = d1.l("gameautotouchtime", 400);
    L11:
        this.i = r1;
        if (this.i >= 50) goto L14;
        this.i = 50;
    L14:
        u.X(new a(this), this.i);
        return;
    L10:
        this.h = d1.g("gameautoopen", false);
        r1 = d1.k("gameautotouchtime");
        goto L11
    }

    private void N(int r2, String r3) {
        if (r2 == 50) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.e() == true) goto L12;
        if (com.yy.base.utils.g.e() == false) goto L12;
        throw new RuntimeException(r3);
    L12:
        if (com.yy.base.env.a.e() == true) goto L14;
        return;
    L14:
        if (com.yy.base.g.f == false) goto L19;
        ToastUtils.n(com.yy.base.g.b, "unity 引擎被移除");
        return;
    }

    private void O() {
        if (this.k == null) goto L6;
        R(this.k);
        return;
    }

    private synchronized void P() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.m == true) goto L6;
        u.q(new f(this));     // Catch: Throwable -> L8
        this.m = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private void Q() {
        HashMap<Integer, com.yy.hiyo.game.framework.net.c> r0 = this.t;
        monitor-enter(r0);
        m.l(this.a, "cleanupAllWebSockets, size: %d", new Object[]{Integer.valueOf(this.t.size())});     // Catch: Throwable -> L15
        if (this.t.isEmpty() == true) goto L13;
        Iterator<com.yy.hiyo.game.framework.net.c> r1 = this.t.values().iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.game.framework.net.c r2 = r1.next();     // Catch: Throwable -> L15
        if (r2 == null) goto L8;
        r2.close();     // Catch: Throwable -> L15
        r2.b();     // Catch: Throwable -> L15
        goto L8
    L12:
        this.t.clear();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private static void R(Grace r4) {
        if (r4 != null) goto L10;
        return;
    L10:
        m.l("CocosGameView", "cleanupOkHttpClient", new Object[0]);     // Catch: Exception -> L7
        r4.i(null);     // Catch: Exception -> L7
        r4.h(null);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.d("CocosGameView", "cleanupOkHttpClient failed, message: %s", new Object[]{e.getMessage()});
    }

    private Grace S() {
        return com.yy.base.okhttp.g.r().R().i(V(), 300000).v(0).f();
    }

    private String T() {
        com.yy.hiyo.game.framework.engine.a r0 = this.q;
        if (r0 != null) goto L5;
        return "unknown";
    L5:
        return r0.e();
    }

    private Grace U() {
        if (this.k != null) goto L15;
        Object r0 = this.l;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.k != null) goto L9;
        this.k = S();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return this.k;
    }

    private int V() {
        if (this.p == false) goto L5;
        return 5;
    L5:
        return 2;
    }

    private String W(String r3) {
        return "ly_" + r3 + "/" + com.yy.hiyo.game.framework.msg.gamemsgproxy.a.f;
    }

    private static boolean X() {
        if (H == false) goto L10;
        return true;
    L10:
        String r0 = com.yy.base.g.b.getPackageManager().getApplicationInfo(com.yy.base.g.b.getPackageName(), TJ.FLAG_FORCESSE3).metaData.getString("android.app.lib_name");     // Catch: Exception -> L7
        com.yy.hiyo.aab.h.a.b(r0);     // Catch: Exception -> L7
        H = true;     // Catch: Exception -> L7
        return true;
    L7:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    private /* synthetic */ void Y() {
        this.q = com.yy.hiyo.game.framework.engine.b.l(this.d.r(), this.d.a(), this.c, this.q);
    }

    private /* synthetic */ void Z(ViewGroup r1) {
        h0(r1);
    }

    public static /* synthetic */ void a(e r0, ViewGroup r1) {
        r0.a0(r1);
    }

    private /* synthetic */ void a0(final ViewGroup r3) {
        if (this.c != null) goto L6;
        this.d.H1(-1005, "onCreate activity == null");
        return;
    L6:
        u.t(new com.yy.hiyo.game.framework.engine.cocos.b(this), new com.yy.hiyo.game.framework.engine.cocos.c(this, r3));
    }

    private void b0() {
        if (this.q.c().equals("jsEngine") == false) goto L5;
    L6:
        String r0 = "";
        if (com.yy.base.g.f == true) goto L11;
        if (com.yy.base.utils.g.d() == true) goto L11;
    L14:
        if (this.q.b() != 9) goto L16;
        r0 = r0 + e0();
    L16:
        this.b.evalString(r0);
        return;
    L11:
        if (d1.g("key_game_fps_debug", false) == false) goto L14;
        r0 = "yyrt.openDebugView();\n";
        goto L14
    L5:
        if (this.q.c().equals("js_ar") == true) goto L6;
    }

    private static void c0(String r0, boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        if ("unityEngine".equals(r0) == false) goto L7;
        return;
    L7:
        X();
        if ("js_ar".equals(r0) == true) goto L12;
        if ("jsEngine".equals(r0) == true) goto L12;
        return;
    L12:
        if (G == false) goto L14;
        return;
    L14:
        com.hiyo.engine.game.a.d(com.yy.base.g.b.getAssets());
        G = true;
    }

    public static /* synthetic */ void d(e r0) {
        r0.Y();
    }

    public static synchronized void d0() {
        monitor-enter(e.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (E == false) goto L8;
        monitor-exit(e.class);
        return;
    L8:
        com.hiyo.engine.game.a.c(new j(null));     // Catch: Throwable -> L16
        com.hiyo.engine.game.a.f(false);     // Catch: Throwable -> L16
        if (d1.g("game_disable_preload_so", false) == false) goto L13;
        E = true;     // Catch: Throwable -> L16
        monitor-exit(e.class);
        return;
    L13:
        E = X();     // Catch: Throwable -> L16
        monitor-exit(e.class);
    }

    public static /* synthetic */ void e(e r0, ViewGroup r1) {
        r0.Z(r1);
    }

    private String e0() {
        InputStream r1 = null;
        Activity r2 = this.c;     // Catch: Throwable -> L12 Exception -> L19
        if (r2 == null) goto L11;
        r1 = r2.getResources().openRawResource(R.raw.hagosdk);     // Catch: Throwable -> L12 Exception -> L19
        byte[] r3 = new byte[r1.available()];     // Catch: Throwable -> L12 Exception -> L19
        r1.read(r3);     // Catch: Throwable -> L12 Exception -> L19
        String r4 = new String(r3);     // Catch: Throwable -> L12 Exception -> L19
        r1.close();     // Catch: IOException -> L8
    L10:
        return r4;
    L8:
        e = move-exception;
        m.e(this.a, e);
        goto L10
    L11:
        return "console.log('load sdk error')";
    L19:
        if (r1 != null) goto L29;
    L24:
        return "console.log('load sdk error')";
    L29:
        r1.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        m.e(this.a, e);
    L12:
        th = move-exception;
        if (r1 != null) goto L25;
    L18:
        throw th;
    L25:
        r1.close();     // Catch: IOException -> L16
    L16:
        e = move-exception;
        m.e(this.a, e);
        goto L18
    }

    static /* synthetic */ void f(e r0) {
        r0.i0();
    }

    private void f0(String r3, String r4, String r5, long r6) {
        com.yy.yylite.commonbase.hiido.i.S(W(r4), System.currentTimeMillis() - r6, String.valueOf(r5));
    }

    static /* synthetic */ Runnable g(e r0) {
        return r0.w;
    }

    private void g0() {
        if ("js_ar".equals(this.q.c()) == false) goto L7;
        com.yy.hiyo.game.framework.engine.g r0 = this.d;
        if (r0 == null) goto L7;
        View r1 = r0.F0();
    L10:
        this.f = r1;
    L11:
        View r2 = this.f;
        if ((r2 instanceof SurfaceView) == false) goto L17;
        SurfaceView r3 = (SurfaceView) r2;
        if (this.q.h() == false) goto L18;
        m.l(this.a, "set surface on top: " + T(), new Object[0]);
        r3.setZOrderOnTop(true);
        return;
    L18:
        return;
    L17:
        return;
    L7:
        com.hiyo.gamebase.launcher.a r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.getSurfaceView();
        goto L10
    }

    static /* synthetic */ void h(e r0) {
        r0.Q();
    }

    private void h0(ViewGroup r6) {
        if (this.b == null) goto L29;
        Map<String, ? extends Object> r0 = this.q.f();
        c0(this.q.c(), this.u);
        m.l(this.a, "startRuntime engineConfig=%s", new Object[]{r0});
        this.b.c(this.c, r0, this.y);
        com.yy.hiyo.game.framework.engine.g r1 = this.d;
        if (r1 == null) goto L9;
        GameInfo r2 = r1.r().getGameInfo();
        if (r2 == null) goto L9;
        GameReportV1.Companion.reportCallStartRuntime(r2.gid);
    L9:
        this.e = this.b.getGameView();
        if ("js_ar".equals(this.q.c()) == false) goto L12;
        View r3 = this.d.F0();
    L13:
        this.f = r3;
        if ("unityEngine".equals(this.q.c()) == false) goto L19;
        if (q4.b.a() <= 0) goto L19;
        m.l(this.a, "initGameService", new Object[0]);
        com.yy.hiyo.game.framework.engine.d.a.a(com.yy.base.g.b);
    L19:
        if (this.e == null) goto L30;
        g0();
        this.g = r6;
        ViewParent r4 = this.e.getParent();
        if (this.g != r4) goto L24;
    L27:
        g0();
        return;
    L24:
        if ((r4 instanceof ViewGroup) == false) goto L26;
        ((ViewGroup) r4).removeView(this.e);
    L26:
        this.e.addOnLayoutChangeListener(this.x);
        r6.addView(this.e, new ViewGroup.LayoutParams(-1, -1));
        goto L27
    L30:
        return;
    L12:
        r3 = this.b.getSurfaceView();
        goto L13
    }

    static /* synthetic */ Runnable i(e r0, Runnable r1) {
        r0.w = r1;
        return r1;
    }

    private void i0() {
        if (this.e != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L9;
        CocoViewBean r0 = new CocoViewBean();
        int[] r1 = new int[2];
        this.e.getLocationOnScreen(r1);
        com.yy.weight.f.a.c(r1);
        m.o();
        r0.setLocation(r1);
        r0.setWidth(this.e.getWidth());
        r0.setHeight(this.e.getHeight());
        this.d.Z1(r0);
        return;
    }

    static /* synthetic */ void j(e r0) {
        r0.O();
    }

    static /* synthetic */ Set k(e r0) {
        return r0.v;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.engine.a l(e r0) {
        return r0.q;
    }

    static /* synthetic */ boolean m(e r0) {
        return r0.p;
    }

    static /* synthetic */ Grace n(e r0) {
        return r0.U();
    }

    static /* synthetic */ Grace o(e r0) {
        return r0.S();
    }

    static /* synthetic */ HashMap p(e r0) {
        return r0.t;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.c q(e r0) {
        return r0.r;
    }

    static /* synthetic */ com.hiyo.gamebase.launcher.a s(e r0) {
        return r0.b;
    }

    static /* synthetic */ String t(e r0) {
        return r0.a;
    }

    static /* synthetic */ void u(e r0, String r1, String r2, String r3, long r4) {
        r0.f0(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean v(e r0) {
        return r0.m;
    }

    static /* synthetic */ Object w(e r0) {
        return r0.o;
    }

    static /* synthetic */ boolean x(e r0) {
        return r0.n;
    }

    static /* synthetic */ boolean y(e r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ Grace z(e r0) {
        return r0.k;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void b(int r1) {
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void c(String r4, String[] r5) {
        Object r0 = this.o;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.n == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L18
        this.q.o(r4);
        this.q.y(r5);
        m.l(this.a, "loadGame path=%s, engineConfig=%s", new Object[]{r4, this.q.toString()});
        com.hiyo.gamebase.launcher.a r6 = this.b;
        if (r6 == null) goto L22;
        r6.d(this.c, this.q.a(), this.z);
        com.yy.hiyo.game.framework.engine.g r7 = this.d;
        if (r7 == null) goto L14;
        GameReportV1.Companion.reportCallStartGame(r7.r().getGameInfo().gid);
    L14:
        View r8 = this.b.getSurfaceView();
        this.f = r8;
        if (r8 == null) goto L23;
        r8.setContentDescription("cocos_game_view");
        return;
    L23:
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public com.yy.hiyo.game.service.bean.c o2() {
        return this.r;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void onDestroy() {
        Object r0 = this.o;
        monitor-enter(r0);
        this.n = false;     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        if (this.b == null) goto L20;
        m.l(this.a, "GameWindowLife onDestroy " + T(), new Object[0]);
        this.h = false;
        View r1 = this.b.getGameView();
        if (r1 != null) goto L12;
        ViewParent r2 = null;
    L13:
        ViewGroup r3 = this.g;
        if (r3 == null) goto L17;
        if (r3 != r2) goto L17;
        r3.removeView(r1);
    L17:
        P();
        this.b.onDestroy();
        this.b = null;
        this.g = null;
        if (r1 == null) goto L20;
        r1.removeOnLayoutChangeListener(this.x);
        goto L20
    L12:
        r2 = r1.getParent();
    L20:
        com.yy.hiyo.game.framework.engine.h r4 = F;
        if (r4 == null) goto L29;
        r4.b();
        F.c();
        return;
    L29:
        return;
    L24:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void onLowMemory() {
        com.hiyo.gamebase.launcher.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.onLowMemory();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void onPause() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.j == false) goto L11;
        this.j = false;
        m.l(this.a, "GameWindowLife onHidden " + T(), new Object[0]);
        this.b.onPause();
        com.yy.hiyo.game.framework.engine.g r0 = this.d;
        if (r0 == null) goto L12;
        r0.D2();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void onResume() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.j == true) goto L11;
        this.j = true;
        m.l(this.a, "GameWindowLife onShown " + T(), new Object[0]);
        this.b.onResume();
        com.yy.hiyo.game.framework.engine.g r0 = this.d;
        if (r0 == null) goto L12;
        r0.t0();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public IGameMessageInterface p2() {
        return this.C;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void q2(com.yy.hiyo.game.framework.engine.g r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void r() {
        Object r0 = this.o;
        monitor-enter(r0);
        this.n = false;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        if (this.b == null) goto L13;
        m.l(this.a, "exitGame " + T(), new Object[0]);
        this.b.g(this.A);
        this.c = null;
        View r1 = this.e;
        if (r1 == null) goto L12;
        r1.removeOnLayoutChangeListener(this.x);
        this.e = null;
    L12:
        this.f = null;
    L13:
        u.Z(this.w);
        this.w = null;
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public void r2(final ViewGroup r4) {
        m.l(this.a, "Cocos2dxGameViewLife onCreate, mIsValid: " + this.n, new Object[0]);
        com.yy.appbase.common.c r0 = new com.yy.hiyo.game.framework.engine.cocos.a(this, r4);
        com.yy.hiyo.game.framework.engine.g r5 = this.d;
        if (r5 == null) goto L5;
        r5.g1(r0);
    L5:
        com.yy.hiyo.game.framework.engine.h r6 = F;
        if (r6 == null) goto L9;
        r6.c();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.e
    public IGameDownloadInterface s2() {
        return this.D;
    }
}
