package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.plugins.party3d.lipsync.MetaBoltLipSyncPresenter;
import com.yy.hiyo.channel.plugins.party3d.lipsync.VirtualLipSyncPresenter;
import com.yy.hiyo.channel.plugins.party3d.rhythm.MetaBoltRhythmPresenter;
import com.yy.hiyo.channel.plugins.party3d.rhythm.MusicRhythmPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VirtualActionAssemblePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.mediaservice.rtc.callback.b {

    @NotNull
    public static final a x = null;

    @NotNull
    private final VirtualActionCompBean h;
    private boolean i;
    private int j;
    private boolean k;

    @Nullable
    private Boolean l;
    private long m;

    @Nullable
    private Boolean n;

    @Nullable
    private Boolean o;
    private boolean p;

    @NotNull
    private final List<VirtualBaseBean> q;

    @NotNull
    private final Object r;
    private boolean s;
    private int t;

    @NotNull
    private final b u;

    @NotNull
    private final t v;

    @NotNull
    private final Runnable w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ VirtualActionAssemblePresenter a;

        b(VirtualActionAssemblePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r4, "pluginData");
            this.a.wf(0);
            this.a.yf(null);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
            this.a.wf(0);
            this.a.yf(null);
        }
    }

    static {
        x = new a(null);
    }

    public VirtualActionAssemblePresenter() {
        this.h = new VirtualActionCompBean();
        this.i = true;
        this.q = new ArrayList();
        this.r = new Object();
        this.s = true;
        this.t = -1;
        this.u = new b(this);
        this.v = new com.yy.hiyo.channel.plugins.party3d.virtualaction.b(this);
        this.w = new c(this);
    }

    private final synchronized void Af(long r2) {
        monitor-enter(this);
        u.Z(this.w);     // Catch: Throwable -> L6
        u.r(this.w, r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void jf(VirtualActionAssemblePresenter r0) {
        tf(r0);
    }

    public static /* synthetic */ void kf(VirtualActionAssemblePresenter r0, byte[] r1, String r2) {
        uf(r0, r1, r2);
    }

    public static /* synthetic */ void lf(VirtualActionAssemblePresenter r0, y r1) {
        rf(r0, r1);
    }

    private final void nf() {
        Boolean r0 = this.n;
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == false) goto L8;
        if (Intrinsics.c(this.o, r1) == false) goto L8;
        int r2 = 0;
    L10:
        this.t = r2;
        return;
    L8:
        if (Intrinsics.c(this.n, r1) == false) goto L12;
        r2 = 2;
        goto L10
    L12:
        if (Intrinsics.c(this.o, r1) == false) goto L15;
        r2 = 4;
        goto L10
    }

    private static final void rf(VirtualActionAssemblePresenter r4, y r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Object r0 = r5.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5.a != com.yy.framework.core.e.e) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L24;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r0).booleanValue() == true) goto L19;
        r4.k = true;
        Object r7 = r4.r;
        monitor-enter(r7);
        r4.q.clear();     // Catch: Throwable -> L16
        Unit r1 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r7);
        u.Z(r4.w);
        r4.i = true;
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        r4.k = false;
        return;
    L24:
        return;
    L7:
        r6 = false;
        goto L8
    }

    private final synchronized void sf() {
        monitor-enter(this);
        Object r0 = this.r;     // Catch: Throwable -> L43
        monitor-enter(r0);     // Catch: Throwable -> L43
    L40:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    L6:
        if (this.q.isEmpty() == false) goto L14;
        int r1 = this.j + 1;     // Catch: Throwable -> L40
        this.j = r1;     // Catch: Throwable -> L40
        if (r1 != 3) goto L10;
        u.Z(this.w);     // Catch: Throwable -> L40
        this.i = true;     // Catch: Throwable -> L40
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L43
        monitor-exit(this);
        return;
    L14:
        this.j = 0;     // Catch: Throwable -> L40
        this.h.getBlendShapes().clear();     // Catch: Throwable -> L40
        this.h.getRhythms().clear();     // Catch: Throwable -> L40
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L40
        r3.addAll(this.q);     // Catch: Throwable -> L40
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L40
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L40
    L16:
        if (r5.hasNext() == false) goto L25;
        Object r6 = r5.next();     // Catch: Throwable -> L40
        VirtualBaseBean r7 = (VirtualBaseBean) r6;     // Catch: Throwable -> L40
        if (r7 != null) goto L20;
    L22:
        boolean r8 = false;
    L23:
        if (r8 == false) goto L16;
        r4.add(r6);     // Catch: Throwable -> L40
        goto L16
    L20:
        if (r7.getType() != 1) goto L22;
        r8 = true;
        goto L23
    L25:
        List<VirtualBaseBean> r9 = r.X0(r4);     // Catch: Throwable -> L40
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L40
        Iterator r11 = r3.iterator();     // Catch: Throwable -> L40
    L27:
        if (r11.hasNext() == false) goto L36;
        Object r12 = r11.next();     // Catch: Throwable -> L40
        VirtualBaseBean r13 = (VirtualBaseBean) r12;     // Catch: Throwable -> L40
        if (r13 != null) goto L31;
    L33:
        boolean r14 = false;
    L34:
        if (r14 == false) goto L27;
        r10.add(r12);     // Catch: Throwable -> L40
        goto L27
    L31:
        if (r13.getType() != 2) goto L33;
        r14 = true;
        goto L34
    L36:
        List<VirtualBaseBean> r2 = r.X0(r10);     // Catch: Throwable -> L40
        this.h.setBlendShapes(r9);     // Catch: Throwable -> L40
        this.h.setRhythms(r2);     // Catch: Throwable -> L40
        this.q.clear();     // Catch: Throwable -> L40
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.PlayVirtualActionListNotify, this.h);     // Catch: Throwable -> L40
        Unit r15 = Unit.a;     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L43
        monitor-exit(this);
        return;
    L43:
        th = move-exception;
        throw th;
    }

    private static final void tf(VirtualActionAssemblePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.sf();
        if (r2.i == true) goto L6;
        r2.Af(r2.pf());
        return;
    }

    private static final void uf(VirtualActionAssemblePresenter r5, byte[] r6, String r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        g r8 = e.a.b(r5.t, r6);
        boolean r1 = false;
        boolean r0 = d1.g("key_no_use_metabolt", false);
        if (r8 != null) goto L8;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == true) goto L13;
    L19:
        if (r8 != null) goto L21;
    L23:
        if (r1 == true) goto L25;
        return;
    L25:
        if (Intrinsics.c(r5.o, Boolean.TRUE) == true) goto L27;
        return;
    L27:
        if (fd.b.f() == false) goto L30;
        if (r0 == true) goto L30;
        ((MetaBoltRhythmPresenter) r5.getPresenter(MetaBoltRhythmPresenter.class)).vf(r8, r7);
        return;
    L30:
        if (r0 == false) goto L38;
        ((MusicRhythmPresenter) r5.getPresenter(MusicRhythmPresenter.class)).yf(r8, r7);
        return;
    L38:
        return;
    L21:
        if (r8.b() != 4) goto L23;
        r1 = true;
        goto L23
    L13:
        if (Intrinsics.c(r5.n, Boolean.TRUE) == false) goto L19;
        if (fd.b.f() == false) goto L18;
        if (r0 == true) goto L18;
        ((MetaBoltLipSyncPresenter) r5.getPresenter(MetaBoltLipSyncPresenter.class)).Bf(r8, r7);
        return;
    L18:
        ((VirtualLipSyncPresenter) r5.getPresenter(VirtualLipSyncPresenter.class)).If(r8, r7);
        return;
    L8:
        if (r8.b() != 2) goto L10;
        r3 = true;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        m.l("VirtualActionAssemblePresenter", "onPageAttach", new Object[0]);
        this.k = false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.u);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        this.k = true;
        Object r0 = this.r;
        monitor-enter(r0);
        this.q.clear();     // Catch: Throwable -> L8
        Unit r1 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
        u.Z(this.w);
        this.i = true;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void mf(@NotNull VirtualBaseBean r13) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);     // Catch: Throwable -> L56
        if (this.k == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Object r0 = this.r;     // Catch: Throwable -> L56
        monitor-enter(r0);     // Catch: Throwable -> L56
        List<VirtualBaseBean> r1 = this.q;     // Catch: Throwable -> L53
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L53
        Iterator<T> r3 = r1.iterator();     // Catch: Throwable -> L53
    L10:
        boolean r4 = true;
        if (r3.hasNext() == false) goto L40;
        Object r5 = r3.next();     // Catch: Throwable -> L53
        VirtualBaseBean r6 = (VirtualBaseBean) r5;     // Catch: Throwable -> L53
        if ((r6 instanceof VirtualRhythmBean) == true) goto L15;
    L17:
        boolean r7 = false;
    L18:
        Long r8 = null;
        if (r13 == null) goto L21;
        Integer r9 = Integer.valueOf(r13.getType());     // Catch: Throwable -> L53
    L22:
        if (r6 == null) goto L24;
        Integer r10 = Integer.valueOf(r6.getType());     // Catch: Throwable -> L53
    L26:
        if (Intrinsics.c(r9, r10) == false) goto L36;
        if (r13 == null) goto L29;
        Long r11 = Long.valueOf(r13.getUid());     // Catch: Throwable -> L53
    L30:
        if (r6 == null) goto L33;
        r8 = Long.valueOf(r6.getUid());     // Catch: Throwable -> L53
    L33:
        if (Intrinsics.c(r11, r8) == false) goto L36;
        if (r7 == true) goto L36;
    L37:
        if (r4 == false) goto L10;
        r2.add(r5);     // Catch: Throwable -> L53
        goto L10
    L29:
        r11 = null;
    L36:
        r4 = false;
        goto L37
    L24:
        r10 = null;
        goto L26
    L21:
        r9 = null;
        goto L22
    L15:
        if (((VirtualRhythmBean) r6).getStatus() != 0) goto L17;
        r7 = true;
        goto L18
    L40:
        if ((!r2.isEmpty()) == false) goto L42;
        this.q.removeAll(r2);     // Catch: Throwable -> L53
    L42:
        this.q.add(r13);     // Catch: Throwable -> L53
        monitor-exit(r0);     // Catch: Throwable -> L56
        if (this.i == false) goto L48;
        this.i = false;     // Catch: Throwable -> L56
        Af(0);     // Catch: Throwable -> L56
    L48:
        if (this.s == false) goto L50;
        z.i().p(com.yy.framework.core.e.e, this.v);     // Catch: Throwable -> L56
    L50:
        this.s = false;     // Catch: Throwable -> L56
        monitor-exit(this);
        return;
    L53:
        th = move-exception;
        throw th;     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
        com.yy.mediaservice.rtc.callback.b.a.a(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4) {
        com.yy.mediaservice.rtc.callback.b.a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r1) {
        com.yy.mediaservice.rtc.callback.b.a.c(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureTimestamp(int r1) {
        com.yy.mediaservice.rtc.callback.b.a.d(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
        com.yy.mediaservice.rtc.callback.b.a.e(this, r1, r2, r4, r6, r7);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlaySpectrumData(@Nullable byte[] r1) {
        com.yy.mediaservice.rtc.callback.b.a.f(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r1) {
        com.yy.mediaservice.rtc.callback.b.a.g(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.u);
        Object r0 = this.r;
        monitor-enter(r0);
        this.q.clear();     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
        u.Z(this.w);
        this.i = true;
        z.i().t(com.yy.framework.core.e.e, this.v);
        com.yy.mediaservice.room.a r2 = getChannel().D3().N8();
        if (r2 == null) goto L15;
        r2.T(this);
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable MediaEntity r2) {
        com.yy.mediaservice.rtc.callback.b.a.h(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvUserAppMsgData(@Nullable final byte[] r3, @Nullable final String r4) {
        if (r3 == null) goto L11;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.t != (-1)) goto L7;
        return;
    L7:
        if (hf() == false) goto L14;
        f.c(new d(this, r3, r4));
        return;
    L14:
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onSpeakingChanged(@NotNull Map<Long, Integer> r1) {
        com.yy.mediaservice.rtc.callback.b.a.j(this, r1);
    }

    public final long pf() {
        long r0 = this.m;
        if (r0 == 0) goto L6;
        return r0;
    L6:
        if (qf() == false) goto L8;
        long r1 = fd.b.e();
    L9:
        this.m = r1;
        return r1;
    L8:
        r1 = fd.b.a();
        goto L9
    }

    public final boolean qf() {
        if (this.l != null) goto L5;
        this.l = Boolean.valueOf(!((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).ot(cf()));
    L5:
        Boolean r0 = this.l;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final void vf() {
        if (this.p == false) goto L5;
        return;
    L5:
        this.p = true;
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L9;
        r0.c0(this);
        return;
    }

    public final void wf(long r1) {
        this.m = r1;
    }

    public final void xf(boolean r1) {
        this.n = Boolean.valueOf(r1);
        nf();
    }

    public final void yf(@Nullable Boolean r1) {
        this.l = r1;
    }

    public final void zf(boolean r1) {
        this.o = Boolean.valueOf(r1);
        nf();
    }
}
