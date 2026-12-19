package com.yy.hiyo.channel.plugins.party3d.lipsync;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.MateBoltPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualActionAssemblePresenter;
import com.yy.hiyo.virtualmetaboltbase.QualityLevel;
import com.yy.hiyo.virtualmetaboltbase.TraceMode;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MetaBoltLipSyncPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a q = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @Nullable
    private Boolean i;
    private boolean j;

    @Nullable
    private com.yy.hiyo.virtualmetaboltbase.c k;
    private boolean l;

    @Nullable
    private Boolean m;

    @NotNull
    private final j1 n;

    @NotNull
    private final d o;

    @NotNull
    private final c p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.virtualmetaboltbase.b {
        final /* synthetic */ MetaBoltLipSyncPresenter a;

        public static final class a implements com.yy.appbase.common.c {
            final /* synthetic */ MetaBoltLipSyncPresenter a;

            a(MetaBoltLipSyncPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                this.a.tf();
            }
        }

        b(MetaBoltLipSyncPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.b
        public void a(@Nullable com.yy.hiyo.virtualmetaboltbase.c r3) {
            this.a.Af(r3);
            com.yy.hiyo.virtualmetaboltbase.c r4 = this.a.nf();
            if (r4 == null) goto L5;
            r4.k(new a(this.a));
        L5:
            MetaBoltLipSyncPresenter.lf(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.virtualmetaboltbase.a {
        final /* synthetic */ MetaBoltLipSyncPresenter a;

        c(MetaBoltLipSyncPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(MetaBoltLipSyncPresenter r0, com.yy.hiyo.virtualmetaboltbase.bean.a r1) {
            d(r0, r1);
        }

        private static final void d(MetaBoltLipSyncPresenter r1, com.yy.hiyo.virtualmetaboltbase.bean.a r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$data");
            r1.vf(r2);
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.a
        public boolean a(@NotNull com.yy.hiyo.virtualmetaboltbase.bean.a r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (this.a.qf() == true) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.a
        public void b(@NotNull final com.yy.hiyo.virtualmetaboltbase.bean.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            final MetaBoltLipSyncPresenter r0 = this.a;
            com.yy.hiyo.channel.plugins.party3d.virtualaction.f.c(new com.yy.hiyo.channel.plugins.party3d.lipsync.c(r0, r3));
        }
    }

    public static final class d extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ MetaBoltLipSyncPresenter a;

        d(MetaBoltLipSyncPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onAudioCapture3AData(@Nullable byte[] r8, int r9, int r10, int r11, boolean r12) {
            com.yy.hiyo.virtualmetaboltbase.c r1 = this.a.nf();
            if (r1 == null) goto L6;
            r1.applyAudioPCMData(r8, r9, r10, r11, r12);
            return;
        }
    }

    static {
        q = new a(null);
    }

    public MetaBoltLipSyncPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.n = new com.yy.hiyo.channel.plugins.party3d.lipsync.a(this);
        this.o = new d(this);
        this.p = new c(this);
    }

    public static /* synthetic */ void jf(MetaBoltLipSyncPresenter r0) {
        uf(r0);
    }

    public static /* synthetic */ void kf(MetaBoltLipSyncPresenter r0, List r1) {
        yf(r0, r1);
    }

    public static final /* synthetic */ void lf(MetaBoltLipSyncPresenter r0) {
        r0.zf();
    }

    private final void mf(boolean r2) {
        if (qf() == true) goto L5;
        return;
    L5:
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L9;
        r0.j(r2);
        return;
    }

    private final QualityLevel rf() {
        if (pf() == false) goto L7;
        return QualityLevel.LOW;
    L7:
        return QualityLevel.HIGH;
    }

    private final void sf() {
        m.l("MetaBoltLipSyncPresenter", "initLipSync initStatus:" + this.j, new Object[0]);
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        this.i = null;
        this.m = null;
        if (com.yy.base.utils.g.e() == true) goto L10;
        if (com.yy.base.env.m.e == true) goto L10;
    L13:
        boolean r0 = ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).hm(cf());
        m.l("MetaBoltLipSyncPresenter", "initLipSync enableLipSync:" + r0, new Object[0]);
        if (r0 == false) goto L16;
        ((MateBoltPresenter) getPresenter(MateBoltPresenter.class)).rf(new b(this));
        return;
    L16:
        getChannel().T2().Q6(this.n);
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L19;
        r1.T(this.o);
    L19:
        zf();
        return;
    L10:
        if (d1.g("key_force_close_lip_sync", false) == false) goto L13;
        m.l("MetaBoltLipSyncPresenter", "forceClose lipsync", new Object[0]);
        zf();
    }

    private static final void uf(MetaBoltLipSyncPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("MetaBoltLipSyncPresenter", "metaBoltSdkInitFinish", new Object[0]);
        if (r4.isDestroyed() == false) goto L7;
        m.l("MetaBoltLipSyncPresenter", "metaBoltSdkInitFinish isDestroyed true", new Object[0]);
        return;
    L7:
        if (r4.k == null) goto L24;
        ((VirtualActionAssemblePresenter) r4.getPresenter(VirtualActionAssemblePresenter.class)).xf(true);
        com.yy.hiyo.virtualmetaboltbase.c r0 = r4.k;
        if (r0 == null) goto L11;
        r0.c(r4.p);
    L11:
        com.yy.hiyo.virtualmetaboltbase.c r1 = r4.k;
        if (r1 == null) goto L15;
        r1.d(r4.rf());
    L15:
        if (r4.getChannel().T2().W8() == true) goto L17;
    L22:
        r4.xf();
        r4.wf();
        return;
    L17:
        if (e0.f(r4.getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L22;
        r4.l = true;
        com.yy.hiyo.virtualmetaboltbase.c r2 = r4.k;
        if (r2 == null) goto L21;
        r2.e(TraceMode.TRACE_MODE_AUDIO);
    L21:
        r4.mf(true);
        goto L22
    }

    private final void xf() {
        m.l("MetaBoltLipSyncPresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.n);
    }

    private static final void yf(MetaBoltLipSyncPresenter r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        m.l("MetaBoltLipSyncPresenter", "seat update", new Object[0]);
        List<m1> r0 = r9.getChannel().T2().Af();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L12;
        Object r4 = r2.next();
        if (((m1) r4).b == com.yy.appbase.account.b.n()) goto L9;
        r3 = false;
    L9:
        if (r3 == false) goto L3;
        r1.add(r4);
        goto L3
    L12:
        if (r1.isEmpty() == false) goto L21;
        if (r9.l == false) goto L19;
        com.yy.hiyo.virtualmetaboltbase.c r5 = r9.k;
        if (r5 == null) goto L18;
        r5.l();
    L18:
        r9.mf(false);
    L19:
        r9.l = false;
        return;
    L21:
        if (e0.f(((m1) r.h0(r1)).c) == false) goto L30;
        if (r9.l == true) goto L28;
        com.yy.hiyo.virtualmetaboltbase.c r11 = r9.k;
        if (r11 == null) goto L27;
        r11.e(TraceMode.TRACE_MODE_AUDIO);
    L27:
        r9.mf(true);
    L28:
        r9.l = true;
        return;
    L30:
        if (r9.l == false) goto L19;
        com.yy.hiyo.virtualmetaboltbase.c r6 = r9.k;
        if (r6 == null) goto L18;
        r6.l();
        goto L18
    }

    private final void zf() {
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L6;
        this.j = false;
        return;
    }

    public final void Af(@Nullable com.yy.hiyo.virtualmetaboltbase.c r1) {
        this.k = r1;
    }

    public final void Bf(@NotNull com.yy.hiyo.channel.plugins.party3d.virtualaction.g r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "parseData");
        Intrinsics.checkNotNullParameter(r5, "uid");
        if (r4.b() == 2) goto L5;
        return;
    L5:
        if (r4.a() == null) goto L19;
        byte[] r6 = r4.a();
        if (r6 == null) goto L17;
        com.yy.hiyo.virtualmetaboltbase.c r0 = this.k;     // Catch: Exception -> L13
        if (r0 == null) goto L18;
        r0.g(r6, Long.parseLong(r5));     // Catch: Exception -> L13
        return;
    L18:
        return;
    L20:
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        this.h.d(getChannel().M2().a());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L5;
        m.l("MetaBoltLipSyncPresenter", "loadGameCompleted", new Object[0]);
        sf();
    L5:
        zf();
    }

    @Nullable
    public final com.yy.hiyo.virtualmetaboltbase.c nf() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.a();
        com.yy.hiyo.virtualmetaboltbase.c r0 = this.k;
        if (r0 == null) goto L5;
        r0.c(null);
    L5:
        this.k = null;
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L9;
        r1.T(this.o);
        return;
    }

    public final boolean pf() {
        if (this.m != null) goto L5;
        this.m = Boolean.valueOf(!((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).ot(cf()));
    L5:
        Boolean r0 = this.m;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final boolean qf() {
        if (pf() == true) goto L5;
        return true;
    L5:
        if (this.i != null) goto L7;
        this.i = Boolean.valueOf(((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).QG(cf()));
        m.l("MetaBoltLipSyncPresenter", "getNeedSendToGame:" + this.i, new Object[0]);
    L7:
        Boolean r0 = this.i;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final void tf() {
        u.W(new com.yy.hiyo.channel.plugins.party3d.lipsync.b(this));
    }

    public final void vf(@Nullable com.yy.hiyo.virtualmetaboltbase.bean.a r3) {
        if (r3 == null) goto L9;
        byte[] r4 = r3.a();
        if (r4 == null) goto L10;
        byte[] r5 = com.yy.hiyo.channel.plugins.party3d.virtualaction.e.a.d(2, r4);
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L11;
        r0.k(r5);
        return;
    L11:
        return;
    L10:
        return;
    }

    public final void wf() {
        if (isDestroyed() == false) goto L6;
        m.l("MetaBoltLipSyncPresenter", "registerCapture3AData isDestroyed", new Object[0]);
        return;
    L6:
        m.l("MetaBoltLipSyncPresenter", "registerCapture3AData", new Object[0]);
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).vf();
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L10;
        r0.c0(this.o);
        return;
    }
}
