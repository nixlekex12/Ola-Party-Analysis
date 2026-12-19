package com.yy.hiyo.mixmodule.auto;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class d extends com.yy.framework.core.k {
    private static ArrayList<e0> k;
    private static int l;
    private long a;
    private long b;
    private boolean c;
    private boolean d;
    private boolean f;
    private boolean g;
    private BroadcastReceiver h;
    private int i;
    private boolean j;

    class a extends e0 {
        final /* synthetic */ d f;

        a(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            int r0 = com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW;
            ProfileReportBean r1 = new ProfileReportBean();
            r1.setUid(Long.valueOf(new long[]{101001457, 101682006, 900003649}[((int) (new Random().nextFloat() * 10.0f)) % 3]));
            com.yy.appbase.envsetting.a.j().h();
            EnvSettingType r3 = EnvSettingType.Product;
            this.f.sendMessage(r0, (int) (SystemClock.uptimeMillis() % 10), -1, r1);
        }
    }

    class a0 implements Runnable {
        final /* synthetic */ d a;

        a0(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.AO(this.a);
        }
    }

    class b extends e0 {
        final /* synthetic */ d f;

        b(d r2) {
            this.f = r2;
            super(r2, null);
        }

        public static /* synthetic */ void c(com.yy.hiyo.newhome.v5.d r0) {
            d(r0);
        }

        private static /* synthetic */ void d(com.yy.hiyo.newhome.v5.d r1) {
            r1.V4(null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.mixmodule.auto.e());
        }
    }

    class b0 implements Runnable {
        final /* synthetic */ d a;

        b0(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.BO(this.a);
        }
    }

    class c extends e0 {
        final /* synthetic */ d f;

        c(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            com.yy.appbase.envsetting.a.j().h();
            EnvSettingType r0 = EnvSettingType.Dev;
            Message r1 = Message.obtain();
            Bundle r2 = new Bundle();
            r2.putLong("target_uid", 101001457);
            r1.setData(r2);
            r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
            this.f.sendMessageSync(r1);
        }
    }

    class c0 extends e0 {
        final /* synthetic */ d f;

        c0(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 5;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).WN();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.auto.d$d, reason: collision with other inner class name */
    class C2087d extends e0 {
        final /* synthetic */ d f;

        C2087d(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessageSync(com.yy.hiyo.im.m.k);
        }
    }

    class d0 extends e0 {
        final /* synthetic */ d f;

        d0(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessage(com.yy.hiyo.mixmodule.base.b.g, -1, 7);
        }
    }

    class e extends e0 {
        final /* synthetic */ d f;

        e(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessage(com.yy.hiyo.mixmodule.base.b.p);
        }
    }

    private abstract class e0 implements Runnable {
        public int a;
        public int b;
        public int c;
        final /* synthetic */ d d;

        class a implements com.yy.hiyo.game.service.callback.m {
            final /* synthetic */ e0 a;

            a(e0 r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.callback.m
            public void a(GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
                this.a.b();
            }
        }

        private e0(d r1) {
            this.d = r1;
            this.a = -1;
            this.b = -1;
        }

        /* synthetic */ e0(d r1, k r2) {
            this(r1);
        }

        public int a() {
            return 1;
        }

        public abstract void b();

        @Override // java.lang.Runnable
        public void run() {
            if (((com.yy.hiyo.game.service.f) this.d.getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L5;
            ((com.yy.hiyo.game.service.f) this.d.getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(new a(this));
            return;
        L5:
            b();
        }
    }

    class f extends e0 {
        final /* synthetic */ d f;

        f(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_DEFAULT);
            r0.e("");
            r0.f("default");
            ((com.yy.hiyo.game.service.f) this.f.getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
        }
    }

    class g extends e0 {
        final /* synthetic */ d f;

        g(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_DEFAULT);
            ((com.yy.hiyo.game.service.f) this.f.getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 2);
        }
    }

    class h extends e0 {
        final /* synthetic */ d f;

        h(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessage(com.yy.hiyo.im.m.h);
        }
    }

    class i extends e0 {
        final /* synthetic */ d f;

        i(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessage(com.yy.framework.core.d.SHOW_WINDOW_SETTING);
        }
    }

    class j extends e0 {
        final /* synthetic */ d f;

        j(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 1;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            this.f.sendMessage(com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST);
        }
    }

    class k implements Runnable {
        final /* synthetic */ d a;

        k(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.tO(this.a);
        }
    }

    class l extends e0 {
        final /* synthetic */ d f;

        l(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 5;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            long r1 = System.currentTimeMillis() % 6;
            if (r1 != 3) goto L5;
        L16:
            com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) this.f.getServiceManager().U(com.yy.hiyo.newhome.v5.d.class);
            TabType r2 = TabType.HOT;
        L17:
            r0.m5(r2, null);
            return;
        L5:
            if (r1 == 4) goto L16;
            if (r1 == 5) goto L16;
            if (r1 != 2) goto L12;
            r0 = (com.yy.hiyo.newhome.v5.d) this.f.getServiceManager().U(com.yy.hiyo.newhome.v5.d.class);
            r2 = TabType.LIVE;
            goto L17
        L12:
            r0 = (com.yy.hiyo.newhome.v5.d) this.f.getServiceManager().U(com.yy.hiyo.newhome.v5.d.class);
            if (r1 != 1) goto L15;
            r2 = TabType.GCC;
            goto L17
        L15:
            r2 = TabType.GANG_UP;
            goto L17
        }
    }

    class m extends e0 {
        final /* synthetic */ d f;

        m(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 2;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) this.f.getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).m5(TabType.LIVE, null);
        }
    }

    class n extends e0 {
        final /* synthetic */ d f;

        n(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 2;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
        }
    }

    class o extends e0 {
        final /* synthetic */ d f;

        o(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
        }
    }

    class p extends e0 {
        final /* synthetic */ d f;

        p(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 3;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).NG(null);
        }
    }

    class q extends e0 {
        final /* synthetic */ d f;

        q(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 3;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(TabType.HOT, null);
        }
    }

    class r extends e0 {
        final /* synthetic */ d f;

        r(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 3;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).ZK(null);
        }
    }

    class s extends e0 {
        final /* synthetic */ d f;

        s(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 2;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(TabType.LIVE, null);
        }
    }

    class t extends e0 {
        final /* synthetic */ d f;

        t(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 3;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(TabType.HOT, null);
        }
    }

    class u extends e0 {
        final /* synthetic */ d f;

        u(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 3;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).V4(null);
        }
    }

    class v implements Runnable {
        final /* synthetic */ d a;

        v(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.uO(this.a);
            d.zO(this.a);
            d.AO(this.a);
            d.BO(this.a);
            CrashSdk.INSTANCE.addExtend("AutoTest", "1");
            d.CO(this.a);
        }
    }

    class w extends e0 {
        final /* synthetic */ d f;

        w(d r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public int a() {
            return 6;
        }

        @Override // com.yy.hiyo.mixmodule.auto.d.e0
        public void b() {
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).WN();
        }
    }

    class x extends BroadcastReceiver {
        final /* synthetic */ d a;

        x(d r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r5, Intent r6) {
            if (p1.k(r6.getAction(), "android.intent.action.BATTERY_CHANGED") == false) goto L14;
            int r7 = r6.getIntExtra("status", 1);
            com.yy.base.logger.m.l("Battery", "status:%d", new Object[]{Integer.valueOf(r7)});
            if (r7 != 4) goto L11;
            if (d.wO(this.a) != 1) goto L9;
            d.xO(this.a, 0);
            d.yO(this.a, true);
            com.yy.base.logger.m.l("Battery", "charge end stop autoTouch", new Object[]{Integer.valueOf(r7)});
            return;
        L9:
            d.xO(this.a, 0);
            return;
        L11:
            if (r7 != 2) goto L17;
            d.xO(this.a, 1);
            return;
        L17:
            return;
        }
    }

    class y implements Runnable {
        final /* synthetic */ d a;

        y(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.DO(this.a) == false) goto L5;
            int r1 = 9;
        L6:
            long r7 = r1;
            boolean r2 = false;
            if ((SystemClock.uptimeMillis() % 10) >= r7) goto L9;
            boolean r3 = true;
        L11:
            if (r3 == false) goto L13;
            int r4 = (int) (SystemClock.uptimeMillis() % 10);
            if (d.EO(this.a) == false) goto L39;
            if (r4 >= 2) goto L33;
            boolean r5 = true;
        L34:
            if (r4 < 2) goto L36;
            boolean r6 = true;
        L37:
            r2 = r5;
            boolean r8 = false;
        L41:
            boolean r9 = false;
        L59:
            int r10 = a1.f().m() / 100;
            int r11 = 50;
            if (d.DO(this.a) == false) goto L62;
            int r12 = 50;
        L63:
            int r13 = r10 * r12;
            int r14 = a1.f().e() / 100;
            if (d.DO(this.a) == true) goto L67;
            r11 = ((int) ((System.currentTimeMillis() + SystemClock.uptimeMillis()) % 99)) + 1;
        L67:
            int r15 = r14 * r11;
            MotionEvent r16 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 0, r13, r15, 0);
            float r17 = 20.0f;
            float r18 = 40.0f;
            r13 = -1;
            if (r2 == false) goto L77;
            int r19 = w0.d(10.0f) + r15;
            if (d.DO(this.a) == false) goto L72;
            r17 = 40.0f;
        L72:
            int r20 = w0.d(r17) + r15;
            if (d.DO(this.a) == false) goto L75;
            r18 = 100.0f;
        L75:
            r15 = r15 + w0.d(r18);
            r15 = r19;
        L76:
            int r21 = r13;
        L92:
            d r22 = this.a;
            d.GO(r22, d.HO(r22));
            MotionEvent r23 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 2, r13, r15, 0);
            d r24 = this.a;
            d.GO(r24, d.HO(r24));
            MotionEvent r25 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 2, r21, r20, 0);
            d r26 = this.a;
            d.GO(r26, d.HO(r26));
            float r27 = r13;
            float r28 = r15;
            MotionEvent r29 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 2, r27, r28, 0);
            d r30 = this.a;
            d.GO(r30, d.HO(r30));
            MotionEvent r31 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 1, r27, r28, 0);
            if (this.a.getCurrentWindow() == null) goto L95;
            this.a.getCurrentWindow().dispatchTouchEvent(r16);
            this.a.getCurrentWindow().dispatchTouchEvent(r23);
            this.a.getCurrentWindow().dispatchTouchEvent(r25);
            this.a.getCurrentWindow().dispatchTouchEvent(r29);
            this.a.getCurrentWindow().dispatchTouchEvent(r31);
        L95:
            r16.recycle();
            r23.recycle();
            r25.recycle();
            r29.recycle();
        L28:
            r31.recycle();
        L21:
            d.zO(this.a);
            return;
        L77:
            float r32 = -20.0f;
            float r110 = -40.0f;
            if (r6 == false) goto L86;
            int r33 = w0.d(-10.0f) + r15;
            if (d.DO(this.a) == false) goto L82;
            r32 = -40.0f;
        L82:
            int r34 = w0.d(r32) + r15;
            if (d.DO(this.a) == false) goto L85;
            r110 = -100.0f;
        L85:
            r15 = r15 + w0.d(r110);
            r15 = r33;
            r20 = r34;
            goto L76
        L86:
            if (r9 == false) goto L89;
            int r35 = w0.d(-10.0f) + r13;
            r21 = w0.d(-20.0f) + r13;
            r13 = r13 + w0.d(-40.0f);
            r13 = r35;
        L88:
            r20 = r15;
            goto L92
        L89:
            if (r8 == false) goto L91;
            int r36 = w0.d(10.0f) + r13;
            int r37 = w0.d(20.0f) + r13;
            r13 = r13 + w0.d(40.0f);
            r13 = r36;
            r21 = r37;
            goto L88
        L91:
            r21 = -1;
            r20 = -1;
            r15 = -1;
            r13 = -1;
            r15 = -1;
            goto L92
        L62:
            r12 = ((int) (System.currentTimeMillis() % 99)) + 1;
            goto L63
        L36:
            r6 = false;
            goto L37
        L33:
            r5 = false;
            goto L34
        L39:
            if (d.DO(this.a) == false) goto L42;
            r8 = false;
            r6 = true;
            goto L41
        L42:
            if (r4 >= 2) goto L44;
            boolean r38 = true;
        L46:
            if (r4 < 2) goto L49;
            if (r4 > 5) goto L49;
            boolean r39 = true;
        L51:
            if (r4 <= 5) goto L54;
            if (r4 > 7) goto L54;
            r9 = true;
        L55:
            if (r4 <= 7) goto L58;
            if (r4 > 9) goto L58;
            r2 = true;
        L58:
            r8 = r2;
            r6 = r39;
            r2 = r38;
        L54:
            r9 = false;
        L49:
            r39 = false;
            goto L51
        L44:
            r38 = false;
            goto L46
        L13:
            if (d.EO(this.a) == false) goto L20;
            if ((System.currentTimeMillis() % 10) >= 5) goto L17;
            r2 = true;
        L17:
            if (r2 == false) goto L23;
            int r40 = (a1.f().m() / 2) + ((a1.f().m() / CrashConfig.DEFAULT_MAX_NO_OF_LINES) * (((int) ((System.currentTimeMillis() + SystemClock.uptimeMillis()) % 99)) + 1));
            int r41 = a1.f().e() - ((w0.d(50.0f) / 100) * (((int) ((System.currentTimeMillis() + SystemClock.uptimeMillis()) % 99)) + 1));
        L24:
            float r111 = r40;
            float r112 = r41;
            MotionEvent r42 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 0, r111, r112, 0);
            d r43 = this.a;
            d.GO(r43, d.HO(r43));
            r31 = MotionEvent.obtain(d.FO(this.a), d.FO(this.a), 1, r111, r112, 0);
            if (this.a.getCurrentWindow() == null) goto L27;
            this.a.getCurrentWindow().dispatchTouchEvent(r42);
            this.a.getCurrentWindow().dispatchTouchEvent(r31);
        L27:
            r42.recycle();
        L23:
            r40 = (a1.f().m() / 100) * (((int) (System.currentTimeMillis() % 99)) + 1);
            r41 = (a1.f().e() / 100) * (((int) ((System.currentTimeMillis() + SystemClock.uptimeMillis()) % 99)) + 1);
            goto L24
        L20:
            if (d.DO(this.a) == false) goto L23;
        L9:
            r3 = false;
            goto L11
        L5:
            r1 = 3;
            goto L6
        }
    }

    class z implements Runnable {
        final /* synthetic */ d a;

        z(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.vO(this.a);
            d.uO(this.a);
        }
    }

    static {
    }

    public d(com.yy.framework.core.m r1) {
        super(r1);
        this.i = -1;
    }

    static /* synthetic */ void AO(d r0) {
        r0.JO();
    }

    static /* synthetic */ void BO(d r0) {
        r0.KO();
    }

    static /* synthetic */ void CO(d r0) {
        r0.nP();
    }

    static /* synthetic */ boolean DO(d r0) {
        return r0.d;
    }

    static /* synthetic */ boolean EO(d r0) {
        return r0.c;
    }

    static /* synthetic */ long FO(d r2) {
        return r2.a;
    }

    static /* synthetic */ long GO(d r2, long r3) {
        long r0 = r2.a + r3;
        r2.a = r0;
        return r0;
    }

    static /* synthetic */ long HO(d r2) {
        return r2.b;
    }

    private void IO() {
        if (mP() == true) goto L5;
        return;
    L5:
        if (this.g == false) goto L8;
        return;
    L8:
        if (this.a > 0) goto L11;
        this.a = SystemClock.uptimeMillis();
    L11:
        if (this.b >= 100) goto L13;
        this.b = 100;
    L13:
        com.yy.base.taskexecutor.u.X(new y(this), this.b);
    }

    private void JO() {
        if (com.yy.base.g.t == true) goto L5;
        Intent r0 = ((com.yy.appbase.service.app.a) ServiceManagerProxy.getService(com.yy.appbase.service.app.a.class)).lD(this.mContext);
        r0.addFlags(67108864);
        r0.addFlags(536870912);
        this.mContext.startActivity(r0);
    L5:
        com.yy.base.taskexecutor.u.X(new a0(this), 10000);
    }

    private void KO() {
        lP();
        com.yy.base.taskexecutor.u.X(new b0(this), 5000);
    }

    private void LO(e0 r4) {
        int r0 = r4.a();
        int r1 = l;
        if (r1 != 0) goto L5;
        int r2 = 0;
    L6:
        r4.a = r2;
        int r3 = r1 + r0;
        l = r3;
        r4.b = r3;
        k.add(r4);
        return;
    L5:
        r2 = r1 + 1;
        goto L6
    }

    private ArrayList<e0> MO() {
        ArrayList<e0> r0 = k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        l = 0;
        k = new ArrayList();
        if (this.f == false) goto L10;
        e0 r1 = eP();
    L8:
        LO(r1);
        l++;
        return k;
    L10:
        if (this.c == false) goto L13;
        LO(jP());
        r1 = iP();
        goto L8
    L13:
        if (this.d == false) goto L15;
        r1 = OO();
        goto L8
    L15:
        LO(PO());
        LO(RO());
        LO(aP());
        LO(ZO());
        LO(bP());
        LO(dP());
        LO(eP());
        LO(hP());
        LO(fP());
        LO(gP());
        LO(WO());
        LO(QO());
        LO(jP());
        LO(iP());
        LO(OO());
        LO(NO());
        LO(cP());
        LO(YO());
        LO(UO());
        LO(VO());
        LO(XO());
        LO(SO());
        r1 = TO();
        goto L8
    }

    private e0 NO() {
        return new o(this);
    }

    private e0 OO() {
        return new n(this);
    }

    private e0 PO() {
        return new e(this);
    }

    private e0 QO() {
        return new d0(this);
    }

    private e0 RO() {
        return new h(this);
    }

    private e0 SO() {
        return new u(this);
    }

    private e0 TO() {
        return new w(this);
    }

    private e0 UO() {
        return new r(this);
    }

    private e0 VO() {
        return new s(this);
    }

    private e0 WO() {
        return new c0(this);
    }

    private e0 XO() {
        return new t(this);
    }

    private e0 YO() {
        return new q(this);
    }

    private e0 ZO() {
        return new c(this);
    }

    private e0 aP() {
        return new b(this);
    }

    private e0 bP() {
        return new j(this);
    }

    private e0 cP() {
        return new p(this);
    }

    private e0 dP() {
        return new C2087d(this);
    }

    private e0 eP() {
        return new a(this);
    }

    private e0 fP() {
        return new g(this);
    }

    private e0 gP() {
        return new i(this);
    }

    private e0 hP() {
        return new f(this);
    }

    private e0 iP() {
        return new m(this);
    }

    private e0 jP() {
        return new l(this);
    }

    private void kP() {
        MO();
        int r0 = d1.l("pageautogototime", HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        if (this.d == false) goto L5;
        r0 = 1000000;
    L5:
        long r1 = SystemClock.uptimeMillis() % ((long) l);
        Iterator<e0> r3 = k.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        e0 r4 = r3.next();
        if (r1 < r4.a) goto L7;
        if (r1 > r4.b) goto L7;
        r4.run();
        r4.c++;
        com.yy.base.logger.m.l("PathAutoTestController", "" + r4.toString() + " run times:" + r4.c, new Object[0]);
    L13:
        com.yy.base.taskexecutor.u.X(new z(this), r0);
    }

    private void lP() {
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.hideAllDialog();
        com.yy.base.utils.a0.a(getActivity());
        this.mDeviceMgr.m(getActivity());
    }

    public static boolean mP() {
        if (com.yy.base.g.f == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        return false;
    }

    private void nP() {
        if (this.h == null) goto L5;
        return;
    L5:
        if (this.j == false) goto L9;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.BATTERY_CHANGED");
        this.h = new x(this);
        com.yy.base.g.b.registerReceiver(this.h, r0);
        return;
    }

    private void pP() {
        boolean r0 = com.yy.base.g.a;
        boolean r1 = d1.g("pageautoswitch", false);
        boolean r2 = d1.g("pageautovoiceswitch", false);
        boolean r3 = d1.g("pageautobbslistswitch", false);
        boolean r4 = d1.g("pageautoprofileswitch", false);
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
        if (r3 == true) goto L8;
        if (r4 == true) goto L8;
        return;
    L8:
        this.c = r2;
        this.f = r4;
        this.d = r3;
        com.yy.base.env.l.T = true;
        com.yy.base.taskexecutor.u.W(new v(this));
    }

    static /* synthetic */ void tO(d r0) {
        r0.pP();
    }

    static /* synthetic */ void uO(d r0) {
        r0.kP();
    }

    static /* synthetic */ void vO(d r0) {
        r0.lP();
    }

    static /* synthetic */ int wO(d r0) {
        return r0.i;
    }

    static /* synthetic */ int xO(d r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ boolean yO(d r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void zO(d r0) {
        r0.IO();
    }

    public void oP() {
        if (mP() == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.r(new k(this), 25000);
    }
}
