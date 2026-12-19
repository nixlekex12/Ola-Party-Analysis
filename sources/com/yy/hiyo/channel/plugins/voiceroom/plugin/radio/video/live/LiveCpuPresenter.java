package com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.video.live;

import android.os.PowerManager;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.q1;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LiveCpuPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    private long h;

    @Nullable
    private PowerManager.WakeLock i;

    @NotNull
    private final t j;

    public LiveCpuPresenter() {
        this.h = 600000;
        this.j = new a(this);
    }

    public static /* synthetic */ void jf(LiveCpuPresenter r0, y r1) {
        lf(r0, r1);
    }

    private final void kf() {
        m.l("LiveCpuPresenter", "destroyWeakLock weakLock:" + this.i, new Object[0]);
        PowerManager.WakeLock r0 = this.i;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.isHeld() == false) goto L7;
        PowerManager.WakeLock r1 = this.i;
        Intrinsics.e(r1);
        r1.release();
        m.l("LiveCpuPresenter", "real release!!", new Object[0]);
    L7:
        this.i = null;
    }

    private static final void lf(LiveCpuPresenter r1, y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.a != e.e) goto L6;
        r1.mf(g.t);
        return;
    }

    private final void mf(boolean r7) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L7:
        if (r1 == null) goto L13;
        r9 r2 = r1.b();
        if (r2 == null) goto L13;
        if (r2.n() != true) goto L13;
        boolean r3 = true;
    L14:
        m.d("LiveCpuPresenter", "updateCpuState sIsForeground：" + r7 + "， switchOpen:" + r3 + " weakLock:" + this.i + ", timeout:" + this.h, new Object[0]);
        if (r3 == false) goto L17;
        if (r7 == false) goto L23;
        kf();
        return;
    L23:
        if (this.i == null) goto L25;
        kf();
    L25:
        PowerManager.WakeLock r8 = q1.l(g.b).newWakeLock(1, "LiveCpuPresenter");
        this.i = r8;
        if (r8 == null) goto L31;
        r8.acquire(this.h);
        return;
    L31:
        return;
    L17:
        if (this.i == null) goto L29;
        kf();
        return;
    L29:
        return;
    L13:
        r3 = false;
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        z.i().p(e.e, this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        m.l("LiveCpuPresenter", "onDestroy weakLock:" + this.i, new Object[0]);
        z.i().t(e.e, this.j);
        kf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
