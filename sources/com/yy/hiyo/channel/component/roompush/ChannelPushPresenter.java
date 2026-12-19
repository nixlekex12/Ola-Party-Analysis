package com.yy.hiyo.channel.component.roompush;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import net.ihago.money.api.broadcast.BroadCastPayloadType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPushPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements b, f.g, com.yy.hiyo.channel.component.roompush.callback.b, com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
    private f h;
    private com.yy.hiyo.mvp.base.h i;
    private final Queue<com.yy.hiyo.channel.component.roompush.bean.a> j;
    private YYFrameLayout k;
    private boolean l;
    private com.yy.hiyo.channel.component.roompush.notify.b m;
    private com.yy.hiyo.channel.component.roompush.notify.a n;
    private boolean o;
    private final Runnable p;

    class a implements Runnable {
        final /* synthetic */ ChannelPushPresenter a;

        a(ChannelPushPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChannelPushPresenter.kf(this.a);
        }
    }

    public ChannelPushPresenter() {
        this.j = new PriorityBlockingQueue();
        this.l = false;
        this.o = false;
        this.p = new com.yy.hiyo.channel.component.roompush.a(this);
    }

    public static /* synthetic */ void jf(ChannelPushPresenter r0) {
        r0.pf();
    }

    static /* synthetic */ void kf(ChannelPushPresenter r0) {
        r0.qf();
    }

    private ViewGroup mf() {
        if (this.k != null) goto L9;
        this.k = new YYFrameLayout(this.i.getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        RelativeLayout r1 = ef().getExtLayer();
        if (r1.getChildCount() <= 0) goto L7;
        r1.addView(this.k, 1, r0);
        goto L9
    L7:
        r1.addView(this.k, r0);
    L9:
        return this.k;
    }

    private void nf(boolean r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "try hide", new Object[0]);
        if (this.h != null) goto L5;
        return;
    L5:
        if (this.l == false) goto L9;
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "hiding", new Object[0]);
        this.h.H3(r5);
        return;
    }

    private /* synthetic */ void pf() {
        if (this.o == false) goto L5;
    L7:
        boolean r0 = false;
    L8:
        nf(r0);
        return;
    L5:
        if (com.yy.base.g.t == false) goto L7;
        r0 = true;
        goto L8
    }

    private synchronized void qf() {
        monitor-enter(this);
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "try show, queue size: %s, isViewShowing: %b", new Object[]{Integer.valueOf(this.j.size()), Boolean.valueOf(this.l)});     // Catch: Throwable -> L29
        if (this.j.size() > 0) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.l == true) goto L27;
        com.yy.hiyo.channel.component.roompush.bean.a r0 = this.j.poll();     // Catch: Throwable -> L29
        if (r0 != null) goto L12;
        qf();     // Catch: Throwable -> L29
        goto L27
    L12:
        if (c.a(r0.b()) == true) goto L17;
        com.yy.base.featurelog.d.a("FTVoiceRoomPush", "no match type", new Object[0]);     // Catch: Throwable -> L29
        qf();     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L17:
        if (this.h != null) goto L19;
        f r1 = new f(this.i.getContext(), mf());     // Catch: Throwable -> L29
        this.h = r1;     // Catch: Throwable -> L29
        r1.setRoomId(getChannel().e());     // Catch: Throwable -> L29
        this.h.setGameId(cf());     // Catch: Throwable -> L29
        this.h.setPresenter(this);     // Catch: Throwable -> L29
        this.h.setOnUIListener(this);     // Catch: Throwable -> L29
    L19:
        this.h.O3(r0);     // Catch: Throwable -> L29
        if (r0.b() == 4) goto L27;
        if (r0.b() == 6) goto L27;
        if (r0.b() == 8) goto L27;
        u.X(this.p, 4000);     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);
        return;
    L29:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public /* synthetic */ void I4() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
    }

    @Override // com.yy.hiyo.channel.component.roompush.f.g
    public void L5(boolean r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "viewStatusChanged isShowing: %s, queueSize: %s", new Object[]{Boolean.valueOf(r4), Integer.valueOf(this.j.size())});
        this.l = r4;
        if (r4 == true) goto L8;
        u.Y(this.p);
        if (this.j.isEmpty() == true) goto L9;
        u.X(new a(this), 200);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public /* synthetic */ void T7() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
    }

    @Override // com.yy.hiyo.channel.component.roompush.callback.b
    public void f9(@NotNull com.yy.hiyo.channel.component.roompush.bean.a r1) {
        lf(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public /* synthetic */ void g6() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public /* synthetic */ void i3() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        this.i = r2;
        this.n = new com.yy.hiyo.channel.component.roompush.notify.a(getChannel().e());
        com.yy.hiyo.channel.component.roompush.notify.b r3 = new com.yy.hiyo.channel.component.roompush.notify.b();
        this.m = r3;
        r3.g(this);
        this.n.a(this.m);
        if (B() == 400) goto L6;
        r.o().B(this.n);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public void l() {
        if (bf().t() == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "onMiniResume", new Object[0]);
        this.o = false;
        return;
    }

    public void lf(com.yy.hiyo.channel.component.roompush.bean.a r6) {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "add push, type: %s", new Object[]{Integer.valueOf(r6.b())});
        if (isDestroyed() == false) goto L7;
        m.d("FTVoiceRoomPush", "addRoomPush presenter had destroy", new Object[0]);
        return;
    L7:
        if (getChannel().R2().yf().mode != 1) goto L11;
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "add push but in Base Mode", new Object[0]);
        return;
    L11:
        if ((r6 instanceof com.yy.hiyo.channel.component.roompush.bean.c) == false) goto L21;
        List<Integer> r1 = ((com.yy.hiyo.channel.component.roompush.bean.c) r6).i();
        if (r1 == null) goto L21;
        if (r1.isEmpty() == true) goto L21;
        if (r1.contains(Integer.valueOf(getChannel().R2().yf().mode)) == true) goto L21;
        m.l("FTVoiceRoomPush", "addRoomPush 屏蔽 %d", new Object[]{Integer.valueOf(r6.b())});
        return;
    L21:
        if (this.o == false) goto L23;
    L27:
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "add push but wrong time. isMinimized: %s, sIsForeground: %s", new Object[]{Boolean.valueOf(this.o), Boolean.valueOf(com.yy.base.g.t)});
        return;
    L23:
        if (com.yy.base.g.t == false) goto L27;
        this.j.offer(r6);
        qf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "onDestroy", new Object[0]);
        u.Y(this.p);
        nf(false);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().t6(this);
        r.o().S(this.n);
        this.n.b(this.m);
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public void onDetach() {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "onMinimized", new Object[0]);
        this.o = true;
        this.j.clear();
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public void onHidden() {
        this.o = true;
        this.j.clear();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public void onShown() {
        if (bf().t() == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "onMiniResume", new Object[0]);
        this.o = false;
        return;
    }

    public void rf(com.yy.hiyo.channel.component.roompush.bean.b r6) {
        if (r6.x() != BroadCastPayloadType.kBroadCastPayloadWebJump.getValue()) goto L10;
        if (getMvpContext() != 0) goto L7;
    L12:
        RoomTrack.INSTANCE.reportBroadcastClick(getChannel().e(), String.valueOf(r6.b()), cf());
        return;
    L7:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager() == null) goto L12;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r6.u();
        ((h0) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(h0.class)).loadUrl(r0);
        goto L12
    L10:
        if (r6.x() != BroadCastPayloadType.kBroadCastPayloadVoiceChatInvite.getValue()) goto L14;
        EnterParam r1 = EnterParam.of(r6.t()).Z(18).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "1", null)).V();
        ((t) ServiceManagerProxy.d().U(t.class)).zd(r1);
        goto L12
    }

    public void sf(com.yy.hiyo.channel.component.roompush.bean.c r5) {
        if (r5 != null) goto L4;
    L16:
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "onClickItem svga jumpdata is null", new Object[0]);
        return;
    L4:
        if (r5.g() == null) goto L16;
        if (r5.g().a() != 1) goto L13;
        if (TextUtils.isEmpty(r5.g().b()) == false) goto L11;
        return;
    L11:
        EnterParam r6 = EnterParam.of(r5.g().b()).Z(18).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "1", null)).V();
        ((t) ServiceManagerProxy.d().U(t.class)).zd(r6);
        return;
    L13:
        if (r5.g().a() != 2) goto L19;
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r5.g().b());
        return;
    }
}
