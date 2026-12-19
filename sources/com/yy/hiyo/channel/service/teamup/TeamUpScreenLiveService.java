package com.yy.hiyo.channel.service.teamup;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import biz.IMSecType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ScreenLiveData;
import com.yy.hiyo.channel.base.service.o1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.channelgroup.MsgBubbleService;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import java.util.LinkedList;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpScreenLiveService implements o1, v0.b {

    @NotNull
    private final j a;
    private final v0 b;

    @NotNull
    private final LinkedList<BaseImMsg> c;

    @NotNull
    private final Handler d;

    @NotNull
    private final Runnable f;

    public TeamUpScreenLiveService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        this.a = k.b(TeamUpScreenLiveService$data$2.INSTANCE);
        this.b = r3.u3();
        this.c = new LinkedList();
        this.d = new Handler(Looper.getMainLooper(), new a(this));
        this.f = new b(this);
    }

    public static /* synthetic */ boolean h(TeamUpScreenLiveService r0, Message r1) {
        return o(r0, r1);
    }

    public static /* synthetic */ void i(TeamUpScreenLiveService r0) {
        j(r0);
    }

    private static final void j(TeamUpScreenLiveService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l().getMsgList().clear();
    }

    private final ScreenLiveData l() {
        return (ScreenLiveData) this.a.getValue();
    }

    private final void m(BaseImMsg r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (n(r5) == true) goto L10;
        m.l("TeamUpScreenLiveService", "onReceiveMsg msgId: " + r5.getMsgId(), new Object[0]);
        if (this.c.size() < 5) goto L9;
        this.c.poll();
        m.l("TeamUpScreenLiveService", "out of range, removeHeader", new Object[0]);
    L9:
        this.c.offer(r5);
        m.l("TeamUpScreenLiveService", "pendingMsgs size = " + this.c.size(), new Object[0]);
        r();
        return;
    L10:
        m.l("TeamUpScreenLiveService", "onReceive unSupport msgType = " + r5.getMsgType(), new Object[0]);
    }

    private final boolean n(BaseImMsg r5) {
        if (com.yy.hiyo.channel.component.textgroup.a.a(r5.getFlags(), 2) == false) goto L5;
        return true;
    L5:
        int r0 = r5.getMsgType();
        if (r0 == IMSecType.IST_TAT.getValue()) goto L10;
        if (r0 == IMSecType.IST_TEXT.getValue()) goto L10;
    L13:
        return true;
    L10:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r5.getFlags(), 1) == true) goto L13;
        return false;
    }

    private static final boolean o(TeamUpScreenLiveService r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if (r2.what != 1) goto L5;
        r1.q();
    L5:
        return true;
    }

    private final void q() {
        u.Y(this.f);
        BaseImMsg r0 = this.c.poll();
        StringBuilder r1 = new StringBuilder();
        r1.append("next msg = ");
        if (r0 == null) goto L5;
        String r2 = r0.getMsgId();
    L6:
        r1.append(r2);
        m.b("TeamUpScreenLiveService", r1.toString(), new Object[0]);
        l().setValue("kvo_bubble_msg", r0);
        if (r0 == null) goto L9;
        l().getMsgList().add(r0);
        this.d.sendEmptyMessageDelayed(1, MsgBubbleService.h.a());
        return;
    L9:
        s();
        u.X(this.f, PkNationPresenter.MAX_OVER_TIME);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void r() {
        if (this.d.hasMessages(1) == true) goto L6;
        this.d.sendEmptyMessage(1);
        return;
    }

    private final void s() {
        this.d.removeCallbacksAndMessages(null);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
        w0.f(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
        w0.e(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void S(boolean r1) {
        w0.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
        return w0.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void W(@Nullable BaseImMsg r8, int r9) {
        boolean r1 = false;
        if (r8 != null) goto L5;
    L7:
        if (r1 == false) goto L11;
        if (r9 != 1) goto L12;
        m(r8);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        if (r8.getFrom() != com.yy.appbase.account.b.n()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    @NotNull
    public ScreenLiveData a() {
        return l();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void af(String r1, long r2) {
        w0.i(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public void b() {
        l().pauseLive();
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public void c() {
        l().continueLive();
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public boolean d() {
        if (l().getLiveStatus() != 1) goto L5;
        return true;
    L5:
        if (l().getLiveStatus() == 2) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public void e() {
        this.b.Fc(this);
        s();
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public void f() {
        this.b.n0(this);
    }

    @Override // com.yy.hiyo.channel.base.service.o1
    public boolean g() {
        if (l().getLivingUid() == com.yy.appbase.account.b.n()) goto L5;
    L7:
        return false;
    L5:
        if (l().getLiveStatus() == 0) goto L7;
        return true;
    }

    public void k() {
        this.b.Fc(this);
        s();
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void lg(String r1, String r2) {
        w0.c(this, r1, r2);
    }

    public void p() {
        this.b.Fc(this);
        s();
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean y(int r1) {
        return w0.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void ye(@Nullable BaseImMsg r1) {
        m(r1);
    }
}
