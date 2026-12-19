package com.yy.hiyo.channel.plugins.party3d.lipsync;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.appbase.unifyconfig.config.gd;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualActionAssemblePresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualLipSyncBean;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.mvp.base.h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VirtualLipSyncPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.mediaservice.room.b {

    @NotNull
    public static final a s = null;
    private int h;
    private boolean i;

    @NotNull
    private final Map<Long, Boolean> j;

    @NotNull
    private final List<Long> k;

    @Nullable
    private Boolean l;

    @Nullable
    private Boolean m;
    private int n;
    private boolean o;

    @NotNull
    private final c p;

    @NotNull
    private final j1 q;

    @NotNull
    private final com.yy.mediaservice.rtc.callback.e r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ VirtualLipSyncPresenter a;

        b(VirtualLipSyncPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("VirtualLipSyncPresenter", "initLipSync fail errCode:" + r2, new Object[0]);
            this.a.Gf(false);
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("VirtualLipSyncPresenter", "initLipSync data:" + r3, new Object[0]);
            VirtualLipSyncPresenter.mf(this.a);
            this.a.Gf(false);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ VirtualLipSyncPresenter a;

        c(VirtualLipSyncPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            m.l("VirtualLipSyncPresenter", "onPluginInfoChanged", new Object[0]);
            VirtualLipSyncPresenter.lf(this.a);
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
            m.l("VirtualLipSyncPresenter", "onPluginModeChanged", new Object[0]);
            VirtualLipSyncPresenter.lf(this.a);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ VirtualLipSyncPresenter a;

        d(VirtualLipSyncPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(VirtualLipSyncPresenter r0, byte[] r1, int r2, int r3, int r4, boolean r5) {
            b(r0, r1, r2, r3, r4, r5);
        }

        private static final void b(VirtualLipSyncPresenter r8, byte[] r9, int r10, int r11, int r12, boolean r13) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
            float[] r0 = null;
            if (r1 == null) goto L5;
            com.yy.mediaservice.rtc.bean.a r14 = r1.w(r8.uf(), r9, r10, r11, r12, r13);
        L7:
            if (r8.yf(r14, r13) == false) goto L9;
            return;
        L9:
            r8.Bf(r14);
            if (r8.tf() == true) goto L12;
            return;
        L12:
            if (r14 == null) goto L14;
            byte[] r15 = r14.a();
        L15:
            if (r14 == null) goto L17;
            r0 = r14.b();
        L17:
            VirtualLipSyncBean r16 = r8.qf(r15, r0);
            if (r16 != null) goto L20;
            return;
        L20:
            if (r8.hf() == false) goto L24;
            r16.setUid(com.yy.appbase.account.b.n());
            r8.zf(r16);
            return;
        L24:
            return;
        L14:
            r15 = null;
            goto L15
        L5:
            r14 = null;
            goto L7
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onAudioCapture3AData(@Nullable final byte[] r9, final int r10, final int r11, final int r12, final boolean r13) {
            super.onAudioCapture3AData(r9, r10, r11, r12, r13);
            final VirtualLipSyncPresenter r1 = this.a;
            com.yy.hiyo.channel.plugins.party3d.virtualaction.f.c(new g(r1, r9, r10, r11, r12, r13));
        }
    }

    static {
        s = new a(null);
    }

    public VirtualLipSyncPresenter() {
        this.h = -1;
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.n = -1;
        this.p = new c(this);
        this.q = new f(this);
        this.r = new d(this);
    }

    private final void Af(long r2, boolean r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        LipSyncBean r0 = new LipSyncBean();
        r0.setUid(r2);
        r0.setOpen(r4);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.ResetLipSyncNotify, r0);
    }

    private final void Ef() {
        m.l("VirtualLipSyncPresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.q);
    }

    private static final void Ff(VirtualLipSyncPresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("VirtualLipSyncPresenter", "seat update", new Object[0]);
        r3.Hf();
        if (r3.getChannel().T2().W8() == false) goto L9;
        if (r3.i == true) goto L7;
        m.l("VirtualLipSyncPresenter", "up Mic enableLipSync true", new Object[0]);
        r3.nf(true);
    L7:
        r3.i = true;
        return;
    L9:
        if (r3.i == false) goto L11;
        m.l("VirtualLipSyncPresenter", "down Mic enableLipSync false", new Object[0]);
        r3.nf(false);
    L11:
        r3.i = false;
    }

    private final synchronized void Hf() {
        monitor-enter(this);
        this.k.clear();     // Catch: Throwable -> L30
        Iterator<Map.Entry<Long, Boolean>> r0 = this.j.entrySet().iterator();     // Catch: Throwable -> L30
    L5:
        if (r0.hasNext() == false) goto L9;
        Map.Entry<Long, Boolean> r1 = r0.next();     // Catch: Throwable -> L30
        if (getChannel().T2().Fa(r1.getKey().longValue()) == true) goto L5;
        this.k.add(r1.getKey());     // Catch: Throwable -> L30
        goto L5
    L9:
        Iterator<T> r2 = this.k.iterator();     // Catch: Throwable -> L30
    L11:
        if (r2.hasNext() == false) goto L13;
        long r3 = ((Number) r2.next()).longValue();     // Catch: Throwable -> L30
        this.j.remove(Long.valueOf(r3));     // Catch: Throwable -> L30
        goto L11
    L13:
        Iterator<T> r4 = getChannel().T2().Af().iterator();     // Catch: Throwable -> L30
    L14:
        if (r4.hasNext() == false) goto L28;
        m1 r5 = (m1) r4.next();     // Catch: Throwable -> L30
        if (this.j.containsKey(Long.valueOf(r5.b)) == true) goto L20;
        this.j.put(Long.valueOf(r5.b), Boolean.FALSE);     // Catch: Throwable -> L30
    L20:
        if (e0.f(r5.c) == true) goto L22;
        if (Intrinsics.c(this.j.get(Long.valueOf(r5.b)), Boolean.TRUE) == false) goto L14;
        this.j.put(Long.valueOf(r5.b), Boolean.FALSE);     // Catch: Throwable -> L30
        Af(r5.b, false);     // Catch: Throwable -> L30
        goto L14
    L22:
        if (Intrinsics.c(this.j.get(Long.valueOf(r5.b)), Boolean.FALSE) == false) goto L14;
        this.j.put(Long.valueOf(r5.b), Boolean.TRUE);     // Catch: Throwable -> L30
        Af(r5.b, true);     // Catch: Throwable -> L30
        goto L14
    L28:
        monitor-exit(this);
        return;
    L30:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void jf(VirtualLipSyncPresenter r0, String[] r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void kf(VirtualLipSyncPresenter r0, List r1) {
        Ff(r0, r1);
    }

    public static final /* synthetic */ void lf(VirtualLipSyncPresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ void mf(VirtualLipSyncPresenter r0) {
        r0.wf();
    }

    private final void nf(boolean r2) {
        if (tf() == true) goto L5;
        return;
    L5:
        com.yy.mediaservice.room.a r0 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r0 == null) goto L9;
        r0.j(r2);
        return;
    }

    private final void vf() {
        if (this.o == false) goto L6;
        m.l("VirtualLipSyncPresenter", "initStatus:" + this.o, new Object[0]);
        return;
    L6:
        this.o = true;
        this.l = null;
        this.m = null;
        if (com.yy.base.utils.g.e() == true) goto L11;
        if (com.yy.base.env.m.e == true) goto L11;
    L14:
        boolean r0 = ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).hm(cf());
        m.l("VirtualLipSyncPresenter", "initLipSync enableLipSync:" + r0, new Object[0]);
        if (r0 == false) goto L17;
        ((com.yy.hiyo.videoeffect.venus.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.venus.a.class)).jK(new b(this));
        return;
    L17:
        getChannel().T2().Q6(this.q);
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L20;
        r1.T(this.r);
    L20:
        com.yy.mediaservice.room.a r2 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r2 == null) goto L23;
        r2.j(false);
    L23:
        this.o = false;
        return;
    L11:
        if (d1.g("key_force_close_lip_sync", false) == false) goto L14;
        m.l("VirtualLipSyncPresenter", "forceClose lipsync", new Object[0]);
        this.o = false;
    }

    private final void wf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).xf(true);
        final String[] r0 = ((com.yy.hiyo.videoeffect.venus.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.venus.a.class)).Bu();
        u.q(new e(this, r0));
    }

    private static final void xf(VirtualLipSyncPresenter r6, String[] r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$pathList");
        m.l("VirtualLipSyncPresenter", "start initLipSync", new Object[0]);
        com.yy.mediaservice.room.a r2 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).SE(r6.e(), true);
        if (r2 == null) goto L5;
        int r8 = r2.f(r7);
    L6:
        r6.h = r8;
        if (r8 >= 1) goto L9;
        m.d("VirtualLipSyncPresenter", "initLipSync error:" + r6.h, new Object[0]);
        return;
    L9:
        if (r6.getChannel().T2().W8() == false) goto L13;
        r6.i = true;
        com.yy.mediaservice.room.a r9 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r9 == null) goto L13;
        r9.j(true);
    L13:
        r6.Ef();
        r6.Df();
        return;
    L5:
        r8 = -1;
        goto L6
    }

    public final void Bf(@Nullable com.yy.mediaservice.rtc.bean.a r5) {
        if (r5 == null) goto L4;
        byte[] r0 = r5.a();
    L5:
        if (r0 != null) goto L8;
        return;
    L8:
        if (r5.b() != null) goto L10;
        return;
    L10:
        byte[] r1 = r5.a();
        Intrinsics.e(r1);
        if (r1.length == 53) goto L13;
        return;
    L13:
        float[] r2 = r5.b();
        Intrinsics.e(r2);
        ByteBuffer r3 = ByteBuffer.allocate((r2.length * 4) + 54);
        r3.put((byte) 1);
        byte[] r4 = r5.a();
        Intrinsics.e(r4);
        r3.put(r4);
        float[] r6 = r5.b();
        Intrinsics.e(r6);
        int r7 = 0;
        int r8 = r6.length;
    L14:
        if (r7 >= r8) goto L16;
        r3.put(com.yy.hiyo.channel.plugins.party3d.lipsync.d.a(r6[r7]));
        r7 = r7 + 1;
        goto L14
    L16:
        com.yy.hiyo.channel.plugins.party3d.virtualaction.e r9 = com.yy.hiyo.channel.plugins.party3d.virtualaction.e.a;
        byte[] r10 = r3.array();
        Intrinsics.checkNotNullExpressionValue(r10, "byteBuffer.array()");
        byte[] r11 = r9.d(2, r10);
        com.yy.mediaservice.room.a r12 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r12 == null) goto L21;
        r12.k(r11);
        return;
    L21:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Nullable
    public final com.yy.mediaservice.rtc.bean.a Cf(@NotNull byte[] r7) {
        Intrinsics.checkNotNullParameter(r7, "result");
        if (r7.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        return null;
    L9:
        com.yy.hiyo.channel.plugins.party3d.virtualaction.e r1 = com.yy.hiyo.channel.plugins.party3d.virtualaction.e.a;
        if (r1.c(r7, 0, 1)[0] == 1) goto L13;
        return null;
    L13:
        if (r7.length >= 66) goto L15;
        return null;
    L15:
        com.yy.mediaservice.rtc.bean.a r3 = new com.yy.mediaservice.rtc.bean.a();
        r3.c(r1.c(r7, 1, 53));
        r3.d(new float[]{com.yy.hiyo.channel.plugins.party3d.lipsync.d.b(r7, 54), com.yy.hiyo.channel.plugins.party3d.lipsync.d.b(r7, 58), com.yy.hiyo.channel.plugins.party3d.lipsync.d.b(r7, 62)});
        return r3;
    L5:
        r0 = false;
        goto L7
    }

    public final void Df() {
        if (isDestroyed() == false) goto L6;
        m.l("VirtualLipSyncPresenter", "registerCapture3AData isDestroyed", new Object[0]);
        return;
    L6:
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).vf();
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L10;
        r0.c0(this.r);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        vf();
        return;
    }

    public final void Gf(boolean r1) {
        this.o = r1;
    }

    public final void If(@NotNull com.yy.hiyo.channel.plugins.party3d.virtualaction.g r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "parseData");
        Intrinsics.checkNotNullParameter(r4, "uid");
        if (r3.b() == 2) goto L5;
        return;
    L5:
        if (r3.a() == null) goto L22;
        byte[] r5 = r3.a();
        Intrinsics.e(r5);
        com.yy.mediaservice.rtc.bean.a r6 = Cf(r5);
        if (r6 == null) goto L10;
        byte[] r0 = r6.a();
    L11:
        if (r0 != null) goto L13;
        return;
    L13:
        if (r6.b() == null) goto L20;
        VirtualLipSyncBean r7 = pf(r6);
        if (r7 == null) goto L21;
        r7.setUid(Long.parseLong(r4));
        zf(r7);
        return;
    L21:
        return;
    L20:
        return;
    L10:
        r0 = null;
        goto L11
    }

    @Override // com.yy.mediaservice.room.b
    public void M7(@NotNull com.yy.mediaservice.room.a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "room");
        if (r3 != com.yy.mediaservice.room.a.a8.a()) goto L8;
        int r4 = this.h;
        if (r4 < 1) goto L9;
        r2.q(r4);
        r2.j(false);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (isDestroyed() == true) goto L5;
        r2.getPresenter(VirtualActionAssemblePresenter.class);
    L5:
        getChannel().R2().Y2(this.p);
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L9;
        r3.C(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.p);
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L5;
        r0.T(this.r);
    L5:
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L9;
        r1.e0(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Nullable
    public final VirtualLipSyncBean pf(@Nullable com.yy.mediaservice.rtc.bean.a r3) {
        float[] r0 = null;
        if (r3 == null) goto L5;
        byte[] r1 = r3.a();
    L6:
        if (r3 == null) goto L9;
        r0 = r3.b();
    L9:
        return qf(r1, r0);
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final VirtualLipSyncBean qf(@Nullable byte[] r6, @Nullable float[] r7) {
        if (r6 != null) goto L4;
        return null;
    L4:
        if (r6.length != 0) goto L6;
        boolean r8 = true;
    L7:
        if (r8 == true) goto L37;
        VirtualLipSyncBean r9 = new VirtualLipSyncBean();
        r9.setNumPoses(r6.length);     // Catch: Exception -> L26
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L26
        int r2 = r6.length;     // Catch: Exception -> L26
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L24;
        if (sf() == true) goto L15;
        byte r4 = r6[r3];     // Catch: Exception -> L26
    L23:
        r1.add(Integer.valueOf(r4));     // Catch: Exception -> L26
        r3 = r3 + 1;     // Catch: Exception -> L26
        goto L11
    L15:
        if (r3 != 13) goto L17;
    L21:
        r4 = r6[r3];     // Catch: Exception -> L26
        goto L23
    L17:
        if (r3 == 14) goto L21;
        if (r3 == 24) goto L21;
        r4 = 0;
        goto L23
    L24:
        r9.setWeights(r1);     // Catch: Exception -> L26
    L28:
        return r9;
    L26:
        e = move-exception;
        e.printStackTrace();
        goto L28
    L37:
        return null;
    L6:
        r8 = false;
        goto L7
    }

    public final int rf() {
        int r0 = this.n;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
        if ((r1 instanceof fd) == false) goto L13;
        gd r2 = ((fd) r1).a();
        if (r2 == null) goto L10;
        int r3 = r2.f();
    L11:
        this.n = r3;
        goto L13
    L10:
        r3 = 3;
    L13:
        return this.n;
    }

    public final boolean sf() {
        if (this.l != null) goto L5;
        this.l = Boolean.valueOf(!((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).ot(cf()));
    L5:
        Boolean r0 = this.l;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final boolean tf() {
        if (sf() == true) goto L5;
        return true;
    L5:
        if (this.m != null) goto L7;
        this.m = Boolean.valueOf(((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).QG(cf()));
        m.l("VirtualLipSyncPresenter", "getNeedSendToGame:" + this.m, new Object[0]);
    L7:
        Boolean r0 = this.m;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final int uf() {
        return this.h;
    }

    public final boolean yf(@Nullable com.yy.mediaservice.rtc.bean.a r6, boolean r7) {
        if (r6 == null) goto L4;
        byte[] r0 = r6.a();
    L6:
        if (r0 != null) goto L9;
        return true;
    L9:
        if (r7 == false) goto L11;
        return false;
    L11:
        byte[] r8 = r6.a();
        if (r8 == null) goto L19;
        int r9 = r8.length;
        int r2 = 0;
        byte r3 = 0;
    L14:
        if (r2 >= r9) goto L21;
        byte r4 = r8[r2];
        if (r4 <= r3) goto L18;
        r3 = r4;
    L18:
        r2 = r2 + 1;
    L21:
        if (r3 >= rf()) goto L23;
        return true;
    L23:
        return false;
    L19:
        r3 = 0;
        goto L21
    L4:
        r0 = null;
        goto L6
    }

    public final void zf(@NotNull VirtualLipSyncBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        r2.setType(1);
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).mf(r2);
    }
}
