package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.component.channelswipe.ChannelSwipePresenter;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.main.x;

/* JADX INFO: loaded from: classes7.dex */
public class t {
    private String a;
    private f b;
    private Context c;
    private ChannelWindow d;
    private boolean e;
    private g f;
    protected com.yy.framework.core.ui.dialog.frame.h g;
    private com.yy.hiyo.channel.base.service.plugin.a.b h;
    private long i;
    private boolean j;
    private ChannelSwipePresenter k;
    private ChannelWindow l;

    class a implements Runnable {
        final /* synthetic */ x a;
        final /* synthetic */ EnterParam b;
        final /* synthetic */ t c;

        a(t r1, x r2, EnterParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.b(this.c) == false) goto L5;
            return;
        L5:
            t r0 = this.c;
            t.c(r0, t.d(r0, this.a, this.b));
        }
    }

    class b implements Runnable {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ t b;

        class a implements DialogInterface.OnCancelListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface r3) {
                com.yy.base.logger.m.l(t.g(this.a.b), "enterChannel, loadingDialog cancel clicked!", new Object[0]);
                if (t.e(this.a.b) != null) goto L5;
                return;
            L5:
                if (t.e(this.a.b).isDestroy() == false) goto L8;
                return;
            L8:
                if (t.h(this.a.b) != null) goto L10;
                return;
            L10:
                if (t.h(this.a.b).s == false) goto L15;
                t.e(this.a.b).a();
                return;
            }
        }

        b(t r1, EnterParam r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.e(this.b).isDestroy() == false) goto L5;
            return;
        L5:
            if (t.e(this.b).b() == true) goto L16;
            t r0 = this.b;
            if (r0.g != null) goto L10;
            r0.g = new com.yy.framework.core.ui.dialog.frame.h(t.f(this.b));
        L10:
            com.yy.base.logger.m.l(t.g(this.b), "enterChannel, show loading Dialog!", new Object[0]);
            if (t.h(this.b) == null) goto L13;
            this.b.g.a();
        L13:
            t.i(this.b, new g("", true, false, null, new a(this)));
            t.h(this.b).s = true;
            t r1 = this.b;
            r1.g.x(t.h(r1));
            this.a.joinLoadingHasShown = true;
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ t a;

        c(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.j(this.a);
        }
    }

    class d implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ChannelPluginData a;
        final /* synthetic */ t b;

        d(t r1, ChannelPluginData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r1, boolean r2) {
            if (r2 == false) goto L6;
            if (this.a.mode == 15) goto L6;
            return;
        L6:
            if (t.h(this.b) != null) goto L8;
            return;
        L8:
            if (t.h(this.b).t == false) goto L13;
            t.j(this.b);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    class e implements Runnable {
        final /* synthetic */ t a;

        e(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.e(this.a) != null) goto L5;
            return;
        L5:
            if (t.e(this.a).isDestroy() == false) goto L7;
            return;
        L7:
            if (t.k(this.a) == null) goto L12;
            t r0 = this.a;
            t.l(r0, t.k(r0));
            return;
        }
    }

    public interface f {
        void a();

        boolean b();

        com.yy.hiyo.channel.base.service.j getChannel();

        com.yy.hiyo.mvp.base.h getMvpContext();

        boolean isDestroy();
    }

    private static class g extends m0 {
        boolean s;
        boolean t;

        public g(String r1, boolean r2, boolean r3, DialogInterface.OnDismissListener r4, DialogInterface.OnCancelListener r5) {
            super(r1, r2, r3, r4, r5);
            i(0.0f);
        }
    }

    public t(Context r1, String r2, f r3) {
        this.a = r2;
        this.b = r3;
        this.c = r1;
    }

    public static /* synthetic */ void a(t r0) {
        r0.y();
    }

    static /* synthetic */ boolean b(t r0) {
        return r0.e;
    }

    static /* synthetic */ ChannelWindow c(t r0, ChannelWindow r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ ChannelWindow d(t r0, x r1, EnterParam r2) {
        return r0.s(r1, r2);
    }

    static /* synthetic */ f e(t r0) {
        return r0.b;
    }

    static /* synthetic */ Context f(t r0) {
        return r0.c;
    }

    static /* synthetic */ String g(t r0) {
        return r0.a;
    }

    static /* synthetic */ g h(t r0) {
        return r0.f;
    }

    static /* synthetic */ g i(t r0, g r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void j(t r0) {
        r0.o();
    }

    static /* synthetic */ ChannelWindow k(t r0) {
        return r0.l;
    }

    static /* synthetic */ void l(t r0, ChannelWindow r1) {
        r0.v(r1);
    }

    private void o() {
        if (this.f == null) goto L6;
        com.yy.base.logger.m.l(this.a, "cancelLoadingDialog!", new Object[0]);
        this.g.a();
        this.f.g(null);
        this.f = null;
        return;
    }

    private void p() {
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    private ChannelWindow s(x r7, EnterParam r8) {
        boolean r0 = true;
        this.e = true;
        int r2 = ((Integer) r8.getExtra("pluginType", 0)).intValue();
        boolean r3 = ((Boolean) r8.getExtra("from_radio_video", Boolean.FALSE)).booleanValue();
        if (r2 != 15) goto L5;
        boolean r4 = true;
    L7:
        if (com.yy.hiyo.channel.component.channelswipe.g.h() == true) goto L20;
        int r5 = r8.entry;
        if (r5 == 61) goto L20;
        if (r5 == 24) goto L20;
        if (r3 == true) goto L20;
        if (r4 == true) goto L20;
        if (r5 == 186) goto L20;
        r0 = false;
    L20:
        return new ChannelWindow(this.c, r8, r7, r0);
    L5:
        r4 = false;
        goto L7
    }

    private static int u() {
        if (com.yy.base.env.l.E() == false) goto L7;
        int r0 = d1.l("videoshowtime", -1);
        if (r0 <= 0) goto L7;
        return r0;
    L7:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        if (r1 != null) goto L10;
        return 800;
    L10:
        return r1.getIntValue("videoshowreactiontime", 800);
    }

    private void v(ChannelWindow r10) {
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L5;
        r0.C();
    L5:
        this.k = new ChannelSwipePresenter();
        if (this.b.getChannel().v() == null) goto L8;
        int r1 = this.b.getChannel().v().entry;
        boolean r7 = this.b.getChannel().v().swipeEnd;
        int r6 = r1;
    L9:
        this.k.D(r10, this.b.getChannel().e(), this.b.b(), r6, r7, this.b.getChannel());
        if (this.b.getMvpContext() == null) goto L13;
        this.k.H(this.b.getMvpContext());
        return;
    L13:
        return;
    L8:
        r6 = 0;
        r7 = false;
        goto L9
    }

    private /* synthetic */ void y() {
        f r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroy() == true) goto L11;
        ChannelWindow r1 = this.l;
        if (r1 == null) goto L12;
        v(r1);
        return;
    L12:
        return;
    }

    private static boolean z() {
        return true;
    }

    public void A() {
        if (this.h != null) goto L5;
    L7:
        o();
        return;
    L5:
        if (this.b.getChannel() == null) goto L7;
        this.b.getChannel().R2().k1(this.h);
        goto L7
    }

    public void B() {
        o();
    }

    public void C() {
        ChannelPluginData r0 = this.b.getChannel().R2().yf();
        int r1 = r0.mode;
        if (r1 != 15) goto L5;
    L27:
        o();
        p();
        return;
    L5:
        if (r1 == 18) goto L27;
        com.yy.hiyo.channel.base.service.j r2 = this.b.getChannel();
        if (r2.t3().N() == true) goto L24;
        com.yy.mediaservice.room.a r3 = ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(r2.e(), true);
        if (r3 == null) goto L24;
        com.yy.mediaservice.c r4 = r3.s();
        if (r2.x() != null) goto L13;
    L19:
        String r5 = "";
    L20:
        r4.start(r5);
        if (r3.t().l() == null) goto L24;
        r2.v().mChannelTimingStat.f();
        goto L24
    L13:
        if (r2.x().a1() == null) goto L19;
        if (r2.x().a1().baseInfo == null) goto L19;
        if (r2.x().a1().baseInfo.isLoopMicRoom() == true) goto L19;
        r5 = r2.x().a1().baseInfo.videoStreamInfo;
    L24:
        if (this.h != null) goto L26;
        this.h = new d(this, r0);
    L26:
        this.b.getChannel().R2().Y2(this.h);
        goto L27
    }

    public void D() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L8;
        r0.C();
        this.k = null;
    L8:
        this.l = null;
    }

    public void E() {
        f r0 = this.b;
        if (r0 != null) goto L5;
    L11:
        u.X(new e(this), 200);
        return;
    L5:
        if (r0.isDestroy() == true) goto L11;
        if (this.l == null) goto L11;
        if (w() == false) goto L11;
        u.W(new s(this));
    }

    public void F(boolean r2) {
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L6;
        r0.F(r2);
        return;
    }

    public void G() {
        if (this.b.getMvpContext() == null) goto L8;
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L9;
        r0.H(this.b.getMvpContext());
        return;
    L9:
        return;
    }

    public void m(x r3, EnterParam r4) {
        if (z() == false) goto L5;
        u.W(new a(this, r3, r4));
    L5:
        b r5 = new b(this, r4);
        c r6 = new c(this);
        if (w() == true) goto L9;
        u.X(r5, 450);
        u.X(r6, 5000);
        return;
    }

    public void n(EnterParam r3) {
        this.i = SystemClock.uptimeMillis();
        p.e(this.c, r3);
    }

    public void q(int r2) {
        ChannelSwipePresenter r0 = this.k;
        if (r0 == null) goto L6;
        r0.t(r2);
        return;
    }

    public ChannelWindow r(x r2, EnterParam r3) {
        ChannelWindow r0 = this.d;
        if (r0 == null) goto L6;
        this.l = r0;
        this.d = null;
        return r0;
    L6:
        ChannelWindow r4 = s(r2, r3);
        this.l = r4;
        return r4;
    }

    public long t() {
        if (x() == true) goto L5;
        return 0;
    L5:
        int r0 = u();
        if (r0 > 0) goto L8;
        return 50;
    L8:
        if (w() == true) goto L20;
        long r3 = SystemClock.uptimeMillis() - this.i;
        if (r3 <= 0) goto L18;
        long r5 = r0;
        if (r3 >= r5) goto L19;
        long r1 = r5 - r3;
        com.yy.base.logger.m.l(this.a, "delay show Window:%d", new Object[]{Integer.valueOf((int) r1)});
        return r1;
    L19:
        return 0;
    L18:
        return 0;
    L20:
        return 50;
    }

    public boolean w() {
        if (this.b.getChannel() != null) goto L5;
    L9:
        return false;
    L5:
        if (this.b.getChannel().v() == null) goto L9;
        if (this.b.getChannel().v().entry != 24) goto L9;
        return true;
    }

    public boolean x() {
        ChannelPluginData r0 = this.b.getChannel().R2().yf();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.isVideoMode() == true) goto L8;
        return false;
    L8:
        if (r0.mode == 15) goto L12;
        return true;
    L12:
        return false;
    }
}
