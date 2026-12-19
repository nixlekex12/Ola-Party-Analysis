package com.yy.hiyo.channel.module.main.enter;

import android.os.Build;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KeepAlivePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a p = null;
    private static final int q = 0;
    private static final int r = 0;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    @NotNull
    private final Set<Integer> m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final j1 o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return KeepAlivePresenter.lf();
        }
    }

    static {
        p = new a(null);
        q = 1;
        r = 2;
    }

    public KeepAlivePresenter() {
        this.i = true;
        this.m = new LinkedHashSet();
        this.n = kotlin.k.b(new KeepAlivePresenter$notifyListener$2(this));
        this.o = new n(this);
    }

    private final void Bf(boolean r4) {
        com.yy.base.logger.m.l("KeepAlivePresenter", "stopForegroundService isForeground: " + this.i + ", channelId: " + e() + ", startScenes: " + this.m, new Object[0]);
        if (r4 == false) goto L5;
        this.m.clear();
    L5:
        ChannelKeepAliveService.k(e());
    }

    static /* synthetic */ void Cf(KeepAlivePresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.Bf(r1);
    }

    public static /* synthetic */ void jf(KeepAlivePresenter r0, List r1) {
        xf(r0, r1);
    }

    public static final /* synthetic */ void kf(KeepAlivePresenter r0) {
        r0.nf();
    }

    public static final /* synthetic */ int lf() {
        return r;
    }

    public static final /* synthetic */ void mf(KeepAlivePresenter r0, boolean r1) {
        r0.vf(r1);
    }

    private final void nf() {
        if (uf() == false) goto L6;
        this.k = false;
        yf(true, true);
        return;
    }

    private final com.yy.framework.core.t pf() {
        return (com.yy.framework.core.t) this.n.getValue();
    }

    private final boolean qf() {
        boolean r0 = getChannel().s3().Wc();
        if (com.yy.appbase.permission.helper.e.u(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv().getActivity()) == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        boolean r4 = getChannel().s3().X();
        if (r0 == false) goto L15;
        if (r1 == false) goto L16;
        if (r4 == false) goto L17;
        return true;
    L17:
        return false;
    L16:
        return false;
    L15:
        return false;
    L5:
        if (com.yy.appbase.permission.helper.e.j() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final boolean rf() {
        if (this.j == false) goto L6;
        return true;
    L6:
        boolean r0 = com.yy.appbase.permission.helper.e.z(com.yy.base.g.c);
        this.j = r0;
        return r0;
    }

    private final boolean sf() {
        return !this.m.isEmpty();
    }

    private final boolean tf() {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
    L7:
        return false;
    L5:
        if (rf() == false) goto L7;
        return true;
    }

    private final boolean uf() {
        if (sf() == true) goto L5;
    L9:
        return false;
    L5:
        if (this.k == false) goto L9;
        if (tf() == false) goto L9;
        return true;
    }

    private final void vf(boolean r5) {
        com.yy.base.logger.m.l("KeepAlivePresenter", "onForegroundChanged foreground " + r5 + ", isForeground: " + this.i + ",, channelId: " + e() + ", isStarting: " + sf(), new Object[0]);
        boolean r0 = this.i;
        this.i = r5;
        if (r5 == true) goto L10;
        if (r0 == false) goto L10;
        if (sf() == true) goto L8;
    L9:
        zf(this, false, false, 2, null);
        return;
    L8:
        if (tf() == false) goto L9;
        return;
    L10:
        if (r5 == false) goto L20;
        if (r0 == false) goto L13;
        return;
    L13:
        if (sf() == true) goto L15;
    L16:
        Bf(!uf());
        nf();
        return;
    L15:
        if (tf() == false) goto L16;
        return;
    }

    private final void wf() {
        com.yy.base.logger.m.l("KeepAlivePresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.o);
    }

    private static final void xf(KeepAlivePresenter r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        boolean r7 = e0.f(r5.getChannel().T2().H(com.yy.appbase.account.b.n()));
        boolean r0 = r5.getChannel().T2().W8();
        com.yy.base.logger.m.l("KeepAlivePresenter", "seat update open: " + r7 + ", inSeat: " + r0 + ", isInSeat: " + r5.h + " needStartWhenOpenMic: " + r5.k + ", isStarting: " + r5.sf(), new Object[0]);
        boolean r1 = r5.h;
        r5.h = r0;
        if (r1 == true) goto L9;
        if (r0 == false) goto L9;
        r5.Af(q);
    L12:
        if (r0 == false) goto L21;
        if (r7 == false) goto L21;
        if (r5.l == true) goto L21;
        if (r5.k == false) goto L21;
        if (r5.tf() == false) goto L21;
        r5.k = false;
        zf(r5, true, false, 2, null);
    L21:
        r5.l = r7;
        return;
    L9:
        if (r1 == false) goto L12;
        if (r0 == true) goto L12;
        r5.Df(q);
        goto L12
    }

    private final void yf(boolean r10, boolean r11) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("KeepAlivePresenter", "startForegroundService isForeground: " + this.i + ", channelId: " + e() + ", microPhone: " + r10, new Object[0]);
        ChannelInfo r1 = null;
        ChannelDetailInfo r0 = getChannel().x().U5(null);
        int r6 = getChannel().R2().yf().mode;
        if (r0 == null) goto L8;
        r1 = r0.baseInfo;
    L8:
        if (r1 != null) goto L10;
    L12:
        String r3 = e();
        boolean r5 = qf();
        String r4 = "";
    L13:
        ChannelKeepAliveService.j(r3, r4, r5, r6, r10, r11);
        return;
    L10:
        if (r0.baseInfo.name == null) goto L12;
        r3 = e();
        r4 = r0.baseInfo.name;
        r5 = qf();
        goto L13
    }

    static /* synthetic */ void zf(KeepAlivePresenter r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.yf(r1, r2);
    }

    public final void Af(int r5) {
        if (this.m.contains(Integer.valueOf(r5)) == false) goto L5;
        return;
    L5:
        boolean r0 = sf();
        this.m.add(Integer.valueOf(r5));
        com.yy.base.logger.m.l("KeepAlivePresenter", "startService start: " + r0 + ", startScenes: " + this.m, new Object[0]);
        if (r0 == true) goto L14;
        boolean r6 = tf();
        if (r6 == false) goto L11;
        zf(this, r6, false, 2, null);
        return;
    L11:
        if (this.j == true) goto L16;
        this.k = true;
        return;
    L16:
        return;
    }

    public final void Df(int r5) {
        if (this.m.contains(Integer.valueOf(r5)) == true) goto L5;
        return;
    L5:
        boolean r0 = sf();
        this.m.remove(Integer.valueOf(r5));
        com.yy.base.logger.m.l("KeepAlivePresenter", "stopService start: " + r0 + ", startScenes: " + this.m, new Object[0]);
        if (r0 == true) goto L8;
        return;
    L8:
        if (this.i == false) goto L12;
        Cf(this, false, 1, null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        z.i().p(com.yy.framework.core.e.e, pf());
        z.i().p(com.yy.hiyo.channel.service.media.a.a.a(), pf());
        wf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Cf(this, false, 1, null);
    }
}
